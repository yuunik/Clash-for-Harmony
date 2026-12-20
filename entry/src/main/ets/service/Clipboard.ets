import { pasteboard } from '@kit.BasicServicesKit';

/**
 * Plain-text clipboard access.
 *
 * Both uses in this app copy text the user asked for - a profile link and the
 * diagnostics block - so nothing is written behind their back.
 */
export class Clipboard {
  /** Copies the text; false means the system refused the write. */
  static async copy(text: string): Promise<boolean> {
    if (text.length === 0) {
      return false;
    }
    try {
      const data: pasteboard.PasteData = pasteboard.createData(pasteboard.MIMETYPE_TEXT_PLAIN, text);
      await pasteboard.getSystemPasteboard().setData(data);
      return true;
    } catch (error) {
      const err = error as Error;
      console.warn(`Clipboard write failed: ${err.message}`);
      return false;
    }
  }
}
