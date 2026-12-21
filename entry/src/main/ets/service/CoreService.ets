import { common } from '@kit.AbilityKit';
import { vpnExtension } from '@kit.NetworkKit';
import { BusinessError } from '@kit.BasicServicesKit';
import { Want } from '@kit.AbilityKit';
import { BUNDLE_NAME, VPN_ABILITY_NAME, CORE_HOST, DEFAULT_CORE_PORT } from '../common/Constants';
import { I18n } from '../common/I18n';
import { Preferences, PreferenceKeys } from '../common/Preferences';
import { ClashApi } from './ClashApi';
import { LocalCore } from './LocalCore';
import { CoreApi } from './CoreApi';
import { CoreErrors, ListenerUnsupportedError } from './CoreErrors';
import { CoreSecret } from './CoreSecret';
import { ProfileStorage } from './ProfileStorage';
import { NotificationPermission } from './NotificationPermission';
import { VpnPlan, VpnPlanStore, VpnRouteMode, VpnAccessControlMode } from './VpnPlan';
import {
  ClashConnectionsCount, ClashExecutorStatus, ClashExecutorStatusType, ClashGeneralConfig,
  ClashListener, ClashListenerConfig, ClashListenerType, ClashProfile, ClashProxy, ClashProxyType,
  ClashProvider, ClashTransmitBytes, ClashMode, ClashResolver, ClashFakeIP, ClashHosts,
  ClashNetworkInterface, ClashNetworkOutbound, idleListeners
} from '../model/ClashModels';

/** One frame of the core's `/events` stream. */
interface EventFrame {
  type: string;
  error?: string;
  profileId?: string | null;
  hasChanges?: boolean;
  mode?: string;
}

/** Delay before the event stream is re-subscribed after it ends. */
const EVENT_REOPEN_DELAY_MS: number = 3000;

/** How long the control API may take to answer after the tunnel is created. */const CORE_READY_TIMEOUT_MS: number = 15000;
/** Delay between two readiness probes. */
const CORE_READY_INTERVAL_MS: number = 300;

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

  /**
   * Sandbox-backed control surface.
   *
   * Profiles, sessions and the client-only configuration categories live in
   * the application sandbox, so they stay on {@link LocalCore} even while the
   * kernel answers on {@link api}. Only runtime state (status, proxies,
   * providers, traffic) belongs to the kernel.
   */
  get store(): CoreApi {
    return this.localCore;
  }

  /** Binds the application context to the sandbox-backed local core. */
  attach(context: common.UIAbilityContext): void {
    this.context = context;
    this.localCore.attach(context);
  }

  private running: boolean = false;
  private paused: boolean = false;
  private pollTimer: number = -1;
  /** Millisecond stamp of the last event frame, or 0 when no stream is open. */
  private lastEvent: number = 0;
  private eventsStopped: boolean = true;
  /** Whether the verbose diagnostics setting was on when the tunnel started. */
  private diagnostics: boolean = false;
  private listeners: Array<(snapshot: CoreSnapshot) => void> = [];
  private statusListeners: Array<(running: boolean) => void> = [];
  private context: common.UIAbilityContext | null = null;

  snapshot: CoreSnapshot = {
    status: { type: 'Idle' },
    general: { mode: ClashMode.RULE },
    listeners: idleListeners(),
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
    CoreErrors.setKernelRunning(this.running);
    for (const listener of this.statusListeners) {
      listener(this.running);
    }
  }

  /**
   * Starts the VPN extension ability, which owns the TUN device and starts the
   * kernel, then waits until the kernel's control API really answers.
   *
   * Nothing is reported as running before that: a tunnel that exists without a
   * kernel would silently black-hole every packet.
   */
  async start(): Promise<void> {
    if (this.running) {
      return;
    }
    const context = this.context;
    if (context === null) {
      throw new Error(I18n.text($r('app.string.i18n_core_not_running')));
    }
    const profileId = await Preferences.get().getString(PreferenceKeys.ACTIVE_PROFILE, '');
    if (profileId.length === 0) {
      throw new Error(I18n.text($r('app.string.i18n_core_no_profile')));
    }

    // The plan carries the profile and the route mode the extension hands to
    // the kernel, so it has to be published before the tunnel is created.
    await this.syncVpnPlan();
    await VpnPlanStore.saveStartError(context, '');
    // Cached for the event stream: the flag decides whether every frame is
    // echoed to the console, which is far too noisy for normal use.
    this.diagnostics = await Preferences.get().getBoolean(PreferenceKeys.DIAGNOSTICS, false);

    const secret = await CoreSecret.get();
    this.httpApi.configure(CORE_HOST, DEFAULT_CORE_PORT, secret);
    // The tunnel notification is how a connected proxy stays visible outside
    // the app, so the permission is requested before the tunnel needs it.
    await NotificationPermission.ensure(context);
    const want: Want = {
      deviceId: '',
      bundleName: BUNDLE_NAME,
      abilityName: VPN_ABILITY_NAME
    };
    try {
      await vpnExtension.startVpnExtensionAbility(want);
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Failed to start VPN: ${err.code} ${err.message}`);
      throw new Error(I18n.format($r('app.string.i18n_core_start_failed'), [err.message]));
    }

    this.running = true;
    this.useHttp = true;
    this.notifyRunning();

    const failure = await this.waitForCore(context);
    if (failure.length > 0) {
      await this.shutdown();
      if (failure === VpnPlanStore.KERNEL_UNAVAILABLE) {
        throw new Error(I18n.text($r('app.string.i18n_core_kernel_unavailable')));
      }
      throw new Error(I18n.format($r('app.string.i18n_core_start_failed'), [failure]));
    }
    await this.applySavedMode();
    this.startPolling();
  }

  /**
   * Replays the mode the user last picked. The profile carries its own mode and
   * the core always starts from it, so without this the choice would be lost on
   * every reconnect.
   */
  private async applySavedMode(): Promise<void> {
    const mode = await Preferences.get().getString(PreferenceKeys.GENERAL_MODE, '');
    if (mode.length === 0) {
      return;
    }
    try {
      await this.httpApi.patchGeneral(mode);
    } catch (error) {
      // A core that rejects the mode keeps the profile's own value.
      console.warn(`Failed to restore the mode: ${(error as Error).message}`);
    }
  }

  /**
   * Applies a profile that changed on disk by rebuilding the tunnel.
   *
   * The kernel cannot swap its configuration in place: the TUN descriptor
   * belongs to the VPN service and is closed when the kernel's link shuts down,
   * so the only safe reload is a fresh tunnel.
   */
  async restart(): Promise<void> {
    if (!this.running) {
      await this.start();
      return;
    }
    await this.shutdown();
    await CoreService.sleep(400);
    await this.start();
  }

  /**
   * Waits for the control API to answer, returning the reason it never did.
   *
   * The extension ability reports its own failures through the shared
   * preference store, so a recorded reason is preferred over the generic
   * timeout message.
   */
  private async waitForCore(context: common.UIAbilityContext): Promise<string> {
    const deadline = Date.now() + CORE_READY_TIMEOUT_MS;
    while (Date.now() < deadline) {
      const reported = await VpnPlanStore.takeStartError(context);
      if (reported.length > 0) {
        return reported;
      }
      try {
        const status = await this.httpApi.getStatus();
        if (status.type === ClashExecutorStatusType.ERROR) {
          const reason = status.error ?? '';
          return reason.length > 0 ? reason : I18n.text($r('app.string.i18n_core_not_running'));
        }
        // The adapter answers before mihomo's own controller finishes binding,
        // so a general read is what proves the kernel is really serving.
        await this.httpApi.getGeneral();
        return '';
      } catch (error) {
        // The control API is not listening yet; keep probing.
      }
      await CoreService.sleep(CORE_READY_INTERVAL_MS);
    }
    const lateReason = await VpnPlanStore.takeStartError(context);
    return lateReason.length > 0 ? lateReason : I18n.text($r('app.string.i18n_core_start_timeout'));
  }

  private static sleep(ms: number): Promise<void> {
    return new Promise<void>((resolve: () => void) => {
      setTimeout(resolve, ms);
    });
  }

  async stop(): Promise<void> {
    if (!this.running) {
      return;
    }
    await this.shutdown();
  }

  /**
   * Tears down whatever tunnel is up, including one this process did not start.
   *
   * The notification's disconnect action can cold-start the UI, and in that
   * process `running` is still false while the extension keeps the tunnel. The
   * extension is therefore asked to stop directly instead of trusting the flag.
   */
  async stopAnyTunnel(): Promise<void> {
    if (this.running) {
      await this.stop();
      return;
    }
    const want: Want = {
      deviceId: '',
      bundleName: BUNDLE_NAME,
      abilityName: VPN_ABILITY_NAME
    };
    try {
      await vpnExtension.stopVpnExtensionAbility(want);
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Failed to stop the tunnel: ${err.code} ${err.message}`);
    }
  }

  /**
   * Tears the tunnel down and switches back to the read-only local surface.
   *
   * The extension ability stops the kernel in `onDisconnect`, which runs before
   * the interface disappears, so the kernel never reads a closed descriptor.
   */
  /**
   * The listener rows of a stopped core: the same list, none of it live.
   *
   * Nothing is bound while the core is down, so every switch reports off and the
   * per-listener detail rows go away with the kernel that produced them.
   */
  private offlineListeners(): ClashListener[] {
    const rows: ClashListener[] = [];
    for (const listener of this.snapshot.listeners) {
      rows.push({ type: listener.type, enabled: false, status: null });
    }
    return rows.length > 0 ? rows : idleListeners();
  }

  private async shutdown(): Promise<void> {
    this.stopPolling();
    this.stopEvents();
    this.running = false;
    this.useHttp = false;
    this.snapshot = {
      status: { type: ClashExecutorStatusType.IDLE, profileId: this.snapshot.status.profileId ?? null },
      // A stopped core has no script in hand, so the Script chip goes back to
      // explaining itself instead of offering a mode that cannot be applied.
      general: { mode: this.snapshot.general.mode, script: false },
      // The rows describe the listeners the app can offer, not the live kernel,
      // so they survive a disconnect. Clearing the list is what used to make the
      // whole overview section vanish until the next connect.
      listeners: this.offlineListeners(),
      traffic: { up: 0, down: 0, directUp: 0, directDown: 0, proxyUp: 0, proxyDown: 0 },
      bandwidth: { up: 0, down: 0, directUp: 0, directDown: 0, proxyUp: 0, proxyDown: 0 },
      connections: { now: 0, history: 0 }
    };
    this.notifyRunning();
    this.notify();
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
  }

  private startPolling(): void {
    this.stopPolling();
    this.paused = false;
    this.schedulePolling();
    this.startEvents();
    this.refresh().catch((error: Error) => {
      console.warn(`Core refresh failed: ${error.message}`);
    });
  }

  /**
   * Subscribes to the core's event stream. While it is healthy the status comes
   * from the stream and polling only carries the traffic counters.
   */
  private startEvents(): void {
    this.lastEvent = 0;
    this.eventsStopped = false;
    this.httpApi.openEvents((frame: string) => {
      this.applyEventFrame(frame);
    }, () => {
      this.onEventsClosed();
    });
  }

  private stopEvents(): void {
    this.eventsStopped = true;
    this.lastEvent = 0;
    this.httpApi.closeEvents();
  }

  /**
   * The HTTP client ends a streaming response on its own read timeout, so the
   * subscription is re-opened a few seconds later instead of degrading to
   * polling for the rest of the session.
   */
  private onEventsClosed(): void {
    this.lastEvent = 0;
    if (this.eventsStopped) {
      return;
    }
    setTimeout(() => {
      if (!this.eventsStopped && this.running && this.useHttp) {
        this.startEvents();
      }
    }, EVENT_REOPEN_DELAY_MS);
  }

  /** True while frames keep arriving, so status polling can be skipped. */
  private eventsAlive(): boolean {
    return this.lastEvent > 0 && Date.now() - this.lastEvent < 20000;
  }

  private applyEventFrame(frame: string): void {
    this.lastEvent = Date.now();
    if (this.diagnostics) {
      console.info(`[events] frame ${frame}`);
    }
    let parsed: EventFrame;
    try {
      parsed = JSON.parse(frame) as EventFrame;
    } catch (error) {
      return;
    }
    if (parsed.type === undefined) {
      return;
    }
    const hasChanges: boolean | undefined = parsed.hasChanges === true ? true : undefined;
    const status: ClashExecutorStatus = {
      type: parsed.type === ClashExecutorStatusType.ERROR
        ? ClashExecutorStatusType.ERROR
        : ClashExecutorStatusType.LOADED,
      profileId: parsed.profileId ?? null,
      error: parsed.error,
      hasChanges: hasChanges
    };
    let general = this.snapshot.general;
    if (parsed.mode !== undefined && parsed.mode.length > 0 && parsed.mode !== general.mode) {
      general = { mode: parsed.mode };
    }
    this.snapshot = {
      status: status,
      general: general,
      listeners: this.snapshot.listeners,
      traffic: this.snapshot.traffic,
      bandwidth: this.snapshot.bandwidth,
      connections: this.snapshot.connections
    };
    this.notify();
  }

  private schedulePolling(): void {
    this.stopPolling();
    this.pollTimer = setInterval(() => {
      this.refresh().catch((error: Error) => {
        console.warn(`Core refresh failed: ${error.message}`);
      });
    }, 1000);
  }

  private stopPolling(): void {
    if (this.pollTimer !== -1) {
      clearInterval(this.pollTimer);
      this.pollTimer = -1;
    }
  }

  /**
   * Stops reading the control API while the app is not on screen. The kernel
   * keeps relaying on its own; only the UI-side polling costs anything.
   */
  pause(): void {
    if (!this.running || this.context === null) {
      return;
    }
    this.paused = true;
    this.stopPolling();
    this.stopEvents();
  }

  /** Resumes polling after the app comes back, refreshing once right away. */
  resume(): void {
    if (this.context === null) {
      return;
    }
    if (!this.running || !this.paused) {
      this.refresh().catch((error: Error) => {
        console.warn(`Refresh on resume failed: ${error.message}`);
      });
      return;
    }
    this.paused = false;
    this.schedulePolling();
    this.startEvents();
    this.refresh().catch((error: Error) => {
      console.warn(`Refresh on resume failed: ${error.message}`);
    });
  }

  /** Pulls the full core state in one pass. */
  async refresh(): Promise<void> {
    const core = this.api;
    let status: ClashExecutorStatus = this.snapshot.status;
    // While the event stream is healthy it already pushed the status, so the
    // poll only needs the counters it cannot carry.
    const fromEvents = this.eventsAlive();
    if (!fromEvents) {
      try {
        status = await core.getStatus();
      } catch (error) {
        // A running tunnel whose control API stopped answering means the kernel
        // died; turning that into an error state is what keeps the UI honest.
        if (this.useHttp && this.running) {
          const err = error as Error;
          this.snapshot = {
            status: {
              type: ClashExecutorStatusType.ERROR,
              profileId: this.snapshot.status.profileId ?? null,
              error: err.message
            },
            general: this.snapshot.general,
            listeners: this.offlineListeners(),
            traffic: this.snapshot.traffic,
            bandwidth: this.snapshot.bandwidth,
            connections: this.snapshot.connections
          };
          this.notify();
        }
        throw error as Error;
      }
    }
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
    // The extension needs both the profile to load and the sandbox directory
    // that holds it: it runs in its own ability and cannot ask the UI process.
    plan.profileId = await Preferences.get().getString(PreferenceKeys.ACTIVE_PROFILE, '');
    plan.profilesDirectory = ProfileStorage.directory(context);
    plan.diagnostics = await Preferences.get().getBoolean(PreferenceKeys.DIAGNOSTICS, false);
    let effective = config;
    if (effective === undefined) {
      try {
        // The stored plan is the source of truth: the kernel does not serve the
        // VPN listener, and the extension reads the same preferences.
        effective = await this.localCore.getListenerConfig(ClashListenerType.VPN);
      } catch (error) {
        // The default plan is used when nothing has been stored yet.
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

  // ---- Listeners --------------------------------------------------------

  /**
   * Whether the settings page may offer this listener as editable.
   *
   * HarmonyOS gives an app no system proxy and no transparent redirect, so those
   * two (and TUN, which the VPN extension replaces) are reported as
   * unsupported instead of accepting an edit nothing would apply. The controller
   * address belongs to the app's own control channel and is read-only too.
   */
  private static readonly CONFIGURABLE_LISTENERS: string[] = [
    ClashListenerType.VPN, ClashListenerType.DNS, ClashListenerType.HTTP_SOCKS5
  ];

  static isListenerConfigurable(type: string): boolean {
    return CoreService.CONFIGURABLE_LISTENERS.includes(type);
  }

  /**
   * Reads one listener. The VPN plan lives on the device because the extension
   * ability owns the tunnel; the rest are kernel state and need a running core.
   */
  async getListenerConfig(type: string): Promise<ClashListenerConfig> {
    if (type === ClashListenerType.VPN) {
      return this.localCore.getListenerConfig(type);
    }
    if (!CoreService.isListenerConfigurable(type)) {
      throw new ListenerUnsupportedError(type);
    }
    return this.api.getListenerConfig(type);
  }

  async patchListenerConfig(type: string, config: ClashListenerConfig): Promise<void> {
    if (type === ClashListenerType.VPN) {
      await this.localCore.patchListenerConfig(type, config);
      // The extension ability owns the tunnel, so the effective configuration
      // has to be published to it as well.
      await this.syncVpnPlan(config);
      return;
    }
    if (!CoreService.isListenerConfigurable(type)) {
      throw new ListenerUnsupportedError(type);
    }
    await this.api.patchListenerConfig(type, config);
  }

  // ---- Network settings -------------------------------------------------

  /**
   * Network settings are kernel state: they change how the running tunnel
   * resolves names and reaches the network. Without a kernel the sandbox core
   * raises CoreNotRunningError rather than storing a value nothing would read.
   */
  async getResolver(): Promise<ClashResolver> {
    return this.api.getResolver();
  }

  async patchResolver(value: ClashResolver): Promise<void> {
    await this.api.patchResolver(value);
  }

  async getFakeIP(): Promise<ClashFakeIP> {
    return this.api.getFakeIP();
  }

  async patchFakeIP(value: ClashFakeIP): Promise<void> {
    await this.api.patchFakeIP(value);
  }

  async getOutbound(): Promise<ClashNetworkOutbound> {
    return this.api.getOutbound();
  }

  async patchOutbound(value: ClashNetworkOutbound): Promise<void> {
    await this.api.patchOutbound(value);
  }

  async getInterface(): Promise<ClashNetworkInterface> {
    return this.api.getInterface();
  }

  async patchInterface(value: ClashNetworkInterface): Promise<void> {
    await this.api.patchInterface(value);
  }

  async getHosts(): Promise<ClashHosts> {
    return this.api.getHosts();
  }

  async patchHosts(value: ClashHosts): Promise<void> {
    await this.api.patchHosts(value);
  }

  async getProfiles(): Promise<ClashProfile[]> {
    // The kernel has no profile store: profiles are files owned by the app.
    return this.localCore.getProfiles();
  }

  /**
   * Every policy group with its members resolved.
   *
   * The kernel reports a group as a list of member names plus one entry per
   * proxy in the same document, so a page that wants all groups reads the map
   * once and joins it here. GLOBAL is skipped: the kernel marks it hidden, and it
   * is the root the other groups hang from rather than a group of its own.
   */
  async getProxies(): Promise<ClashProxy[]> {
    const all = await this.api.getAllProxies();
    const byName: Map<string, ClashProxy> = new Map<string, ClashProxy>();
    for (const proxy of all) {
      byName.set(proxy.name, proxy);
    }
    const groups: ClashProxy[] = [];
    for (const proxy of all) {
      // GLOBAL is the root every rule falls back to, not a group of its own; the
      // reference client does not list it either.
      if (proxy.name === 'GLOBAL' || !ClashProxyType.isGroup(proxy.type) || proxy.hidden === true) {
        continue;
      }
      const members: ClashProxy[] = [];
      for (const memberName of proxy.all ?? []) {
        const member = byName.get(memberName);
        if (member !== undefined) {
          members.push(member);
        }
      }
      groups.push({
        name: proxy.name,
        type: proxy.type,
        udp: proxy.udp,
        history: proxy.history ?? [],
        proxies: members,
        providers: proxy.providers ?? null,
        now: proxy.now ?? null,
        testUrl: proxy.testUrl ?? ''
      });
    }
    return groups;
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
    await Preferences.get().putString(PreferenceKeys.GENERAL_MODE, mode);
    this.snapshot.general = { mode: mode };
    this.notify();
  }
}
