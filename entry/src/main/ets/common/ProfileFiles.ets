import { fileIo, picker } from '@kit.CoreFileKit';
import { util } from '@kit.ArkTS';
import { zlib } from '@kit.BasicServicesKit';
import { common } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';

/**
 * File helpers backing the profile creator and editor.
 *
 * The Android client uploads local clash configurations to the core as a
 * gzip-compressed, Base64-encoded payload; the same encoding is applied here
 * so the core accepts the session exactly like the reference implementation.
 */
export class ProfileFiles {
  /** Picks a single document and returns its content URI. */
  static async pickDocument(context: common.Context, suffixFilters: string[]): Promise<string> {
    const documentPicker = new picker.DocumentViewPicker(context);
    const options = new picker.DocumentSelectOptions();
    options.maxSelectNumber = 1;
    if (suffixFilters.length > 0) {
      options.fileSuffixFilters = suffixFilters;
    }
    const uris = await documentPicker.select(options);
    if (uris.length === 0) {
      return '';
    }
    return uris[0];
  }

  /** Reads the whole content of a document as bytes. */
  static async readBytes(uri: string): Promise<Uint8Array> {
    const file = fileIo.openSync(uri, fileIo.OpenMode.READ_ONLY);
    try {
      const stat = fileIo.statSync(file.fd);
      const buffer = new ArrayBuffer(stat.size);
      fileIo.readSync(file.fd, buffer);
      return new Uint8Array(buffer);
    } finally {
      fileIo.closeSync(file);
    }
  }

  /** Reads the whole content of a document as text. */
  static async readText(uri: string): Promise<string> {
    const bytes = await ProfileFiles.readBytes(uri);
    return ProfileFiles.decodeUtf8(bytes);
  }

  /**
   * Encodes the given bytes the way the core expects an uploaded
   * configuration: gzip first, then Base64.
   */
  static async encodeUpload(bytes: Uint8Array): Promise<string> {
    const compressed = await ProfileFiles.gzip(bytes);
    return new util.Base64Helper().encodeToStringSync(compressed);
  }

  /**
   * Compresses the given bytes with gzip.
   *
   * The `zlib` module only exposes file based gzip streams, so the payload is
   * staged in a temporary file inside the application cache directory.
   */
  static async gzip(bytes: Uint8Array): Promise<Uint8Array> {
    const source: ArrayBuffer = bytes.buffer.slice(
      bytes.byteOffset, bytes.byteOffset + bytes.byteLength) as ArrayBuffer;
    const gzip = zlib.createGZipSync();
    // `gzwrite` requires a file descriptor bound to a gzip stream, so the
    // compressed output is produced through an in-memory temporary file.
    const temporary = ProfileFiles.createTemporaryFile();
    try {
      const file = fileIo.openSync(temporary, fileIo.OpenMode.CREATE | fileIo.OpenMode.READ_WRITE |
        fileIo.OpenMode.TRUNC);
      try {
        await gzip.gzdopen(file.fd, 'wb');
        await gzip.gzwrite(source, bytes.byteLength);
        await gzip.gzclosew();
      } finally {
        fileIo.closeSync(file);
      }
      return await ProfileFiles.readBytes(temporary);
    } finally {
      try {
        fileIo.unlinkSync(temporary);
      } catch (error) {
        // The temporary file is best-effort cleanup.
      }
    }
  }

  /** Creates an empty temporary file inside the application cache. */
  private static createTemporaryFile(): string {
    const cache = ProfileFiles.cacheDirectory();
    return `${cache}/clash-upload-${Date.now()}.tmp`;
  }

  /** Returns the application cache directory. */
  static cacheDirectory(): string {
    return '/data/storage/el2/base/cache';
  }

  /** Encodes a string into UTF-8 bytes. */
  static encodeUtf8(value: string): Uint8Array {
    const bytes: number[] = [];
    for (let index = 0; index < value.length; index++) {
      const code = value.charCodeAt(index);
      if (code < 0x80) {
        bytes.push(code);
      } else if (code < 0x800) {
        bytes.push(0xC0 | (code >> 6), 0x80 | (code & 0x3F));
      } else if (code >= 0xD800 && code <= 0xDBFF && index + 1 < value.length) {
        const next = value.charCodeAt(index + 1);
        const point = 0x10000 + ((code - 0xD800) << 10) + (next - 0xDC00);
        bytes.push(
          0xF0 | (point >> 18),
          0x80 | ((point >> 12) & 0x3F),
          0x80 | ((point >> 6) & 0x3F),
          0x80 | (point & 0x3F)
        );
        index++;
      } else {
        bytes.push(0xE0 | (code >> 12), 0x80 | ((code >> 6) & 0x3F), 0x80 | (code & 0x3F));
      }
    }
    return new Uint8Array(bytes);
  }

  /** Decodes UTF-8 bytes into a string. */
  static decodeUtf8(bytes: Uint8Array): string {
    let result = '';
    let index = 0;
    while (index < bytes.length) {
      const byte = bytes[index];
      let codePoint: number;
      let size: number;
      if (byte < 0x80) {
        codePoint = byte;
        size = 1;
      } else if ((byte & 0xE0) === 0xC0) {
        codePoint = byte & 0x1F;
        size = 2;
      } else if ((byte & 0xF0) === 0xE0) {
        codePoint = byte & 0x0F;
        size = 3;
      } else {
        codePoint = byte & 0x07;
        size = 4;
      }
      for (let offset = 1; offset < size && index + offset < bytes.length; offset++) {
        codePoint = (codePoint << 6) | (bytes[index + offset] & 0x3F);
      }
      result += String.fromCodePoint(codePoint);
      index += size;
    }
    return result;
  }

  /** Returns the last path segment of a content URI. */
  static displayName(uri: string): string {
    const index = uri.lastIndexOf('/');
    if (index < 0 || index === uri.length - 1) {
      return 'unknown';
    }
    const name = uri.substring(index + 1);
    return name.length > 0 ? name : 'unknown';
  }

  /** Converts a thrown value into a readable message. */
  static describe(error: Object | undefined): string {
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
