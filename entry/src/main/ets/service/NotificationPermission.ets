import { notificationManager } from '@kit.NotificationKit';
import { common } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';

/**
 * One prompt for the notification permission.
 *
 * Publishing notifications is what makes a tunnel readable from the launcher,
 * so the app asks once, the first time it is about to use one. A second prompt
 * cannot change the answer the system already stored, which is why the attempt
 * is remembered and the publish result is what tells the caller the truth.
 */
export class NotificationPermission {
  private static asked: boolean = false;

  /** Asks for the permission unless it is already granted or was asked before. */
  static async ensure(context: common.UIAbilityContext): Promise<void> {
    if (NotificationPermission.asked) {
      return;
    }
    NotificationPermission.asked = true;
    try {
      const enabled: boolean = await notificationManager.isNotificationEnabled();
      if (enabled) {
        return;
      }
      await notificationManager.requestEnableNotification(context);
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Notification permission not granted: ${err.code} ${err.message}`);
    }
  }
}
