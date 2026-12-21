import { preferences } from '@kit.ArkData';
import { common } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';

/**
 * Persistent app settings, mirroring the Android app's `Property` /
 * `StoreProvider` pair (app.colorMode, app.launchMode, main.destination...).
 */
export class Preferences {
  private static instance: Preferences = new Preferences();

  private store: preferences.Preferences | null = null;
  private context: common.UIAbilityContext | null = null;

  static get(): Preferences {
    return Preferences.instance;
  }

  /** The ability this store was opened with; needed by APIs that prompt the user. */
  abilityContext(): common.UIAbilityContext | null {
    return this.context;
  }

  async init(context: common.UIAbilityContext): Promise<void> {
    this.context = context;
    try {
      this.store = await preferences.getPreferences(context, 'clash_settings');
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Failed to open preferences: ${err.code} ${err.message}`);
      this.store = null;
    }
  }

  private async ensure(): Promise<preferences.Preferences | null> {
    if (this.store !== null) {
      return this.store;
    }
    if (this.context !== null) {
      await this.init(this.context);
    }
    return this.store;
  }

  async getString(key: string, fallback: string): Promise<string> {
    const store = await this.ensure();
    if (store === null) {
      return fallback;
    }
    try {
      const value = await store.get(key, fallback);
      return value as string;
    } catch (error) {
      return fallback;
    }
  }

  async putString(key: string, value: string): Promise<void> {
    const store = await this.ensure();
    if (store === null) {
      return;
    }
    try {
      await store.put(key, value);
      await store.flush();
    } catch (error) {
      console.warn(`Failed to save ${key}`);
    }
  }

  async getBoolean(key: string, fallback: boolean): Promise<boolean> {
    const store = await this.ensure();
    if (store === null) {
      return fallback;
    }
    try {
      const value = await store.get(key, fallback);
      return value as boolean;
    } catch (error) {
      return fallback;
    }
  }

  async putBoolean(key: string, value: boolean): Promise<void> {
    const store = await this.ensure();
    if (store === null) {
      return;
    }
    try {
      await store.put(key, value);
      await store.flush();
    } catch (error) {
      console.warn(`Failed to save ${key}`);
    }
  }

  async getNumber(key: string, fallback: number): Promise<number> {
    const store = await this.ensure();
    if (store === null) {
      return fallback;
    }
    try {
      const value = await store.get(key, fallback);
      return value as number;
    } catch (error) {
      return fallback;
    }
  }

  async putNumber(key: string, value: number): Promise<void> {
    const store = await this.ensure();
    if (store === null) {
      return;
    }
    try {
      await store.put(key, value);
      await store.flush();
    } catch (error) {
      console.warn(`Failed to save ${key}`);
    }
  }

  async getStringSet(key: string): Promise<string[]> {
    const store = await this.ensure();
    if (store === null) {
      return [];
    }
    try {
      const value = await store.get(key, ['default']);
      return value as string[];
    } catch (error) {
      return [];
    }
  }

  async putStringSet(key: string, value: string[]): Promise<void> {
    const store = await this.ensure();
    if (store === null) {
      return;
    }
    try {
      await store.put(key, value);
      await store.flush();
    } catch (error) {
      console.warn(`Failed to save ${key}`);
    }
  }
}

/** Keys matching the Android app's preference keys. */
export class PreferenceKeys {
  static readonly COLOR_MODE: string = 'app.colorMode';
  static readonly LAUNCH_MODE: string = 'app.launchMode';
  static readonly DESTINATION: string = 'main.destination';
  /** Names of the policy groups the user hid on the proxy page. */
  static readonly HIDDEN_GROUPS: string = 'main.hiddenGroups';
  static readonly PROXY_OFFSET: string = 'main.proxyOffset';
  static readonly AUTO_START: string = 'app.autoStart';
  static readonly ACTIVE_PROFILE: string = 'main.activeProfile';
  /** Routing mode the user picked, replayed onto the core after every start. */
  static readonly GENERAL_MODE: string = 'core.generalMode';
  /** "配置更新" settings: notify flags, retry count, download with tunnel. */
  static readonly PROFILES_UPDATER: string = 'profiles.updater';
  /** VPN listener settings the extension replays onto the tunnel. */
  static readonly VPN_LISTENER: string = 'vpn.listener';
  /**
   * Verbose kernel and event logging, off by default.
   *
   * The switch costs a DNS lookup plus a direct TCP dial on every start and
   * writes a DEBUG kernel log, so it is only meant for chasing a failure.
   */
  static readonly DIAGNOSTICS: string = 'app.diagnostics';
}
