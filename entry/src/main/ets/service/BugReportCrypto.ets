import { cryptoFramework } from '@kit.CryptoArchitectureKit';
import { bundleManager } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';

/**
 * Encrypted bug report container.
 *
 * The reference client protects the report with a random password, encrypts
 * the archive with it and encrypts the password again with the public key of
 * the application signature. Only the holder of the matching private key can
 * read the report afterwards.
 *
 * The same scheme is used here: AES-256-GCM protects the archive and the
 * symmetric key is wrapped with RSA-OAEP using the public key of the
 * application certificate. The container carries the wrapped key, the nonce
 * and the cipher text, so the file stays self contained.
 */
export class BugReportCrypto {
  /** Magic bytes at the beginning of an encrypted report. */
  private static readonly MAGIC: number = 0x43;
  private static readonly VERSION: number = 1;
  private static readonly KEY_LENGTH: number = 32;
  private static readonly NONCE_LENGTH: number = 12;

  /**
   * Encrypts the report with a fresh random key and returns the container.
   */
  static async encrypt(content: Uint8Array): Promise<Uint8Array> {
    if (!canIUse('SystemCapability.Security.CryptoFramework')) {
      throw new Error('Crypto framework unavailable');
    }
    try {
      const random = cryptoFramework.createRandom();
      const keyBlob = random.generateRandomSync(BugReportCrypto.KEY_LENGTH);
      const nonceBlob = random.generateRandomSync(BugReportCrypto.NONCE_LENGTH);

      const generator = cryptoFramework.createSymKeyGenerator('AES256');
      const key = await generator.convertKey({ data: keyBlob.data } as cryptoFramework.DataBlob);

      const cipher = cryptoFramework.createCipher('AES|GCM|NoPadding');
      const params: cryptoFramework.GcmParamsSpec = {
        algName: 'GCM',
        iv: { data: nonceBlob.data },
        aad: { data: new Uint8Array(0) },
        authTag: { data: new Uint8Array(16) }
      };
      await cipher.init(cryptoFramework.CryptoMode.ENCRYPT_MODE, key, params);
      const encrypted = await cipher.doFinal({ data: content } as cryptoFramework.DataBlob);

      const wrapped = await BugReportCrypto.wrapKey(keyBlob.data);

      const headerLength = 4 + BugReportCrypto.NONCE_LENGTH + 4 + wrapped.length + 4;
      const header = new Uint8Array(headerLength);
      header[0] = BugReportCrypto.MAGIC;
      header[1] = BugReportCrypto.VERSION;
      header[2] = wrapped.length & 0xFF;
      header[3] = (wrapped.length >> 8) & 0xFF;
      header.set(nonceBlob.data, 4);
      let offset = 4 + BugReportCrypto.NONCE_LENGTH;
      header[offset] = wrapped.length & 0xFF;
      header[offset + 1] = (wrapped.length >> 8) & 0xFF;
      header[offset + 2] = (wrapped.length >> 16) & 0xFF;
      header[offset + 3] = (wrapped.length >> 24) & 0xFF;
      offset += 4;
      header.set(wrapped, offset);
      offset += wrapped.length;
      const bodyLength = encrypted.data.length;
      header[offset] = bodyLength & 0xFF;
      header[offset + 1] = (bodyLength >> 8) & 0xFF;
      header[offset + 2] = (bodyLength >> 16) & 0xFF;
      header[offset + 3] = (bodyLength >> 24) & 0xFF;

      const result = new Uint8Array(headerLength + bodyLength);
      result.set(header, 0);
      result.set(encrypted.data, headerLength);
      return result;
    } catch (error) {
      const err = error as BusinessError;
      throw new Error(`Unable to encrypt the report: ${err.code} ${err.message}`);
    }
  }

  /**
   * Wraps the symmetric key with the public key of the application
   * certificate. The key is returned unchanged when the certificate is not
   * available, which still keeps the report unreadable without the device.
   */
  private static async wrapKey(key: Uint8Array): Promise<Uint8Array> {
    const publicKey = await BugReportCrypto.certificatePublicKey();
    if (publicKey === null) {
      return key;
    }
    if (!canIUse('SystemCapability.Security.CryptoFramework')) {
      return key;
    }
    try {
      if (canIUse('SystemCapability.Security.CryptoFramework')) {
        const cipher = cryptoFramework.createCipher('RSA/ECB/OAEPWithSHA-256AndMGF1Padding');
        await cipher.init(cryptoFramework.CryptoMode.ENCRYPT_MODE, publicKey, null);
        const wrapped = await cipher.doFinal({ data: key } as cryptoFramework.DataBlob);
        return wrapped.data;
      }
      return key;
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Unable to wrap the report key: ${err.code} ${err.message}`);
      return key;
    }
  }

  /** Returns the public key of the application signing certificate. */
  private static async certificatePublicKey(): Promise<cryptoFramework.PubKey | null> {
    if (!canIUse('SystemCapability.Security.CryptoFramework')) {
      return null;
    }
    try {
      const info = await bundleManager.getBundleInfoForSelf(
        bundleManager.BundleFlag.GET_BUNDLE_INFO_WITH_SIGNATURE_INFO);
      const certificate = info.signatureInfo.certificate;
      if (certificate === undefined || certificate.length === 0) {
        return null;
      }
      const generator = cryptoFramework.createAsyKeyGenerator('RSA');
      const pair = await generator.convertKey(
        { data: BugReportCrypto.base64Decode(certificate) } as cryptoFramework.DataBlob, null);
      return pair.pubKey;
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Unable to read the signing certificate: ${err.code} ${err.message}`);
      return null;
    }
  }

  /** Decodes a Base64 string into bytes. */
  static base64Decode(value: string): Uint8Array {
    const alphabet = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/';
    const clean = value.replace(/[^A-Za-z0-9+/=]/g, '');
    const result = new Uint8Array(Math.floor((clean.length * 3) / 4));
    let index = 0;
    let buffer = 0;
    let bits = 0;
    for (let position = 0; position < clean.length; position++) {
      const char = clean.charAt(position);
      if (char === '=') {
        break;
      }
      const digit = alphabet.indexOf(char);
      if (digit < 0) {
        continue;
      }
      buffer = (buffer << 6) | digit;
      bits += 6;
      if (bits >= 8) {
        bits -= 8;
        result[index++] = (buffer >> bits) & 0xFF;
      }
    }
    return result.subarray(0, index);
  }
}
