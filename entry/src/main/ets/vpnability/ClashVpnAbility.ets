import { VpnExtensionAbility, vpnExtension, connection } from '@kit.NetworkKit';
import { Want } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';
import clashNative from 'libclash.so';
import { VpnPlan, VpnPlanStore, VpnRouteMode } from '../service/VpnPlan';
import { CoreSecret } from '../service/CoreSecret';
import { TunnelNotification } from '../service/TunnelNotification';
import { DEFAULT_CORE_PORT } from '../common/Constants';
import { I18n } from '../common/I18n';

/**
 * Private IPv4 ranges that stay outside the tunnel when the route mode is
 * `ExcludesPrivate`, matching the reference client's bypass list.
 */
const PRIVATE_ROUTES: string[] = [
  '0.0.0.0/8',
  '10.0.0.0/8',
  '127.0.0.0/8',
  '169.254.0.0/16',
  '172.16.0.0/12',
  '192.168.0.0/16',
  '224.0.0.0/4'
];

/**
 * Name the system gives the tunnel interface. Route entries are matched against
 * it, so anything else is silently dropped and no traffic reaches the core.
 */
const TUN_INTERFACE: string = 'vpn-tun';

/**
 * VPN extension ability owning the tunnel and the core process.
 *
 * The system calls `onCreate` only after the user accepted the VPN authorization
 * dialog, and that is the one lifecycle callback the ability declares: the
 * tunnel has to be created from there. Everything the tunnel needs is therefore
 * kicked off by `onCreate`, and `onDestroy` is what tears it down again.
 *
 * The tunnel parameters mirror the reference client: the local address is
 * `172.19.0.1/30`, the DNS server is `172.19.0.2` and the route mode decides
 * whether the default route is inserted, the private networks are excluded or
 * no route is inserted at all.
 */
export default class ClashVpnAbility extends VpnExtensionAbility {
  private vpnConnection: vpnExtension.VpnConnection | null = null;
  private establishing: boolean = false;

  onCreate(want: Want): void {
    console.info('ClashVpnAbility onCreate');
    // The strings the notification needs are resolved through the resource
    // manager, which only exists once this ability's context is available.
    I18n.init(this.context);
    try {
      this.vpnConnection = vpnExtension.createVpnConnection(this.context);
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Failed to create the VPN connection object: ${err.code} ${err.message}`);
      return;
    }
    this.establish().catch((error: Error) => {
      console.error(`ClashVpnAbility establish crashed: ${error.message}`);
    });
  }

  /**
   * Creates the tunnel interface and hands its descriptor to the kernel.
   *
   * The kernel is started before the request returns so the control API is up
   * while the UI process is still waiting for it; any failure is published
   * through the shared preference store instead of being swallowed here.
   */
  private async establish(): Promise<void> {
    if (this.establishing) {
      return;
    }
    this.establishing = true;
    const vpnConnection = this.vpnConnection;
    if (vpnConnection === null) {
      await this.failStart('the VPN connection object is missing');
      return;
    }

    const plan: VpnPlan = await VpnPlanStore.load(this.context);
    console.info(`ClashVpnAbility plan loaded, profile: ${plan.profileId}`);
    if (plan.profileId.length === 0) {
      await this.failStart('no active profile was published with the plan');
      return;
    }
    if (plan.profilesDirectory.length === 0) {
      await this.failStart('the plan carries no profile directory');
      return;
    }

    const config = ClashVpnAbility.buildConfig(plan, this.context.applicationInfo.name);
    // The kernel ships as a native module next to this ability; when the loader
    // rejects it every later call would fail with an opaque "undefined", so the
    // module is probed before a tunnel interface is created for it.
    try {
      clashNative.isCoreRunning();
    } catch (error) {
      const err = error as BusinessError;
      console.error(`ClashVpnAbility kernel module unavailable: ${err.message}`);
      await this.failStart(VpnPlanStore.KERNEL_UNAVAILABLE);
      return;
    }

    try {
      console.info('ClashVpnAbility creating the tunnel');
      const fd: number = await vpnConnection.create(config);
      console.info(`VPN created, tun fd: ${fd}`);

      // The kernel consumes the tunnel descriptor directly: mihomo's gvisor
      // stack reads IPv4/IPv6 packets from it, so no tun2socks shim is needed.
      const configPath = `${plan.profilesDirectory}/${plan.profileId}.yaml`;
      const secret = await CoreSecret.get();
      console.info('ClashVpnAbility starting the kernel');
      const code: number = clashNative.startCore(configPath, plan.profileId,
        DEFAULT_CORE_PORT, secret, fd, plan.diagnostics ? 1 : 0);
      if (code !== 0) {
        const reason: string = clashNative.lastError();
        await this.failStart(reason.length > 0 ? reason : `kernel exited with code ${code}`);
        return;
      }
      console.info('ClashVpnAbility core started');
      // The tunnel is only worth a notification once there is a kernel behind
      // it; the notification is also what keeps the rate visible off screen.
      await TunnelNotification.start(this.context);
    } catch (error) {
      const err = error as BusinessError;
      await this.failStart(`VPN create failed: ${err.code} ${err.message}`);
    }
  }

  /**
   * Records the reason the tunnel could not be established and tears it down.
   *
   * The UI process owns the "connect" button and cannot observe this ability,
   * so the reason is published through the shared preference store; the tunnel
   * is destroyed so the system does not keep a half-open interface.
   */
  private async failStart(reason: string): Promise<void> {
    console.error(`ClashVpnAbility start failed: ${reason}`);
    await VpnPlanStore.saveStartError(this.context, reason);
    try {
      await this.vpnConnection?.destroy();
    } catch (error) {
      const err = error as BusinessError;
      console.error(`VPN destroy failed: ${err.code} ${err.message}`);
    }
  }

  /** Builds the tunnel configuration from the published plan. */
  private static buildConfig(plan: VpnPlan, ownBundle: string): vpnExtension.VpnConfig {
    const address: connection.NetAddress = { address: plan.address, family: 1 };
    const link: connection.LinkAddress = { address: address, prefixLength: plan.prefixLength };

    const routes: connection.RouteInfo[] = [];
    if (plan.routeMode === VpnRouteMode.AS_DEFAULT) {
      routes.push(ClashVpnAbility.defaultRoute(false));
    } else if (plan.routeMode === VpnRouteMode.EXCLUDES_PRIVATE) {
      // The system routes the excluded private networks around the tunnel.
      routes.push(ClashVpnAbility.defaultRoute(false));
      for (const cidr of PRIVATE_ROUTES) {
        routes.push(ClashVpnAbility.excludedRoute(cidr));
      }
    }

    const config: vpnExtension.VpnConfig = {
      addresses: [link],
      routes: routes,
      mtu: plan.mtu,
      isBlocking: false,
      dnsAddresses: [plan.dnsAddress]
    };

    if (plan.hasTrustedApplications) {
      config.trustedApplications = plan.trustedApplications;
    } else {
      // The core's own sockets live in this process. Without keeping them out
      // of the tunnel every dial the core makes would be captured by its own
      // interface and loop forever, so this bundle is always blocked - which is
      // what the reference client does by protecting each socket instead.
      const blocked: string[] = [ownBundle];
      if (plan.hasBlockedApplications) {
        for (const bundle of plan.blockedApplications) {
          if (bundle !== ownBundle) {
            blocked.push(bundle);
          }
        }
      }
      config.blockedApplications = blocked;
    }
    return config;
  }

  /** Builds the IPv4 default route. */
  private static defaultRoute(excluded: boolean): connection.RouteInfo {
    const destination: connection.NetAddress = { address: '0.0.0.0', family: 1 };
    const destinationLink: connection.LinkAddress = { address: destination, prefixLength: 0 };
    const gateway: connection.NetAddress = { address: '0.0.0.0', family: 1 };
    const route: connection.RouteInfo = {
      interface: TUN_INTERFACE,
      destination: destinationLink,
      gateway: gateway,
      hasGateway: false,
      isDefaultRoute: true
    };
    if (excluded) {
      route.isExcludedRoute = true;
    }
    return route;
  }

  /** Builds an excluded route for the given CIDR. */
  private static excludedRoute(cidr: string): connection.RouteInfo {
    const parts = cidr.split('/');
    const address: connection.NetAddress = { address: parts[0], family: 1 };
    const destination: connection.LinkAddress = {
      address: address,
      prefixLength: parseInt(parts[1])
    };
    const gateway: connection.NetAddress = { address: '0.0.0.0', family: 1 };
    return {
      interface: TUN_INTERFACE,
      destination: destination,
      gateway: gateway,
      hasGateway: false,
      isDefaultRoute: false,
      isExcludedRoute: true
    };
  }

  /**
   * Tears the kernel down before the interface disappears, so mihomo never
   * reads a descriptor the system is about to close.
   */
  onDestroy(): void {
    console.info('ClashVpnAbility onDestroy');
    TunnelNotification.stop().catch((error: Error) => {
      console.warn(`Tunnel notification cleanup failed: ${error.message}`);
    });
    try {
      clashNative.stopCore();
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Kernel stop failed: ${err.message}`);
    }
    this.vpnConnection?.destroy().then(() => {
      console.info('VPN destroyed');
    }).catch((error: BusinessError) => {
      console.error(`VPN destroy failed: ${error.code} ${error.message}`);
    });
  }
}
