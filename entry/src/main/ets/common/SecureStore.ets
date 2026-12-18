import { asset } from '@kit.AssetStoreKit';
import { BusinessError } from '@kit.BasicServicesKit';

/**
 * Encrypted storage for sensitive values.
 *
 * The reference client keeps the credentials of the core API and of the
 * external controller in plain files. Here the values are stored in the
 * system's Asset Store, which keeps them encrypted inside the system
 * key store and outside the reach of a device backup.
 */
export class SecureStore {
  /**
   * Stores a value, replacing the previous content of the same alias.
   */
  static async put(alias: string, value: string): Promise<void> {
    const secret: Uint8Array = SecureStore.encode(value);
    const query: asset.AssetMap = new Map();
    query.set(asset.Tag.ALIAS, SecureStore.encode(alias));
    try {
      await asset.query(query);
      const update: asset.AssetMap = new Map();
      update.set(asset.Tag.SECRET, secret);
      await asset.update(query, update);
      return;
    } catch (error) {
      // The asset does not exist yet, so it is created below.
    }
    const attributes: asset.AssetMap = new Map();
    attributes.set(asset.Tag.ALIAS, SecureStore.encode(alias));
    attributes.set(asset.Tag.SECRET, secret);
    attributes.set(asset.Tag.ACCESSIBILITY, asset.Accessibility.DEVICE_FIRST_UNLOCKED);
    try {
      await asset.add(attributes);
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Failed to store ${alias}: ${err.code} ${err.message}`);
    }
  }

  /** Reads a value, returning an empty string when it is not stored. */
  static async get(alias: string): Promise<string> {
    const query: asset.AssetMap = new Map();
    query.set(asset.Tag.ALIAS, SecureStore.encode(alias));
    query.set(asset.Tag.RETURN_TYPE, asset.ReturnType.ALL);
    try {
      const results = await asset.query(query);
      if (results.length === 0) {
        return '';
      }
      const secret = results[0].get(asset.Tag.SECRET);
      if (secret === undefined || typeof secret === 'boolean' || typeof secret === 'number') {
        return '';
      }
      return SecureStore.decode(secret);
    } catch (error) {
      return '';
    }
  }

  /** Removes a stored value. */
  static async remove(alias: string): Promise<void> {
    const query: asset.AssetMap = new Map();
    query.set(asset.Tag.ALIAS, SecureStore.encode(alias));
    try {
      await asset.remove(query);
    } catch (error) {
      // Removing a missing alias is not an error.
    }
  }

  /** Encodes a string into UTF-8 bytes. */
  private static encode(value: string): Uint8Array {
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
  private static decode(bytes: Uint8Array): string {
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
}
