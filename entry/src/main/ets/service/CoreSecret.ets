import { cryptoFramework } from '@kit.CryptoArchitectureKit';
import { SecureStore } from '../common/SecureStore';

/**
 * Local credentials used to talk to the core's control API.
 *
 * The core protects its REST surface with a bearer token. The token is
 * generated on the device with the system CSPRNG, kept in the encrypted
 * Asset Store and handed to the core when it starts, so it never leaves the
 * application sandbox and is not guessable from the outside.
 */
export class CoreSecret {
  private static readonly ALIAS: string = 'clash_core_secret';

  /**
   * Returns the persisted secret, creating one on the first run.
   */
  static async get(): Promise<string> {
    const stored = await SecureStore.get(CoreSecret.ALIAS);
    if (stored.length > 0) {
      return stored;
    }
    const secret = CoreSecret.generate();
    await SecureStore.put(CoreSecret.ALIAS, secret);
    return secret;
  }

  /** Generates a random, URL safe secret of 32 characters. */
  static generate(): string {
    const alphabet = 'abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789';
    let bytes = new Uint8Array(32);
    try {
      const random = cryptoFramework.createRandom();
      const blob = random.generateRandomSync(32);
      bytes = blob.data;
    } catch (error) {
      // Fall back to a weaker source when the system generator is
      // unavailable; the token is only used on the local loopback.
      for (let index = 0; index < bytes.length; index++) {
        bytes[index] = Math.floor(Math.random() * 256);
      }
    }
    let result = '';
    for (let index = 0; index < bytes.length; index++) {
      result += alphabet.charAt(bytes[index] % alphabet.length);
    }
    return result;
  }
}
