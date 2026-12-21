import { common } from '@kit.AbilityKit';
import {
  ClashProxy, ClashProvider, ClashProfile, ClashProfilesConfig, ClashExecutorStatus,
  ClashGeneralConfig, ClashListener, ClashListenerConfig, ClashConnectionsCount,
  ClashTransmitBytes, ClashNetworkInterface, ClashNetworkOutbound, ClashResolver,
  ClashFakeIP, ClashHosts, ClashSessionSpec, ClashSessionResult,
  ClashSessionProviderAll, ClashSessionAttributes, ClashSessionStoreStatus
} from '../model/ClashModels';

/**
 * Contract of the Clash core control surface.
 *
 * The reference client talks to the core over its local REST API. Two
 * implementations exist:
 *   - `ClashApi`: the HTTP client, used when a real core process is running.
 *   - `LocalCore`: the read-only placeholder used when no kernel binary is
 *     available. Profile and editor-session storage stay real (they live in the
 *     application sandbox); kernel-owned state reads back as empty and rejects
 *     writes with `CoreNotRunningError`.
 *
 * Both classes implement this interface so that the pages never depend on the
 * transport.
 */
export interface CoreApi {
  // ---- Lifecycle --------------------------------------------------------

  /**
   * Binds the implementation to the application context.
   *
   * The in-process core stores the imported configurations inside the
   * application sandbox, so it needs the context to resolve the storage
   * directory. The HTTP client ignores it.
   */
  attach(context: common.Context): void;

  /**
   * Points a remote implementation at the running core.
   *
   * The in-process core has no endpoint and ignores the parameters.
   */
  configure(host: string, port: number, secret: string): void;

  /** Whether the implementation is able to serve requests. */
  isReady(): boolean;

  // ---- General / status -------------------------------------------------

  getGeneral(): Promise<ClashGeneralConfig>;

  patchGeneral(mode: string): Promise<void>;

  getStatus(): Promise<ClashExecutorStatus>;

  // ---- Listeners --------------------------------------------------------

  getListeners(): Promise<ClashListener[]>;

  setListenerEnabled(type: string, enabled: boolean): Promise<void>;

  getListenerConfig(type: string): Promise<ClashListenerConfig>;

  patchListenerConfig(type: string, config: ClashListenerConfig): Promise<void>;

  // ---- Proxies ----------------------------------------------------------

  getProxy(name: string): Promise<ClashProxy>;

  /** Every proxy in one document, in kernel order; groups list members by name. */
  getAllProxies(): Promise<ClashProxy[]>;

  selectProxy(group: string, name: string): Promise<void>;

  // ---- Providers --------------------------------------------------------

  getProxyProviders(): Promise<ClashProvider[]>;

  getRuleProviders(): Promise<ClashProvider[]>;

  updateProxyProvider(name: string): Promise<void>;

  updateRuleProvider(name: string): Promise<void>;

  testProxyProvider(name: string): Promise<void>;

  testProviderProxy(provider: string, proxy: string): Promise<void>;

  /** Probes one node; `url` empty means the client's default target. */
  testProxyDelay(name: string, url: string): Promise<void>;

  /** Probes every member of a group; `url` empty means the default target. */
  testGroupDelay(name: string, url: string): Promise<void>;

  /** Measures one URL through a group and returns the delay in milliseconds. */
  probeDelayThrough(group: string, url: string, timeoutMs: number): Promise<number>;

  // ---- Profiles ---------------------------------------------------------

  getProfiles(): Promise<ClashProfile[]>;

  selectProfile(id: string): Promise<void>;

  updateProfile(id: string): Promise<void>;

  deleteProfile(id: string): Promise<void>;

  getProfilesConfig(): Promise<ClashProfilesConfig>;

  patchProfilesConfig(config: ClashProfilesConfig): Promise<void>;

  // ---- Sessions (profile editor scratch space) --------------------------

  createSession(spec: ClashSessionSpec): Promise<ClashSessionResult>;

  deleteSession(id: string): Promise<void>;

  getSessionAttributes(id: string): Promise<ClashSessionAttributes>;

  putSessionAttributes(id: string, attributes: ClashSessionAttributes): Promise<void>;

  /** Refreshes the session configuration from its remote link. */
  updateSessionConfig(id: string): Promise<void>;

  getSessionProviders(id: string): Promise<ClashSessionProviderAll>;

  getSessionConfig(id: string): Promise<string>;

  putSessionConfig(id: string, content: string): Promise<void>;

  /**
   * Script attached to the session's profile, empty when there is none.
   *
   * The script is a file of its own rather than a key inside the configuration,
   * because a remote subscription overwrites the whole document on refresh.
   */
  getSessionScript(id: string): Promise<string>;

  /** Attaches or replaces the script of the session's profile. */
  putSessionScript(id: string, content: string): Promise<void>;

  /** Detaches the script of the session's profile. */
  deleteSessionScript(id: string): Promise<void>;

  getSessionProvider(id: string, type: string, name: string): Promise<string>;

  putSessionProvider(id: string, type: string, name: string, content: string): Promise<void>;

  /**
   * Turns the session into a real profile.
   *
   * The reference client consumes a stream of store status frames; the
   * progress callback mirrors that stream.
   */
  storeSession(id: string, onProgress?: (status: ClashSessionStoreStatus) => void): Promise<void>;

  // ---- Network ----------------------------------------------------------

  getInterface(): Promise<ClashNetworkInterface>;

  patchInterface(value: ClashNetworkInterface): Promise<void>;

  getOutbound(): Promise<ClashNetworkOutbound>;

  patchOutbound(value: ClashNetworkOutbound): Promise<void>;

  getResolver(): Promise<ClashResolver>;

  patchResolver(value: ClashResolver): Promise<void>;

  getFakeIP(): Promise<ClashFakeIP>;

  patchFakeIP(value: ClashFakeIP): Promise<void>;

  getHosts(): Promise<ClashHosts>;

  patchHosts(value: ClashHosts): Promise<void>;

  // ---- Statistics -------------------------------------------------------

  resetStatistics(): Promise<void>;

  pollTraffic(): Promise<ClashTransmitBytes>;

  pollBandwidth(): Promise<ClashTransmitBytes>;

  pollConnectionsCount(): Promise<ClashConnectionsCount>;
}
