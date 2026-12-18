import { preferences } from '@kit.ArkData';
import { common } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';

/**
 * Route modes of the VPN listener, matching the core's `RouteMode` enum.
 */
export class VpnRouteMode {
  /** Route every destination through the tunnel. */
  static readonly AS_DEFAULT: string = 'AsDefault';
  /** Route everything but the private subnets through the tunnel. */
  static readonly EXCLUDES_PRIVATE: string = 'ExcludesPrivate';
  /** Do not insert any route. */
  static readonly NONE: string = 'None';
}

/**
 * Access control modes of the VPN listener, matching the core's
 * `AccessControlConfig.Mode` enum.
 */
export class VpnAccessControlMode {
  /** Every application is proxied. */
  static readonly ALLOW_ALL: string = 'AllowAll';
  /** Only the listed applications are proxied. */
  static readonly ALLOW_PACKAGES: string = 'AllowPackages';
  /** Every application except the listed ones is proxied. */
  static readonly DISALLOW_PACKAGES: string = 'DisallowPackages';
}

/**
 * The tunnel plan shared between the UI process and the VPN extension.
 *
 * The extension ability runs in its own sandbox, so it cannot talk to the
 * core directly while the core itself is started by the UI process. The plan
 * is therefore written to the shared preference store and picked up when the
 * tunnel is established.
 */
export interface VpnPlan {
  /** Route mode of the tunnel. */
  routeMode: string;
  /** Whether the DNS traffic is hijacked by the core. */
  dnsHijack: boolean;
  /** Local address of the tunnel interface. */
  address: string;
  /** Prefix length of the tunnel interface. */
  prefixLength: number;
  /** DNS server advertised to the system. */
  dnsAddress: string;
  /** Maximum transmission unit of the tunnel interface. */
  mtu: number;
  /** Applications that are allowed to use the tunnel. */
  trustedApplications: string[];
  /** Applications that are not allowed to use the tunnel. */
  blockedApplications: string[];
  /** Whether the trusted application list is in use. */
  hasTrustedApplications: boolean;
  /** Whether the blocked application list is in use. */
  hasBlockedApplications: boolean;
}

/**
 * Reads and writes the shared tunnel plan.
 */
export class VpnPlanStore {
  private static readonly STORE_NAME: string = 'clash_settings';
  private static readonly PLAN_KEY: string = 'vpn.plan';

  private static store: preferences.Preferences | null = null;

  /** Opens the shared preference store. */
  static async init(context: common.Context): Promise<void> {
    try {
      VpnPlanStore.store = await preferences.getPreferences(context, VpnPlanStore.STORE_NAME);
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Failed to open VPN plan store: ${err.code} ${err.message}`);
      VpnPlanStore.store = null;
    }
  }

  /** Returns the default plan, matching the Android client's defaults. */
  static defaultPlan(): VpnPlan {
    return {
      routeMode: VpnRouteMode.EXCLUDES_PRIVATE,
      dnsHijack: true,
      address: '172.19.0.1',
      prefixLength: 30,
      dnsAddress: '172.19.0.2',
      mtu: 1500,
      trustedApplications: [],
      blockedApplications: [],
      hasTrustedApplications: false,
      hasBlockedApplications: false
    };
  }

  /** Stores the plan for the extension ability. */
  static async save(context: common.Context, plan: VpnPlan): Promise<void> {
    try {
      const store = await VpnPlanStore.open(context);
      if (store === null) {
        return;
      }
      await store.put(VpnPlanStore.PLAN_KEY, JSON.stringify(plan));
      await store.flush();
    } catch (error) {
      console.warn('Failed to save the VPN plan');
    }
  }

  /** Loads the plan written by the UI process. */
  static async load(context: common.Context): Promise<VpnPlan> {
    try {
      const store = await VpnPlanStore.open(context);
      if (store === null) {
        return VpnPlanStore.defaultPlan();
      }
      const raw = await store.get(VpnPlanStore.PLAN_KEY, '');
      if (typeof raw !== 'string' || raw.length === 0) {
        return VpnPlanStore.defaultPlan();
      }
      const plan = JSON.parse(raw) as VpnPlan;
      return plan;
    } catch (error) {
      return VpnPlanStore.defaultPlan();
    }
  }

  private static async open(context: common.Context): Promise<preferences.Preferences | null> {
    if (VpnPlanStore.store !== null) {
      return VpnPlanStore.store;
    }
    await VpnPlanStore.init(context);
    return VpnPlanStore.store;
  }
}
