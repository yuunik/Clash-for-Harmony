import VpnExtensionAbility from '@ohos.app.ability.VpnExtensionAbility';
import { vpnExtension } from '@kit.NetworkKit';
import { Want } from '@kit.AbilityKit';
import { connection } from '@kit.NetworkKit';
import { BusinessError } from '@kit.BasicServicesKit';
import clashNative from 'libclash.so';
import { VpnPlan, VpnPlanStore, VpnRouteMode } from '../service/VpnPlan';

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
 * VPN extension ability owning the tunnel and the core process.
 *
 * The tunnel parameters mirror the reference client: the local address is
 * `172.19.0.1/30`, the DNS server is `172.19.0.2` and the route mode decides
 * whether the default route is inserted, the private networks are excluded or
 * no route is inserted at all.
 */
export default class ClashVpnAbility extends VpnExtensionAbility {
  private vpnConnection: vpnExtension.VpnConnection | null = null;

  onCreate(want: Want): void {
    console.info('ClashVpnAbility onCreate');
    this.vpnConnection = vpnExtension.createVpnConnection(this.context);
  }

  async onConnect(want: Want): Promise<void> {
    console.info('ClashVpnAbility onConnect');

    const plan: VpnPlan = await VpnPlanStore.load(this.context);
    const config = ClashVpnAbility.buildConfig(plan);

    try {
      const fd: number = await this.vpnConnection!.create(config);
      console.info(`VPN create success, fd: ${fd}`);

      // Hand the tunnel file descriptor over to the native core.
      clashNative.startVpn(fd);
    } catch (error) {
      const err = error as BusinessError;
      console.error(`VPN create fail: ${err.code} ${err.message}`);
    }
  }

  /** Builds the tunnel configuration from the published plan. */
  private static buildConfig(plan: VpnPlan): vpnExtension.VpnConfig {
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
    }
    if (plan.hasBlockedApplications) {
      config.blockedApplications = plan.blockedApplications;
    }
    return config;
  }

  /** Builds the IPv4 default route. */
  private static defaultRoute(excluded: boolean): connection.RouteInfo {
    const destination: connection.NetAddress = { address: '0.0.0.0', family: 1 };
    const destinationLink: connection.LinkAddress = { address: destination, prefixLength: 0 };
    const gateway: connection.NetAddress = { address: '0.0.0.0', family: 1 };
    const route: connection.RouteInfo = {
      interface: 'tun0',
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
      interface: 'tun0',
      destination: destination,
      gateway: gateway,
      hasGateway: false,
      isDefaultRoute: false,
      isExcludedRoute: true
    };
  }

  onDisconnect(want: Want): void {
    console.info('ClashVpnAbility onDisconnect');
    clashNative.stopVpn();
    this.vpnConnection?.destroy().then(() => {
      console.info('VPN destroyed');
    }).catch((error: BusinessError) => {
      console.error(`VPN destroy failed: ${error.code} ${error.message}`);
    });
  }

  onDestroy(): void {
    console.info('ClashVpnAbility onDestroy');
  }
}
