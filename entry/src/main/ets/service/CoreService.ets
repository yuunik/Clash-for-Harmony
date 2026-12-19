import { common } from '@kit.AbilityKit';
import { vpnExtension } from '@kit.NetworkKit';
import { BusinessError } from '@kit.BasicServicesKit';
import { Want } from '@kit.AbilityKit';
import { BUNDLE_NAME, VPN_ABILITY_NAME, CORE_HOST, DEFAULT_CORE_PORT } from '../common/Constants';
import { ClashApi } from './ClashApi';
import { LocalCore } from './LocalCore';
import { CoreApi } from './CoreApi';
import { CoreSecret } from './CoreSecret';
import { VpnPlan, VpnPlanStore, VpnRouteMode, VpnAccessControlMode } from './VpnPlan';
import {
  ClashConnectionsCount, ClashExecutorStatus, ClashGeneralConfig, ClashListener,
  ClashListenerConfig, ClashProfile, ClashProxy, ClashProvider, ClashTransmitBytes, ClashMode
} from '../model/ClashModels';

/** Snapshot of everything the Overview page needs to render. */
export interface CoreSnapshot {
  status: ClashExecutorStatus;
  general: ClashGeneralConfig;
  listeners: ClashListener[];
  traffic: ClashTransmitBytes;
  bandwidth: ClashTransmitBytes;
  connections: ClashConnectionsCount;
}

export class CoreService {
  private static instance: CoreService = new CoreService();

  private localCore: LocalCore = new LocalCore();
  private httpApi: ClashApi = new ClashApi();
  private useHttp: boolean = false;

  /**
   * Active control surface. The in-process {@link LocalCore} backs the UI
   * before a real kernel process is attached; once the VPN extension starts
   * the running kernel's REST controller is used instead.
   */
  get api(): CoreApi {
    return this.useHttp ? this.httpApi : this.localCore;
  }

  /** Binds the application context to the sandbox-backed local core. */
  attach(context: common.UIAbilityContext): void {
    this.localCore.attach(context);
  }

  private running: boolean = false;
  private pollTimer: number = -1;
  private listeners: Array<(snapshot: CoreSnapshot) => void> = [];
  private statusListeners: Array<(running: boolean) => void> = [];
  private context: common.UIAbilityContext | null = null;

  snapshot: CoreSnapshot = {
    status: { type: 'Idle' },
    general: { mode: ClashMode.RULE },
    listeners: [],
    traffic: { up: 0, down: 0, directUp: 0, directDown: 0, proxyUp: 0, proxyDown: 0 },
    bandwidth: { up: 0, down: 0, directUp: 0, directDown: 0, proxyUp: 0, proxyDown: 0 },
    connections: { now: 0, history: 0 }
  };

  static get(): CoreService {
    return CoreService.instance;
  }

  get isRunning(): boolean {
    return this.running;
  }

  onSnapshot(callback: (snapshot: CoreSnapshot) => void): void {
    this.listeners.push(callback);
  }

  onRunningChanged(callback: (running: boolean) => void): void {
    this.statusListeners.push(callback);
  }

  private notify(): void {
    for (const listener of this.listeners) {
      listener(this.snapshot);
    }
  }

  private notifyRunning(): void {
    for (const listener of this.statusListeners) {
      listener(this.running);
    }
  }

  /**
   * Starts the VPN extension ability, which owns the TUN device and the core
   * process, then begins polling the core control API.
   */
  async start(context: common.UIAbilityContext): Promise<void> {
    if (this.running) {
      return;
    }
    this.context = context;
    const want: Want = {
      deviceId: '',
      bundleName: BUNDLE_NAME,
      abilityName: VPN_ABILITY_NAME
    };
    try {
      await vpnExtension.startVpnExtensionAbility(want);
      this.running = true;
      this.notifyRunning();
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Failed to start VPN: ${err.code} ${err.message}`);
      throw new Error(err.message);
    }
    // The core protects its control API with a bearer token; the token is
    // generated on the device and shared with the extension ability.
    const secret = await CoreSecret.get();
    this.httpApi.configure(CORE_HOST, DEFAULT_CORE_PORT, secret);
    this.useHttp = true;
    await this.syncVpnPlan();
    this.startPolling();
  }

  async stop(): Promise<void> {
    if (!this.running) {
      return;
    }
    this.stopPolling();
    const want: Want = {
      deviceId: '',
      bundleName: BUNDLE_NAME,
      abilityName: VPN_ABILITY_NAME
    };
    try {
      await vpnExtension.stopVpnExtensionAbility(want);
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Failed to stop VPN: ${err.code} ${err.message}`);
    }
    this.running = false;
    this.useHttp = false;
    this.notifyRunning();
  }

  private startPolling(): void {
    this.stopPolling();
    this.pollTimer = setInterval(() => {
      this.refresh().catch((error: Error) => {
        console.warn(`Core refresh failed: ${error.message}`);
      });
    }, 1000);
    this.refresh().catch((error: Error) => {
      console.warn(`Core refresh failed: ${error.message}`);
    });
  }

  private stopPolling(): void {
    if (this.pollTimer !== -1) {
      clearInterval(this.pollTimer);
      this.pollTimer = -1;
    }
  }

  /** Pulls the full core state in one pass. */
  async refresh(): Promise<void> {
    const core = this.api;
    const status = await core.getStatus();
    const general = await core.getGeneral();
    const listeners = await core.getListeners();
    let traffic = this.snapshot.traffic;
    let bandwidth = this.snapshot.bandwidth;
    let connections = this.snapshot.connections;
    try {
      traffic = await core.pollTraffic();
    } catch (error) {
      // Traffic counters are optional on some cores.
    }
    try {
      bandwidth = await core.pollBandwidth();
    } catch (error) {
      // Bandwidth totals are optional on some cores.
    }
    try {
      connections = await core.pollConnectionsCount();
    } catch (error) {
      // Connection counters are optional on some cores.
    }
    this.snapshot = {
      status: status,
      general: general,
      listeners: listeners,
      traffic: traffic,
      bandwidth: bandwidth,
      connections: connections
    };
    this.notify();
  }

  // ---- Convenience accessors used by the pages -------------------------

  /**
   * Publishes the VPN listener configuration to the extension ability.
   *
   * The extension ability owns the tunnel and runs in its own sandbox, so the
   * effective configuration is handed over through the shared preference
   * store before the tunnel is established.
   */
  async syncVpnPlan(config?: ClashListenerConfig): Promise<void> {
    const context = this.context;
    if (context === null) {
      return;
    }
    const plan = VpnPlanStore.defaultPlan();
    let effective = config;
    if (effective === undefined) {
      try {
        effective = await this.api.getListenerConfig('VPN');
      } catch (error) {
        // The default plan is used when the core does not expose the listener.
        effective = undefined;
      }
    }
    if (effective !== undefined) {
      if (effective.routeMode !== undefined && effective.routeMode.length > 0) {
        plan.routeMode = effective.routeMode;
      }
      plan.dnsHijack = effective.dnsHijack ?? plan.dnsHijack;
      const accessControl = effective.accessControl;
      if (accessControl !== undefined && accessControl !== null) {
        const packages = accessControl.packages ?? [];
        if (accessControl.mode === VpnAccessControlMode.ALLOW_PACKAGES) {
          plan.hasTrustedApplications = true;
          plan.trustedApplications = packages;
        } else if (accessControl.mode === VpnAccessControlMode.DISALLOW_PACKAGES) {
          plan.hasBlockedApplications = true;
          plan.blockedApplications = packages;
        }
      }
    }
    await VpnPlanStore.save(context, plan);
  }

  async getProfiles(): Promise<ClashProfile[]> {
    return this.api.getProfiles();
  }

  async getProxies(): Promise<ClashProxy[]> {
    const roots = await this.api.getProxy('GLOBAL');
    return roots.proxies ?? [];
  }

  async getProviders(): Promise<ClashProvider[]> {
    const proxyProviders = await this.api.getProxyProviders();
    let ruleProviders: ClashProvider[] = [];
    try {
      ruleProviders = await this.api.getRuleProviders();
    } catch (error) {
      ruleProviders = [];
    }
    return proxyProviders.concat(ruleProviders);
  }

  async setMode(mode: string): Promise<void> {
    await this.api.patchGeneral(mode);
    this.snapshot.general = { mode: mode };
    this.notify();
  }
}
