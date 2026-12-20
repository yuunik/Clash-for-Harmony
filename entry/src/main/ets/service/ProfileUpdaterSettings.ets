import { Preferences, PreferenceKeys } from '../common/Preferences';
import { ClashProfileUpdater } from '../model/ClashModels';

/** Retries above this are treated as a typo rather than an intention. */
const MAX_RETRY_LIMIT: number = 10;
const DEFAULT_MAX_RETRY: number = 3;

/** The stored shape of the updater settings; every field is optional on read. */
interface StoredUpdater {
  notifyOnSuccess?: boolean;
  notifyOnFailure?: boolean;
  maxRetryCount?: number;
  withTunnel?: boolean;
}

/**
 * The "配置更新" settings, persisted on the device.
 *
 * The reference client keeps these in the core's profile config, so every
 * automatic update reads them back from the core. This app has no settings
 * service on the kernel side, and an automatic update runs in the UI process
 * even while the tunnel is down, so the values live in preferences and both the
 * settings page and the scheduler read them here.
 */
export class ProfileUpdaterSettings {
  /** What the reference client ships with. */
  static defaults(): ClashProfileUpdater {
    return {
      notify: { onSuccess: true, onFailure: true },
      maxRetryCount: DEFAULT_MAX_RETRY,
      withTunnel: false
    };
  }

  static async get(): Promise<ClashProfileUpdater> {
    const raw = await Preferences.get().getString(PreferenceKeys.PROFILES_UPDATER, '');
    if (raw.length === 0) {
      return ProfileUpdaterSettings.defaults();
    }
    let stored: StoredUpdater;
    try {
      stored = JSON.parse(raw) as StoredUpdater;
    } catch (error) {
      return ProfileUpdaterSettings.defaults();
    }
    return ProfileUpdaterSettings.sanitize({
      notify: {
        onSuccess: stored.notifyOnSuccess ?? true,
        onFailure: stored.notifyOnFailure ?? true
      },
      maxRetryCount: stored.maxRetryCount ?? DEFAULT_MAX_RETRY,
      withTunnel: stored.withTunnel ?? false
    });
  }

  static async put(value: ClashProfileUpdater): Promise<void> {
    const clean = ProfileUpdaterSettings.sanitize(value);
    const stored: StoredUpdater = {
      notifyOnSuccess: clean.notify.onSuccess,
      notifyOnFailure: clean.notify.onFailure,
      maxRetryCount: clean.maxRetryCount,
      withTunnel: clean.withTunnel
    };
    await Preferences.get().putString(PreferenceKeys.PROFILES_UPDATER, JSON.stringify(stored));
  }

  private static sanitize(value: ClashProfileUpdater): ClashProfileUpdater {
    const retries = Math.floor(value.maxRetryCount);
    return {
      notify: {
        onSuccess: value.notify.onSuccess,
        onFailure: value.notify.onFailure
      },
      maxRetryCount: isNaN(retries) || retries < 0
        ? 0
        : (retries > MAX_RETRY_LIMIT ? MAX_RETRY_LIMIT : retries),
      withTunnel: value.withTunnel
    };
  }
}
