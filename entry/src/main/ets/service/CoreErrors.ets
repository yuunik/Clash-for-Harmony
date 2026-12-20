import { I18n } from '../common/I18n';
import { BusinessError } from '@kit.BasicServicesKit';

/**
 * Raised by the in-process core placeholder when a caller asks it to change
 * state only a running kernel can own (mode, listeners, providers, network
 * settings, statistics).
 *
 * Returning success without a kernel made every write look applied while
 * nothing happened; the placeholder is read-only now so the UI can state the
 * real reason instead of showing stale values.
 */
export class CoreNotRunningError extends Error {
  constructor() {
    super('core not running');
    this.name = 'CoreNotRunningError';
  }
}

/**
 * Raised when the user reaches a listener this build can never configure, such
 * as the system proxy or the redirect listener. HarmonyOS has no equivalent for
 * them, so the page states the reason instead of letting an edit look applied.
 */
export class ListenerUnsupportedError extends Error {
  readonly listenerType: string;

  constructor(listenerType: string) {
    super(`listener ${listenerType} cannot be configured on this platform`);
    this.name = 'ListenerUnsupportedError';
    this.listenerType = listenerType;
  }
}

/** Turns a core failure into the message shown to the user. */
export class CoreErrors {
  /**
   * Whether a kernel is currently serving the runtime surface. A setting the
   * app owns but the kernel does not expose is a different situation from a
   * client with no kernel at all, so the message differs.
   */
  private static kernelRunning: boolean = false;

  static setKernelRunning(running: boolean): void {
    CoreErrors.kernelRunning = running;
  }

  /**
   * Resolves the localised text for {@link CoreNotRunningError}; every other
   * failure keeps the message the core reported.
   */
  static describe(error: Error): string {
    if (error instanceof CoreNotRunningError) {
      return CoreErrors.kernelRunning
        ? I18n.text($r('app.string.i18n_core_setting_unsupported'))
        : I18n.text($r('app.string.i18n_core_not_running'));
    }
    if (error instanceof ListenerUnsupportedError) {
      return I18n.format($r('app.string.i18n_core_listener_unsupported'), [error.listenerType]);
    }
    // A failed fetch reaches the user through this same path, and the HTTP
    // client reports it as a bare number, which says nothing on its own.
    const business = error as BusinessError;
    const mapped = CoreErrors.networkReason(business.code);
    return mapped.length > 0 ? mapped : error.message;
  }

  /** Short reason for the network failures the HTTP client reports by code. */
  private static networkReason(code: number): string {
    switch (code) {
      case 2300006:
        return I18n.text($r('app.string.i18n_core_reason_refused'));
      case 2300007:
        return I18n.text($r('app.string.i18n_core_reason_host_not_found'));
      case 2300028:
        return I18n.text($r('app.string.i18n_core_reason_timeout'));
      case 2300035:
        return I18n.text($r('app.string.i18n_core_reason_out_of_memory'));
      case 2300052:
        return I18n.text($r('app.string.i18n_core_reason_empty_response'));
      case 2300060:
        return I18n.text($r('app.string.i18n_core_reason_connection_closed'));
      default:
        return '';
    }
  }
}
