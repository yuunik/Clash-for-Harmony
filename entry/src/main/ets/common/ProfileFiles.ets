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
  /** Application context used to resolve the sandbox directories. */
  private static context: common.Context | null = null;

  /** Binds the application context so the sandbox directories can be resolved. */
  static attach(context: common.Context): void {
    ProfileFiles.context = context;
  }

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
    try {
      const file = fileIo.openSync(uri, fileIo.OpenMode.READ_ONLY);
      try {
        const stat = fileIo.statSync(file.fd);
        const buffer = new ArrayBuffer(stat.size);
        fileIo.readSync(file.fd, buffer);
        return new Uint8Array(buffer);
      } finally {
        fileIo.closeSync(file);
      }
    } catch (error) {
      throw error as Error;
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
   * Decodes an uploaded configuration payload.
   *
   * The payload is the Base64 form of the gzip compressed file. The Android
   * client encodes it with the default Base64 flags, which inserts a line
   * break every 76 characters, so the whitespace is removed before decoding.
   * A payload that does not carry the gzip magic number is returned as-is,
   * which keeps plain Base64 uploads working as well.
   */
  static async decodeUpload(payload: string): Promise<Uint8Array> {
    const cleaned = payload.replace(/\s/g, '');
    if (cleaned.length === 0) {
      return new Uint8Array(0);
    }
    const compressed = new util.Base64Helper().decodeSync(cleaned);
    if (!ProfileFiles.isGzip(compressed)) {
      return compressed;
    }
    return ProfileFiles.gunzip(compressed);
  }

  /** Returns whether the given bytes start with the gzip magic number. */
  static isGzip(bytes: Uint8Array): boolean {
    return bytes.length >= 2 && bytes[0] === 0x1f && bytes[1] === 0x8b;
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
    const temporary = ProfileFiles.createTemporaryFile();
    try {
      await gzip.gzopen(temporary, 'wb');
      await gzip.gzwrite(source, bytes.byteLength);
      await gzip.gzclosew();
      return await ProfileFiles.readBytes(temporary);
    } catch (error) {
      throw error as Error;
    } finally {
      try {
        fileIo.unlinkSync(temporary);
      } catch (error) {
        // The temporary file is best-effort cleanup.
      }
    }
  }

  /**
   * Decompresses gzip data.
   *
   * The compressed payload is staged in a temporary file inside the
   * application cache directory, because the `zlib` module only exposes file
   * based gzip streams.
   */
  static async gunzip(bytes: Uint8Array): Promise<Uint8Array> {
    const source: ArrayBuffer = bytes.buffer.slice(
      bytes.byteOffset, bytes.byteOffset + bytes.byteLength) as ArrayBuffer;
    const gzip = zlib.createGZipSync();
    const temporary = ProfileFiles.createTemporaryFile();
    try {
      const file = fileIo.openSync(temporary, fileIo.OpenMode.CREATE | fileIo.OpenMode.READ_WRITE |
        fileIo.OpenMode.TRUNC);
      try {
        fileIo.writeSync(file.fd, source);
      } finally {
        fileIo.closeSync(file);
      }
      await gzip.gzopen(temporary, 'rb');
      const chunk = new ArrayBuffer(65536);
      const parts: Uint8Array[] = [];
      let total = 0;
      let read = await gzip.gzread(chunk);
      while (read > 0) {
        parts.push(new Uint8Array(chunk.slice(0, read)));
        total += read;
        read = await gzip.gzread(chunk);
      }
      await gzip.gzcloser();
      const result = new Uint8Array(total);
      let offset = 0;
      for (const part of parts) {
        result.set(part, offset);
        offset += part.length;
      }
      return result;
    } catch (error) {
      throw error as Error;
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
    try {
      if (!fileIo.accessSync(cache)) {
        fileIo.mkdirSync(cache, true);
      }
    } catch (error) {
      // The cache directory is created on first write; a failure here
      // surfaces when the temporary file cannot be opened.
    }
    return `${cache}/clash-upload-${Date.now()}.tmp`;
  }

  /** Returns the application cache directory, falling back to the default sandbox root. */
  static cacheDirectory(): string {
    const context = ProfileFiles.context;
    if (context !== null && context.cacheDir !== undefined && context.cacheDir.length > 0) {
      return context.cacheDir;
    }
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
