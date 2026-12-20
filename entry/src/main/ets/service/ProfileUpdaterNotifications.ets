import { notificationManager } from '@kit.NotificationKit';
import { common } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';
import { Preferences } from '../common/Preferences';
import { I18n } from '../common/I18n';

/** Notification ids must be unique per app; one id per kind keeps them replaceable. */
const ID_UPDATED: number = 0x4001;
const ID_FAILED: number = 0x4002;

/**
 * Reports the outcome of an automatic profile update.
 *
 * The reference client posts these through the same notification it keeps for
 * the tunnel. This app has the tunnel notification still to come in the system
 * integration stage, so an update publishes its own short notification and the
 * user has to grant notifications once; until they do, the result is only
 * logged and shown in the app when it is open, which is why the delivery result
 * is returned to the caller instead of being swallowed.
 */
export class ProfileUpdaterNotifications {
  private static asked: boolean = false;

  /** Posts "profile updated"; returns false when the notification was not shown. */
  static async notifySuccess(profileName: string): Promise<boolean> {
    return ProfileUpdaterNotifications.publish(
      ID_UPDATED,
      I18n.text($r('app.string.i18n_notification_profile_update_success_title')),
      I18n.format($r('app.string.i18n_notification_profile_update_success_text'), [profileName])
    );
  }

  /** Posts "profile update failed" with the reason; false when not shown. */
  static async notifyFailure(profileName: string, reason: string): Promise<boolean> {
    return ProfileUpdaterNotifications.publish(
      ID_FAILED,
      I18n.text($r('app.string.i18n_notification_profile_update_failed_title')),
      I18n.format($r('app.string.i18n_notification_profile_update_failed_text'), [profileName, reason])
    );
  }

  private static async publish(id: number, title: string, text: string): Promise<boolean> {
    try {
      await ProfileUpdaterNotifications.ensurePermission();
      const request: notificationManager.NotificationRequest = {
        id: id,
        content: {
          notificationContentType: notificationManager.ContentType.NOTIFICATION_CONTENT_BASIC_TEXT,
          normal: {
            title: title,
            text: text
          }
        }
      };
      await notificationManager.publish(request);
      return true;
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Profile update notification skipped: ${err.code} ${err.message}`);
      return false;
    }
  }

  /**
   * Asks for the notification permission once per process. A second prompt is
   * pointless: the system remembers the answer, and `publish` reports the state.
   */
  private static async ensurePermission(): Promise<void> {
    if (ProfileUpdaterNotifications.asked) {
      return;
    }
    ProfileUpdaterNotifications.asked = true;
    const context: common.UIAbilityContext | null = Preferences.get().abilityContext();
    if (context === null) {
      return;
    }
    try {
      await notificationManager.requestEnableNotification(context);
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Notification permission not granted: ${err.code} ${err.message}`);
    }
  }
}
