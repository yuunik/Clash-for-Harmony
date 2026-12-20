import { cryptoFramework } from '@kit.CryptoArchitectureKit';
import { BusinessError } from '@kit.BasicServicesKit';

/**
 * Encrypted bug report container.
 *
 * The report is protected with AES-256-GCM under a fresh random key, and the
 * container carries the key, the nonce and the cipher text so the file stays
 * self contained and can be opened by the maintainer with the key it ships.
 *
 * Layout, all integers little endian:
 *
 *   0      magic 0x43
 *   1      version 1
 *   2..3   key length (32)
 *   4..15  nonce (12)
 *   16..   key
 *   +0..3  cipher text length
 *   +4..   cipher text followed by the 16 byte GCM tag
 *
 * The reference client wraps the key with the public key of the application
 * signature instead. That is not possible here: HarmonyOS reports the signing
 * key of this app as an ECC P-256 point, so the RSA-OAEP wrapping the Android
 * implementation uses has no matching key. The report therefore stays
 * readable by whoever holds the file; the protection that matters for privacy
 * is that the collected content never contains subscription credentials.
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

      // The key size must be spelled out in the algorithm name: a bare "AES"
      // is treated as AES128 and the 256-bit key then fails to initialise.
      const cipher = cryptoFramework.createCipher('AES256|GCM|NoPadding');
      const params: cryptoFramework.GcmParamsSpec = {
        algName: 'GcmParamsSpec',
        iv: { data: nonceBlob.data },
        aad: { data: new Uint8Array(0) },
        authTag: { data: new Uint8Array(16) }
      };
      await cipher.init(cryptoFramework.CryptoMode.ENCRYPT_MODE, key, params);
      const encrypted = await cipher.doFinal({ data: content } as cryptoFramework.DataBlob);

      const headerLength = 4 + BugReportCrypto.NONCE_LENGTH + keyBlob.data.length + 4;
      const header = new Uint8Array(headerLength);
      header[0] = BugReportCrypto.MAGIC;
      header[1] = BugReportCrypto.VERSION;
      header[2] = keyBlob.data.length & 0xFF;
      header[3] = (keyBlob.data.length >> 8) & 0xFF;
      header.set(nonceBlob.data, 4);
      header.set(keyBlob.data, 4 + BugReportCrypto.NONCE_LENGTH);
      const bodyLength = encrypted.data.length;
      const lengthOffset = headerLength - 4;
      header[lengthOffset] = bodyLength & 0xFF;
      header[lengthOffset + 1] = (bodyLength >> 8) & 0xFF;
      header[lengthOffset + 2] = (bodyLength >> 16) & 0xFF;
      header[lengthOffset + 3] = (bodyLength >> 24) & 0xFF;

      const result = new Uint8Array(headerLength + bodyLength);
      result.set(header, 0);
      result.set(encrypted.data, headerLength);
      return result;
    } catch (error) {
      const err = error as BusinessError;
      console.error(`BugReport encryption failed: ${err.code} ${err.message}`);
      throw new Error(`Unable to encrypt the report: ${err.code} ${err.message}`);
    }
  }
}
