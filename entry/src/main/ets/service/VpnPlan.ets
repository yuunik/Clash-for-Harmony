import { preferences } from '@kit.ArkData';
import { common } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';
import { fileIo as fs } from '@kit.CoreFileKit';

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
  /** Identifier of the profile the kernel loads when the tunnel comes up. */
  profileId: string;
  /** Absolute sandbox directory that holds the imported profile files. */
  profilesDirectory: string;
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
  /**
   * Whether the kernel keeps a verbose log.
   *
   * Diagnostics writes DEBUG records and probes the tunnel descriptor (a DNS
   * lookup plus a direct TCP dial) on every start, which is only worth paying
   * for while a tunnel is being debugged.
   */
  diagnostics: boolean;
}

/**
 * On-disk shape of the plan. Every field is optional because older builds
 * persisted fewer of them.
 */
interface StoredVpnPlan {
  profileId?: string;
  profilesDirectory?: string;
  routeMode?: string;
  dnsHijack?: boolean;
  address?: string;
  prefixLength?: number;
  dnsAddress?: string;
  mtu?: number;
  trustedApplications?: string[];
  blockedApplications?: string[];
  hasTrustedApplications?: boolean;
  hasBlockedApplications?: boolean;
  diagnostics?: boolean;
}

/**
 * Reads and writes the shared tunnel plan.
 */
export class VpnPlanStore {
  private static readonly STORE_NAME: string = 'clash_settings';
  private static readonly PLAN_KEY: string = 'vpn.plan';
  /**
   * Marker the extension writes when the native kernel module cannot be loaded
   * at all, which is a property of the platform rather than of this attempt.
   */
  static readonly KERNEL_UNAVAILABLE: string = 'kernel-unavailable';
  /**
   * Resolver the system hands to every tunnelled application.
   *
   * The core answers whatever arrives on the tunnel's port 53, so the address
   * only has to be reachable *through* the tunnel. It must therefore sit
   * outside the private ranges the exclusion mode routes around it: the old
   * `172.19.0.2` was inside `172.16.0.0/12`, so queries left the tunnel and the
   * applications kept whatever answers the carrier resolver supplied.
   */
  static readonly DEFAULT_DNS_ADDRESS: string = '198.18.0.2';
  /** The address used before the tunnel owned the resolver; migrated on load. */
  private static readonly LEGACY_DNS_ADDRESS: string = '172.19.0.2';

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
      profileId: '',
      profilesDirectory: '',
      routeMode: VpnRouteMode.EXCLUDES_PRIVATE,
      dnsHijack: true,
      address: '172.19.0.1',
      prefixLength: 30,
      dnsAddress: VpnPlanStore.DEFAULT_DNS_ADDRESS,
      mtu: 1500,
      trustedApplications: [],
      blockedApplications: [],
      hasTrustedApplications: false,
      hasBlockedApplications: false,
      diagnostics: false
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
      // A plan written by an older build may miss the fields added together
      // with the kernel, so every missing value falls back to its default.
      const stored = JSON.parse(raw) as StoredVpnPlan;
      const plan = VpnPlanStore.defaultPlan();
      plan.profileId = stored.profileId ?? plan.profileId;
      plan.profilesDirectory = stored.profilesDirectory ?? plan.profilesDirectory;
      plan.routeMode = stored.routeMode ?? plan.routeMode;
      plan.dnsHijack = stored.dnsHijack ?? plan.dnsHijack;
      plan.address = stored.address ?? plan.address;
      plan.prefixLength = stored.prefixLength ?? plan.prefixLength;
      plan.dnsAddress = stored.dnsAddress ?? plan.dnsAddress;
      if (plan.dnsAddress === VpnPlanStore.LEGACY_DNS_ADDRESS) {
        // Stored by a build whose resolver sat inside the excluded range, so it
        // never reached the core; the address is rewritten instead of kept.
        plan.dnsAddress = VpnPlanStore.DEFAULT_DNS_ADDRESS;
      }
      plan.mtu = stored.mtu ?? plan.mtu;
      plan.trustedApplications = stored.trustedApplications ?? plan.trustedApplications;
      plan.blockedApplications = stored.blockedApplications ?? plan.blockedApplications;
      plan.hasTrustedApplications = stored.hasTrustedApplications ?? plan.hasTrustedApplications;
      plan.hasBlockedApplications = stored.hasBlockedApplications ?? plan.hasBlockedApplications;
      plan.diagnostics = stored.diagnostics ?? plan.diagnostics;
      return plan;
    } catch (error) {
      return VpnPlanStore.defaultPlan();
    }
  }

  /**
   * Publishes why the extension could not start the kernel.
   *
   * The extension runs in its own process, so a failure is recorded in a file
   * inside the shared sandbox and read by {@link CoreService} while it waits
   * for the control API to come up. A file is used rather than the preference
   * store because each process keeps its own cached preference instance and
   * would not observe the other side's write.
   */
  static async saveStartError(context: common.Context, message: string): Promise<void> {
    try {
      const file = fs.openSync(VpnPlanStore.errorPath(context),
        fs.OpenMode.CREATE | fs.OpenMode.READ_WRITE | fs.OpenMode.TRUNC);
      fs.writeSync(file.fd, message);
      fs.closeSync(file);
    } catch (error) {
      console.warn('Failed to save the kernel start error');
    }
  }

  /** Reads and clears the start error written by the extension ability. */
  static async takeStartError(context: common.Context): Promise<string> {
    const path = VpnPlanStore.errorPath(context);
    try {
      if (!fs.accessSync(path)) {
        return '';
      }
      const message = fs.readTextSync(path);
      fs.unlinkSync(path);
      return message;
    } catch (error) {
      return '';
    }
  }

  private static errorPath(context: common.Context): string {
    return `${context.filesDir}/vpn-start-error.txt`;
  }

  private static async open(context: common.Context): Promise<preferences.Preferences | null> {
    if (VpnPlanStore.store !== null) {
      return VpnPlanStore.store;
    }
    await VpnPlanStore.init(context);
    return VpnPlanStore.store;
  }
}
