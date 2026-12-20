import { UIAbility, AbilityConstant, Want, common, bundleManager, Configuration, ConfigurationConstant } from '@kit.AbilityKit';
import { window } from '@kit.ArkUI';
import { BusinessError } from '@kit.BasicServicesKit';
import { Preferences } from '../common/Preferences';
import { I18n } from '../common/I18n';
import { ThemeManager } from '../common/ThemeManager';
import { CoreService } from '../service/CoreService';
import { ProfileScheduler } from '../service/ProfileScheduler';
import { DISCONNECT_PARAM, TunnelNotification } from '../service/TunnelNotification';
import { APP_FULL_NAME } from '../common/Constants';

/** Full application name shown in the recent tasks list. */
const MISSION_LABEL: string = APP_FULL_NAME;

export default class EntryAbility extends UIAbility {
  /** Tracks which launcher icon variant is currently active to avoid repeated switches. */
  private appliedIconDark?: boolean;

  /** Set when the tunnel notification asked for a disconnect. */
  private disconnectRequested: boolean = false;

  onCreate(want: Want, launchParam: AbilityConstant.LaunchParam): void {
    console.info('EntryAbility onCreate');
    this.disconnectRequested = EntryAbility.wantsDisconnect(want);
    // The desktop icon keeps the short "Clash" name that comes from the
    // entry label in module.json5, while the recent tasks card shows the
    // full application name. Both values come from the same source by
    // default, so the mission label is overridden at runtime.
    this.context.setMissionLabel(MISSION_LABEL).catch((error: Error) => {
      console.warn(`Failed to set the mission label: ${error.message}`);
    });
  }

  /**
   * Switches the desktop launcher icon between the default light variant and
   * the registered `dark` alternate according to the active colour mode.
   * The launcher does not re-resolve the dark media qualifier on its own, so
   * the alternate icon is applied explicitly at runtime.
   */
  private applyAppIcon(colorMode: ConfigurationConstant.ColorMode): void {
    const isDark = colorMode === ConfigurationConstant.ColorMode.COLOR_MODE_DARK;
    if (this.appliedIconDark === isDark) {
      return;
    }
    this.appliedIconDark = isDark;
    try {
      bundleManager.setAlternateIcon(isDark ? 'dark' : '').catch((error: Error) => {
        console.warn(`setAlternateIcon failed: ${error.message}`);
      });
    } catch (error) {
      console.warn(`setAlternateIcon unavailable: ${(error as Error).message}`);
    }
  }

  onConfigurationUpdate(newConfig: Configuration): void {
    if (newConfig.colorMode !== undefined) {
      this.applyAppIcon(newConfig.colorMode);
    }
  }

  /**
   * A notification action opens the app with an extra parameter while the
   * process is already alive; `onNewWant` is where that second want lands.
   */
  onNewWant(want: Want, launchParam: AbilityConstant.LaunchParam): void {
    if (!EntryAbility.wantsDisconnect(want)) {
      return;
    }
    CoreService.get().stopAnyTunnel().then(() => {
      return TunnelNotification.stop();
    }).then(() => {
      this.terminateQuietly();
    }).catch((error: Error) => {
      console.warn(`Disconnect from the notification failed: ${error.message}`);
    });
  }

  /** Closes the UI without letting a teardown failure escape the ability. */
  private terminateQuietly(): void {
    try {
      this.context.terminateSelf().catch((error: BusinessError) => {
        console.warn(`terminateSelf failed: ${error.code} ${error.message}`);
      });
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`terminateSelf failed: ${err.code} ${err.message}`);
    }
  }

  /** True when the want carries the notification's disconnect request. */
  private static wantsDisconnect(want: Want): boolean {
    const parameters = want.parameters;
    if (parameters === undefined) {
      return false;
    }
    const value = parameters[DISCONNECT_PARAM];
    return value !== undefined && String(value) === 'true';
  }

  onDestroy() {
    console.info('EntryAbility onDestroy');
    // Keep the VPN tunnel alive while the UI is gone: the extension ability
    // owns the core process, so only the UI side is torn down here.
  }

  async onWindowStageCreate(windowStage: window.WindowStage): Promise<void> {
    console.info('EntryAbility onWindowStageCreate');

    await Preferences.get().init(this.context);
    CoreService.get().attach(this.context);
    I18n.init(this.context);
    ThemeManager.get().bind(this.context);
    await ThemeManager.get().applyStoredMode();

    // The notification's disconnect action may have launched this process just
    // to close the tunnel; there is no UI to show in that case.
    if (this.disconnectRequested) {
      this.disconnectRequested = false;
      await CoreService.get().stopAnyTunnel();
      await TunnelNotification.stop();
      this.terminateQuietly();
      return;
    }

    // The profile store needs the application context, which only exists here,
    // so the automatic updates start after the attach above.
    ProfileScheduler.get().start();
    ProfileScheduler.get().runDue().catch((error: Error) => {
      console.warn(`Profile auto update failed: ${error.message}`);
    });

    windowStage.loadContent('pages/Index', (err, data) => {
      if (err.code) {
        console.error(`Failed to load the content. Cause: ${JSON.stringify(err)}`);
        return;
      }
      console.info(`Succeeded in loading the content. Data: ${JSON.stringify(data)}`);
      this.applyAppIcon(this.context.config.colorMode ?? ConfigurationConstant.ColorMode.COLOR_MODE_NOT_SET);
    });
  }

  onWindowStageDestroy() {
    console.info('EntryAbility onWindowStageDestroy');
  }

  onForeground() {
    console.info('EntryAbility onForeground');    // Re-sync the core state when returning to the foreground.
    CoreService.get().resume();
    // Automatic profile updates only have a home while the app is alive; the
    // timer picks up whatever window was missed while it was away.
    ProfileScheduler.get().start();
  }

  onBackground() {
    console.info('EntryAbility onBackground');
    // The kernel keeps the tunnel up on its own; stop reading it while the app
    // is off screen.
    CoreService.get().pause();
    ProfileScheduler.get().stop();
  }
}
