import { fileIo, picker } from '@kit.CoreFileKit';
import { common } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';
import { CoreService } from './CoreService';
import { BugReportCrypto } from './BugReportCrypto';
import { ProfileFiles } from '../common/ProfileFiles';

/**
 * Collects the diagnostic information of the app and stores it as an
 * encrypted archive, mirroring the Android `BugReporter`.
 *
 * The report contains the state of the core, the listeners and the profiles,
 * so a user can share it without revealing the credentials of the
 * subscription.
 */
export class BugReporter {
  /**
   * Creates the report and lets the user pick the destination file.
   *
   * The reference client offers a plain text report for the case where the
   * crypto kit refuses to run: a report that cannot be produced is worse than
   * one the user has to read before sending, and the settings page asks which
   * of the two is wanted instead of hiding the fallback.
   */
  static async create(context: common.Context, encrypt: boolean = true): Promise<string> {
    const content = await BugReporter.collect();
    if (!encrypt) {
      return BugReporter.save(context, content, 'clash-bugreport.txt');
    }
    const encrypted = await BugReportCrypto.encrypt(content);
    return BugReporter.save(context, encrypted, 'clash-bugreport.bin');
  }

  /** Collects the plain text report. */
  private static async collect(): Promise<Uint8Array> {
    const core = CoreService.get();
    const lines: string[] = [];
    lines.push('=== Clash for Harmony BugReport ===');
    lines.push(`time: ${new Date().toISOString()}`);

    lines.push('');
    lines.push('--- core status ---');
    try {
      const status = await core.api.getStatus();
      lines.push(JSON.stringify(status));
    } catch (error) {
      lines.push(`unavailable: ${BugReporter.describe(error)}`);
    }

    lines.push('');
    lines.push('--- general config ---');
    try {
      const general = await core.api.getGeneral();
      lines.push(JSON.stringify(general));
    } catch (error) {
      lines.push(`unavailable: ${BugReporter.describe(error)}`);
    }

    lines.push('');
    lines.push('--- listeners ---');
    try {
      const listeners = await core.api.getListeners();
      for (const listener of listeners) {
        // The secret of the external controller is never written to a report.
        lines.push(`${listener.type}: enabled=${listener.enabled}`);
      }
    } catch (error) {
      lines.push(`unavailable: ${BugReporter.describe(error)}`);
    }

    lines.push('');
    lines.push('--- profiles ---');
    try {
      const profiles = await core.api.getProfiles();
      for (const profile of profiles) {
        lines.push(`${profile.attributes.name}: updated=${profile.attributes.updatedAt}`);
      }
    } catch (error) {
      lines.push(`unavailable: ${BugReporter.describe(error)}`);
    }

    lines.push('');
    lines.push('--- traffic ---');
    const snapshot = core.snapshot;
    lines.push(`up=${snapshot.traffic.up} down=${snapshot.traffic.down}`);
    lines.push(`connections=${snapshot.connections.now}`);

    return ProfileFiles.encodeUtf8(lines.join('\n'));
  }

  /** Lets the user pick a file and writes the report into it. */
  private static async save(context: common.Context, content: Uint8Array, fileName: string): Promise<string> {
    const pickerInstance = new picker.DocumentViewPicker(context);
    const options = new picker.DocumentSaveOptions();
    options.newFileNames = [fileName];
    const uris = await pickerInstance.save(options);
    if (uris.length === 0) {
      return '';
    }
    const uri = uris[0];
    try {
      const file = fileIo.openSync(uri, fileIo.OpenMode.READ_WRITE | fileIo.OpenMode.TRUNC);
      try {
        fileIo.writeSync(file.fd, content.buffer as ArrayBuffer);
      } finally {
        fileIo.closeSync(file);
      }
      // The picker can hand back a uri that silently accepted nothing, so the
      // report only counts as saved when the file really holds every byte.
      const written = fileIo.statSync(uri).size;
      if (written !== content.byteLength) {
        throw new Error(`report truncated: ${written}/${content.byteLength}`);
      }
      return uri;
    } catch (error) {
      throw error as Error;
    }
  }

  /** Converts a thrown value into a readable message. */
  private static describe(error: Object | undefined): string {
    if (error === undefined || error === null) {
      return 'Unknown';
    }
    const business = error as BusinessError;
    if (business.message !== undefined && business.message.length > 0) {
      return business.message;
    }
    return 'Unknown';
  }
}
