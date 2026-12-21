/**
 * Data models mirroring the Clash core REST API wire format.
 * Field names match the JSON keys consumed by the Android client.
 */

/** The `/proxies/{name}/delay` answer: the measured round trip. */
export interface ClashDelayResult {
  delay: number;
}

export interface ClashProxyDelay {
  time: string;
  delay: number;
  meanDelay: number;
}

export interface ClashProxy {
  name: string;
  type: string;
  udp: boolean;
  history: ClashProxyDelay[];
  proxies?: ClashProxy[] | null;
  providers?: string[] | null;
  now?: string | null;
  /** Member names of a group, in configuration order. */
  all?: string[] | null;
  /** Groups the kernel itself asks not to be shown (GLOBAL). */
  hidden?: boolean;
  /** Whether the last health check held. */
  alive?: boolean;
  /** Probe target a group declares for its health checks. */
  testUrl?: string;
}

export interface ClashProvider {
  name: string;
  type: string;
  vehicleType: string;
  updatedAt?: string | null;
  proxies?: ClashProxy[];
}

export interface ClashProviderAll {
  providers: Record<string, ClashProvider>;
}

/** The whole `/proxies` document, keyed by proxy name. */
export interface ClashProxiesAll {
  proxies: Record<string, ClashProxy>;
}

export interface ClashProfileAttributes {
  name: string;
  updatedAt: string;
  remoteURL?: string;
  updateExpr?: string;
}

export interface ClashProfileUserInfo {
  upload: number;
  download: number;
  total: number;
  expireAt: string;
}

export interface ClashProfile {
  id: string;
  attributes: ClashProfileAttributes;
  userInfo?: ClashProfileUserInfo | null;
}

export interface ClashProfileAll {
  profiles: ClashProfile[];
}

export interface ClashProfileUpdaterNotify {
  onSuccess: boolean;
  onFailure: boolean;
}

export interface ClashProfileUpdater {
  notify: ClashProfileUpdaterNotify;
  maxRetryCount: number;
  withTunnel: boolean;
}

export interface ClashProfilesConfig {
  updater: ClashProfileUpdater;
}

export interface ClashExecutorStatus {
  type: string;
  profileId?: string | null;
  error?: string | null;
  /** The profile on disk no longer matches what the core is running. */
  hasChanges?: boolean;
}

export interface ClashGeneralConfig {
  mode: string;
  /** Whether the active profile carries a script, so the Script chip can act. */
  script?: boolean;
}

export interface ClashListener {
  /** Listener type, taken from the key of the `/listeners` response map. */
  type: string;
  enabled: boolean;
  status?: ClashListenerStatus | null;
}

export interface ClashListenerAll {
  listeners: Record<string, ClashListener>;
}

export interface ClashListenerStatus {
  type: string;
  hasChanges?: boolean;
  dnsHijacked?: boolean;
  systemProxyListening?: boolean;
  address?: string;
  routeInserted?: boolean;
  boosted?: boolean;
  listenAt?: string;
  users?: string[];
  excludes?: string[];
  ipv6?: boolean;
  useHosts?: boolean;
  secret?: string;
  udp?: boolean;
}

/**
 * The order the overview lists the listeners in, matching the reference client.
 *
 * The kernel answers `/listeners` with a map, a map has no order, and a
 * re-encoded one arrives in whatever order it was walked: without a fixed order
 * on this side the rows shuffle on every refresh.
 */
export const ClashListenerOrder: string[] = [
  'VPN',
  'SystemProxy',
  'TUN',
  'DNS',
  'HTTPSocks5',
  'Redirect',
  'TransProxy',
  'ExternalController'
];

/** Where a type sits in the overview; unknown types go last. */
export function listenerRank(type: string): number {
  const index: number = ClashListenerOrder.indexOf(type);
  return index < 0 ? ClashListenerOrder.length : index;
}

/**
 * One row per listener type, all off.
 *
 * `/listeners` answers from the running configuration, so it goes silent with
 * the core. Seeding these rows is what keeps the overview section in place,
 * instead of collapsing to nothing whenever the tunnel is down.
 */
export function idleListeners(): ClashListener[] {
  const rows: ClashListener[] = [];
  for (const type of ClashListenerOrder) {
    rows.push({ type: type, enabled: false, status: null });
  }
  return rows;
}

export interface ClashAccessControlConfig {
  mode: string;
  packages: string[];
}

export interface ClashListenerSystemProxyConfig {
  enabled: boolean;
  excludes: string[];
}

export interface ClashListenerConfig {
  /** Polymorphic discriminator, matching the sealed class name used by the core. */
  type: string;
  dnsHijack?: boolean;
  routeMode?: string;
  systemProxy?: ClashListenerSystemProxyConfig;
  accessControl?: ClashAccessControlConfig;
  address?: string;
  autoRoute?: boolean;
  boost?: boolean;
  listenAt?: string;
  users?: Record<string, string>;
  listenAddr?: string;
  excludes?: string[];
  ipv6?: boolean;
  useHosts?: boolean;
  secret?: string;
  udp?: boolean;
}
export interface ClashConnectionsCount {
  now: number;
  history: number;
}

export interface ClashTransmitBytes {
  up: number;
  down: number;
  directUp: number;
  directDown: number;
  proxyUp: number;
  proxyDown: number;
}

export interface ClashNetworkInterface {
  name: string;
  autoDetect?: boolean | null;
}

export interface ClashNetworkOutbound {
  ipv6: boolean;
}

export interface ClashResolverFallbackFilter {
  geoip: boolean;
  geoipCode: string;
  ipcidr: string[];
  domains: string[];
}

export interface ClashResolver {
  primaryServers: string[];
  fallbackServers: string[];
  bootstrapServers: string[];
  fallbackFilter: ClashResolverFallbackFilter;
  nameServerPolicy: Record<string, string>;
}

export interface ClashFakeIP {
  enabled: boolean;
  range: string;
  filter: string[];
}

export interface ClashHosts {
  hosts: Record<string, string>;
}

export interface ClashEventPayload {
  source: string;
  event: Record<string, string>;
}

export interface ClashSessionSpec {
  type: string;
  profileId?: string | null;
  url?: string | null;
  fileName?: string | null;
  fileContent?: string | null;
}

export interface ClashSessionAttributes {
  name: string;
  updatedAt: string;
  remoteURL: string;
  updateExpr: string;
}

export interface ClashSessionResult {
  sessionId: string;
}

export interface ClashSessionProviderDescriptor {
  type: string;
  name: string;
  vehicleType: string;
  length: number;
}

export interface ClashSessionProviderAll {
  providers: ClashSessionProviderDescriptor[];
}

export interface ClashSessionStoreStatus {
  stage: string;
  providerProgress?: ClashSessionProviderProgress | null;
  error?: string | null;
}

export interface ClashSessionProviderProgress {
  total: number;
  completed: number;
}

/** Vehicle type of a session provider, matching the core's wire values. */
export class ClashSessionProviderVehicleType {
  static readonly HTTP: string = 'HTTP';
  static readonly FILE: string = 'File';
  static readonly COMPATIBLE: string = 'Compatible';
}

/** Enum-like constants matching the core's wire values. */
export class ClashMode {
  static readonly DIRECT: string = 'direct';
  static readonly GLOBAL: string = 'global';
  static readonly RULE: string = 'rule';
  static readonly SCRIPT: string = 'script';
  static readonly ALL: string[] = ['direct', 'global', 'rule', 'script'];
}

export class ClashListenerType {
  static readonly VPN: string = 'VPN';
  static readonly SYSTEM_PROXY: string = 'SystemProxy';
  static readonly TUN: string = 'TUN';
  static readonly DNS: string = 'DNS';
  static readonly HTTP_SOCKS5: string = 'HTTPSocks5';
  static readonly REDIRECT: string = 'Redirect';
  static readonly TRANS_PROXY: string = 'TransProxy';
  static readonly EXTERNAL_CONTROLLER: string = 'ExternalController';
  static readonly ALL: string[] = [
    'VPN', 'SystemProxy', 'TUN', 'DNS',
    'HTTPSocks5', 'Redirect', 'TransProxy', 'ExternalController'
  ];
}

export class ClashProxyType {
  static readonly DIRECT: string = 'Direct';
  static readonly REJECT: string = 'Reject';
  static readonly SELECTOR: string = 'Selector';
  static readonly FALLBACK: string = 'Fallback';
  static readonly URL_TEST: string = 'URLTest';
  static readonly LOAD_BALANCE: string = 'LoadBalance';
  static readonly RELAY: string = 'Relay';
  /** Group types that hold selectable members. */
  static readonly GROUPS: string[] = ['Relay', 'Selector', 'Fallback', 'URLTest', 'LoadBalance'];
  static isGroup(type: string): boolean {
    return ClashProxyType.GROUPS.indexOf(type) >= 0;
  }
}

export class ClashExecutorStatusType {
  static readonly IDLE: string = 'Idle';
  static readonly LOADING: string = 'Loading';
  static readonly LOADED: string = 'Loaded';
  static readonly ERROR: string = 'Error';
}
