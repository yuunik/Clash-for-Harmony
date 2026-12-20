import { Preferences, PreferenceKeys } from '../common/Preferences';
import { ClashAccessControlConfig, ClashListenerConfig } from '../model/ClashModels';
import { VpnAccessControlMode, VpnRouteMode } from './VpnPlan';

/** Stored shape of the VPN listener; every field is optional on read. */
interface StoredVpnListener {
  routeMode?: string;
  dnsHijack?: boolean;
  accessMode?: string;
  packages?: string[];
}

/**
 * The VPN listener's settings, persisted on the device.
 *
 * Nothing here belongs to the kernel: the tunnel is owned by the VPN extension
 * ability, which reads its plan from the app sandbox. Keeping the values in
 * preferences is what lets the page open and save them while the tunnel is down,
 * and it is the same plan {@link CoreService.syncVpnPlan} publishes.
 */
export class VpnListenerSettings {
  static async get(): Promise<ClashListenerConfig> {
    const raw = await Preferences.get().getString(PreferenceKeys.VPN_LISTENER, '');
    if (raw.length === 0) {
      return VpnListenerSettings.defaults();
    }
    let stored: StoredVpnListener;
    try {
      stored = JSON.parse(raw) as StoredVpnListener;
    } catch (error) {
      return VpnListenerSettings.defaults();
    }
    return VpnListenerSettings.normalize({
      type: 'VPN',
      routeMode: stored.routeMode ?? VpnRouteMode.AS_DEFAULT,
      dnsHijack: stored.dnsHijack ?? true,
      accessControl: {
        mode: stored.accessMode ?? VpnAccessControlMode.ALLOW_ALL,
        packages: stored.packages ?? []
      }
    });
  }

  static async put(value: ClashListenerConfig): Promise<void> {
    const clean = VpnListenerSettings.normalize(value);
    const accessControl = clean.accessControl;
    const stored: StoredVpnListener = {
      routeMode: clean.routeMode,
      dnsHijack: clean.dnsHijack,
      accessMode: accessControl?.mode,
      packages: accessControl?.packages ?? []
    };
    await Preferences.get().putString(PreferenceKeys.VPN_LISTENER, JSON.stringify(stored));
  }

  /** What the reference client starts from: route everything, hijack DNS. */
  private static defaults(): ClashListenerConfig {
    return {
      type: 'VPN',
      routeMode: VpnRouteMode.AS_DEFAULT,
      dnsHijack: true,
      accessControl: { mode: VpnAccessControlMode.ALLOW_ALL, packages: [] }
    };
  }

  /** Fills the gaps a stored value may have, so the page never renders blanks. */
  private static normalize(value: ClashListenerConfig): ClashListenerConfig {
    const route = value.routeMode ?? VpnRouteMode.AS_DEFAULT;
    const accessControl: ClashAccessControlConfig = {
      mode: value.accessControl?.mode ?? VpnAccessControlMode.ALLOW_ALL,
      packages: value.accessControl?.packages ?? []
    };
    return {
      type: 'VPN',
      routeMode: route.length > 0 ? route : VpnRouteMode.AS_DEFAULT,
      dnsHijack: value.dnsHijack ?? true,
      accessControl: accessControl
    };
  }
}
