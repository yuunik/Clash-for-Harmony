import { HdsSnackBar, SnackBarIconType, SnackBarOperationType } from '@kit.UIDesignKit';

/**
 * Application-wide operation feedback.
 *
 * The reference client routes every operation result through one global
 * snackbar host. HarmonyOS exposes the same surface as `HdsSnackBar`, which is
 * bound to a `UIContext` and stacks a new bar on every `show`, so this helper
 * keeps the single visible bar itself: a new message dismisses the previous one
 * first. Tapping an unavailable control repeatedly therefore refreshes one bar
 * instead of piling up several.
 *
 * Plain toasts are reserved for instantaneous copy confirmations; anything
 * that reports the outcome of an action (saved, failed, rejected) goes here.
 */
export class Feedback {
  private static readonly DURATION_MS: number = 4000;
  private static bar: HdsSnackBar | null = null;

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
    Feedback.dismiss();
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
      Feedback.bar = bar;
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

  private static dismiss(): void {
    const previous = Feedback.bar;
    Feedback.bar = null;
    if (previous === null) {
      return;
    }
    try {
      previous.dismiss();
    } catch (error) {
      // A bar whose window has already gone away needs no dismissal.
      console.warn('Unable to dismiss the previous feedback');
    }
  }
}
