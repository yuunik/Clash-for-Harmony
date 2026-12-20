import { HdsSnackBar, SnackBarIconType, SnackBarOperationType } from '@kit.UIDesignKit';

/**
 * Application-wide operation feedback.
 *
 * The reference client routes every operation result through one global
 * snackbar host. HarmonyOS exposes the same surface as `HdsSnackBar`, which is
 * bound to a `UIContext` instead of a host component, so this helper is the
 * single entry point every page calls.
 *
 * Plain toasts are reserved for instantaneous copy confirmations; anything
 * that reports the outcome of an action (saved, failed, rejected) goes here.
 */
export class Feedback {
  private static readonly DURATION_MS: number = 4000;

  /** Reports a failed operation. */
  static error(uiContext: UIContext, message: string): void {
    if (message.length === 0) {
      return;
    }
    Feedback.show(uiContext, message, true);
  }

  /** Reports a successful operation. */
  static info(uiContext: UIContext, message: string): void {
    if (message.length === 0) {
      return;
    }
    Feedback.show(uiContext, message, false);
  }

  private static show(uiContext: UIContext, message: string, isError: boolean): void {
    try {
      const bar = new HdsSnackBar(uiContext);
      bar.show(
        { iconType: SnackBarIconType.SMALL },
        { content: message },
        {
          operationType: SnackBarOperationType.CLOSE_BUTTON_ONLY,
          closeButtonAccessibilityText: $r('app.string.i18n_window_close')
        },
        { duration: Feedback.DURATION_MS }
      );
    } catch (error) {
      // Devices without the HDS pattern fall back to the platform toast so the
      // user still sees the result instead of a silent no-op.
      try {
        uiContext.getPromptAction().showToast({
          message: message,
          duration: isError ? Feedback.DURATION_MS : 2000
        });
      } catch (toastError) {
        console.warn(`Unable to show feedback: ${message}`);
      }
    }
  }
}
