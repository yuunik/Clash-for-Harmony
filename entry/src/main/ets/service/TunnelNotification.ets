import { notificationManager } from '@kit.NotificationKit';
import { wantAgent, WantAgent, Want } from '@kit.AbilityKit';
import { commonEventManager, BusinessError } from '@kit.BasicServicesKit';
import { http, VpnExtensionContext } from '@kit.NetworkKit';
import { BUNDLE_NAME, CORE_HOST, DEFAULT_CORE_PORT, ENTRY_ABILITY_NAME } from '../common/Constants';
import { I18n } from '../common/I18n';
import { formatSize } from '../common/Format';
import { ClashTransmitBytes } from '../model/ClashModels';
import { CoreSecret } from './CoreSecret';

/** One id per notification kind keeps republishing a stable update. */
const ID_TUNNEL: number = 0x4100;
const ID_STOPPED: number = 0x4101;

/** How often the rate is refreshed while the screen is on. */
const POLL_INTERVAL_MS: number = 2000;

/** Consecutive failed reads before the tunnel is reported as gone. */
const MAX_FAILURES: number = 3;

/** Extra parameter carried by the notification's disconnect action. */
export const DISCONNECT_PARAM: string = 'clash.disconnect';

/**
 * The ongoing notification for a live tunnel.
 *
 * It lives in the VPN extension process on purpose. That process is kept alive
 * by the system for as long as the tunnel exists, while the UI process is
 * frozen once it goes to the background - a notification published from there
 * would stop updating exactly when the user is not looking at the app.
 *
 * The content is the current rate, because a connected tunnel is otherwise
 * invisible; the action opens the app with the disconnect parameter, which is
 * the only way an extension can ask the UI to tear the tunnel down.
 */
export class TunnelNotification {
  private static timer: number = -1;
  private static running: boolean = false;
  private static failures: number = 0;
  private static screenOn: boolean = true;
  private static subscriber: commonEventManager.CommonEventSubscriber | null = null;
  private static lastText: string = '';
  private static publishFailed: boolean = false;
  private static announced: boolean = false;
  /** Cumulative totals and their stamp, the baseline for the next rate. */
  private static lastUp: number = 0;
  private static lastDown: number = 0;
  private static lastStamp: number = 0;

  /** Starts refreshing and publishing the tunnel notification. */
  static async start(context: VpnExtensionContext): Promise<void> {
    if (TunnelNotification.running) {
      return;
    }
    TunnelNotification.running = true;
    TunnelNotification.failures = 0;
    TunnelNotification.lastText = '';
    TunnelNotification.publishFailed = false;
    TunnelNotification.lastStamp = 0;
    TunnelNotification.subscribeScreen(context);
    await TunnelNotification.refresh();
    TunnelNotification.timer = setInterval(() => {
      TunnelNotification.refresh().catch((error: Error) => {
        console.warn(`Tunnel notification refresh failed: ${error.message}`);
      });
    }, POLL_INTERVAL_MS);
  }

  /** Stops refreshing and removes every notification this class owns. */
  static async stop(): Promise<void> {
    TunnelNotification.running = false;
    if (TunnelNotification.timer !== -1) {
      clearInterval(TunnelNotification.timer);
      TunnelNotification.timer = -1;
    }
    TunnelNotification.unsubscribeScreen();
    await TunnelNotification.cancel(ID_TUNNEL);
    await TunnelNotification.cancel(ID_STOPPED);
  }

  /**
   * Reads the counters and publishes the new rate.
   *
   * The rate is the difference between two readings of the cumulative totals
   * divided by the elapsed time, not the core's instantaneous figure: a two
   * second sample of an instantaneous number misses every burst shorter than
   * the interval, and those are exactly the transfers a user looks for.
   *
   * Nothing is published while the screen is off: the notification is not on
   * screen either, and a tunnel can burn hours of polling for nobody.
   */
  private static async refresh(): Promise<void> {
    if (!TunnelNotification.running || !TunnelNotification.screenOn) {
      return;
    }
    const totals: ClashTransmitBytes = await TunnelNotification.readBandwidth();
    TunnelNotification.failures = 0;
    const stamp: number = Date.now();
    let upRate: number = 0;
    let downRate: number = 0;
    if (TunnelNotification.lastStamp > 0 && stamp > TunnelNotification.lastStamp) {
      const seconds: number = (stamp - TunnelNotification.lastStamp) / 1000;
      upRate = Math.max(0, (totals.up - TunnelNotification.lastUp) / seconds);
      downRate = Math.max(0, (totals.down - TunnelNotification.lastDown) / seconds);
    }
    TunnelNotification.lastUp = totals.up;
    TunnelNotification.lastDown = totals.down;
    TunnelNotification.lastStamp = stamp;
    const text: string = I18n.format($r('app.string.i18n_notification_tunnel_text'),
      [formatSize(upRate, true), formatSize(downRate, true)]);
    if (text === TunnelNotification.lastText) {
      return;
    }
    TunnelNotification.lastText = text;
    await TunnelNotification.publishTunnel(text);
  }

  private static async readBandwidth(): Promise<ClashTransmitBytes> {
    const secret: string = await CoreSecret.get();
    const headers: Record<string, string> = { 'Content-Type': 'application/json; charset=utf-8' };
    if (secret.length > 0) {
      headers['Authorization'] = `Bearer ${secret}`;
    }
    const request = http.createHttp();
    try {
      const response = await request.request(`http://${CORE_HOST}:${DEFAULT_CORE_PORT}/bandwidth`, {
        method: http.RequestMethod.GET,
        header: headers,
        connectTimeout: 2000,
        readTimeout: 3000
      });
      if (response.responseCode < 200 || response.responseCode >= 300) {
        throw new Error(`HTTP ${response.responseCode}`);
      }
      const raw: string = typeof response.result === 'string'
        ? response.result as string
        : JSON.stringify(response.result);
      return JSON.parse(raw) as ClashTransmitBytes;
    } catch (error) {
      TunnelNotification.failures++;
      if (TunnelNotification.failures >= MAX_FAILURES) {
        await TunnelNotification.reportStopped();
      }
      throw error as Error;
    } finally {
      request.destroy();
    }
  }

  /**
   * Reports a tunnel whose control API stopped answering.
   *
   * The kernel runs inside this process, so a dead control API means a dead
   * tunnel; saying so is better than leaving a stale "connected" row behind.
   */
  private static async reportStopped(): Promise<void> {
    if (!TunnelNotification.running) {
      return;
    }
    TunnelNotification.running = false;
    if (TunnelNotification.timer !== -1) {
      clearInterval(TunnelNotification.timer);
      TunnelNotification.timer = -1;
    }
    TunnelNotification.unsubscribeScreen();
    await TunnelNotification.cancel(ID_TUNNEL);
    try {
      const stopped: notificationManager.NotificationRequest = {
        id: ID_STOPPED,
        content: {
          notificationContentType: notificationManager.ContentType.NOTIFICATION_CONTENT_BASIC_TEXT,
          normal: {
            title: I18n.text($r('app.string.i18n_notification_tunnel_stopped_title')),
            text: I18n.text($r('app.string.i18n_notification_tunnel_stopped_text'))
          }
        }
      };
      await notificationManager.publish(stopped);
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Tunnel stopped notification skipped: ${err.code} ${err.message}`);
    }
  }

  private static async publishTunnel(text: string): Promise<void> {
    if (TunnelNotification.publishFailed) {
      return;
    }
    const open: WantAgent | null = await TunnelNotification.agent(0x4100);
    const show: WantAgent | null = await TunnelNotification.agent(0x4102);
    const disconnect: WantAgent | null = await TunnelNotification.agent(0x4101, true);
    const request: notificationManager.NotificationRequest = {
      id: ID_TUNNEL,
      notificationSlotType: notificationManager.SlotType.OTHER_TYPES,
      isOngoing: true,
      isUnremovable: true,
      content: {
        notificationContentType: notificationManager.ContentType.NOTIFICATION_CONTENT_BASIC_TEXT,
        normal: {
          title: I18n.text($r('app.string.i18n_notification_tunnel_title')),
          text: text
        }
      }
    };
    if (open !== null) {
      request.wantAgent = open;
    }
    // The reference client offers "show app" beside the stop action. Its other
    // two entries ("hide app", "close app") are absent here on purpose: an
    // ongoing tunnel notification cannot be hidden, and the UI process may be
    // reclaimed by the system, so there is no app to exit.
    const buttons: notificationManager.NotificationActionButton[] = [];
    if (show !== null) {
      buttons.push({
        title: I18n.text($r('app.string.i18n_notifier_items_show_app')),
        wantAgent: show
      });
    }
    if (disconnect !== null) {
      buttons.push({
        title: I18n.text($r('app.string.i18n_notification_tunnel_action_disconnect')),
        wantAgent: disconnect
      });
    }
    if (buttons.length > 0) {
      request.actionButtons = buttons;
    }
    try {
      await notificationManager.publish(request);
      TunnelNotification.publishFailed = false;
      if (!TunnelNotification.announced) {
        TunnelNotification.announced = true;
        console.info(`Tunnel notification shown: ${text}`);
      }
    } catch (error) {
      const err = error as BusinessError;
      // Without the user's permission every republish fails the same way, so
      // one warning is recorded and the loop keeps the tunnel alone.
      TunnelNotification.publishFailed = true;
      console.warn(`Tunnel notification skipped: ${err.code} ${err.message}`);
    }
  }

  private static async cancel(id: number): Promise<void> {
    try {
      await notificationManager.cancel(id);
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Notification ${id} not cancelled: ${err.code} ${err.message}`);
    }
  }

  /**
   * Builds the action behind a notification tap.
   *
   * The target is always the UI ability: a VPN extension cannot be started with
   * a want, so the disconnect request travels as a parameter the ability reads.
   */
  private static async agent(requestCode: number, disconnect: boolean = false): Promise<WantAgent | null> {
    const want: Want = {
      deviceId: '',
      bundleName: BUNDLE_NAME,
      abilityName: ENTRY_ABILITY_NAME
    };
    if (disconnect) {
      const parameters: Record<string, Object> = {};
      parameters[DISCONNECT_PARAM] = true;
      want.parameters = parameters;
    }
    try {
      const info: wantAgent.WantAgentInfo = {
        wants: [want],
        actionType: wantAgent.OperationType.START_ABILITY,
        requestCode: requestCode,
        actionFlags: [wantAgent.WantAgentFlags.UPDATE_PRESENT_FLAG]
      };
      return await wantAgent.getWantAgent(info);
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Notification action unavailable: ${err.code} ${err.message}`);
      return null;
    }
  }

  /**
   * Follows the screen so the rate is only polled while it can be seen.
   *
   * A screen-off VPN is the normal case for a proxy app, and two seconds of
   * polling in that state would be pure battery drain.
   */
  private static subscribeScreen(context: VpnExtensionContext): void {
    if (TunnelNotification.subscriber !== null) {
      return;
    }
    const info: commonEventManager.CommonEventSubscribeInfo = {
      events: [
        commonEventManager.Support.COMMON_EVENT_SCREEN_ON,
        commonEventManager.Support.COMMON_EVENT_SCREEN_OFF
      ]
    };
    commonEventManager.createSubscriber(info).then((subscriber: commonEventManager.CommonEventSubscriber) => {
      if (!TunnelNotification.running) {
        commonEventManager.unsubscribe(subscriber);
        return;
      }
      TunnelNotification.subscriber = subscriber;
      commonEventManager.subscribe(subscriber,
        (error: BusinessError, data: commonEventManager.CommonEventData) => {
          if (error) {
            return;
          }
          TunnelNotification.screenOn = data.event === commonEventManager.Support.COMMON_EVENT_SCREEN_ON;
          if (TunnelNotification.screenOn) {
            // The first reading after a pause is a baseline, not a rate: the
            // totals moved while nothing was sampled, so they cannot be divided
            // by a gap that long.
            TunnelNotification.lastStamp = 0;
            TunnelNotification.refresh().catch((refreshError: Error) => {
              console.warn(`Tunnel notification refresh failed: ${refreshError.message}`);
            });
          }
        });
    }).catch((error: BusinessError) => {
      console.warn(`Screen state unavailable: ${error.code} ${error.message}`);
    });
  }

  private static unsubscribeScreen(): void {
    const subscriber = TunnelNotification.subscriber;
    if (subscriber === null) {
      return;
    }
    TunnelNotification.subscriber = null;
    commonEventManager.unsubscribe(subscriber, (error: BusinessError) => {
      if (error) {
        console.warn(`Screen state unsubscribe failed: ${error.code} ${error.message}`);
      }
    });
  }
}
