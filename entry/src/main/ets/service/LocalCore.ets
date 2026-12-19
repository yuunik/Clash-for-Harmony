import { common } from '@kit.AbilityKit';
import { http } from '@kit.NetworkKit';
import { Preferences, PreferenceKeys } from '../common/Preferences';
import { ProfileStorage, StoredProfile } from './ProfileStorage';
import { ProfileFiles } from '../common/ProfileFiles';
import { ClashConfigParser } from '../model/ClashConfigParser';
import { CoreApi } from './CoreApi';
import {
  ClashFakeIP, ClashGeneralConfig, ClashHosts, ClashListener, ClashListenerConfig,
  ClashNetworkInterface, ClashNetworkOutbound,
  ClashProfile, ClashProfilesConfig, ClashProvider, ClashProxy, ClashResolver,
  ClashSessionAttributes, ClashSessionProviderAll, ClashSessionProviderDescriptor,
  ClashSessionSpec, ClashSessionStoreStatus, ClashSessionResult, ClashExecutorStatus,
  ClashConnectionsCount, ClashTransmitBytes, ClashMode, ClashListenerType
} from '../model/ClashModels';

/**
 * A scratch profile kept inside an editor session before it is stored.
 *
 * The reference client keeps every edit in a temporary session handed out
 * by the core; this in-process counterpart keeps the same scratch record in
 * memory and only persists it once the editor commits the profile.
 */
interface LocalSession {
  /** Stable session identifier. */
  id: string;
  /** Creation kind: `NewURL`, `NewFile` or `Edit`. */
  kind: string;
  /** Remote subscription link, empty for local files. */
  url: string;
  /** Original picked file name, when known. */
  fileName: string;
  /** Draft configuration text. */
  config: string;
  /** Profile id an `Edit` session was cloned from, kept for the commit. */
  sourceProfileId: string;
  /** Editable profile attributes. */
  attributes: ClashSessionAttributes;
  /** Uploaded file provider contents keyed by `type/name`. */
  providerFiles: Record<string, string>;
}

/**
 * In-process fallback implementation of the Clash core control surface.
 *
 * The HarmonyOS port keeps the imported configurations inside the application
 * sandbox through {@link ProfileStorage}. When no real kernel process is running
 * (the usual case before the VPN extension starts), this implementation keeps
 * the very same session / profile semantics locally, so the Profiles page can
 * create, edit, select and delete configurations without a live REST controller.
 */
export class LocalCore implements CoreApi {
  /**
   * Listeners surfaced on the overview page, matching the reference client's
   * empty state: the advanced system proxy / TUN / transparent proxy listeners
   * are not registered until the core exposes them.
   */
  private static readonly OVERVIEW_LISTENERS: string[] = [
    ClashListenerType.VPN, ClashListenerType.DNS, ClashListenerType.HTTP_SOCKS5,
    ClashListenerType.REDIRECT, ClashListenerType.EXTERNAL_CONTROLLER
  ];

  private context: common.Context | null = null;
  private sessions: Map<string, LocalSession> = new Map();
  private activeId: string = '';
  private mode: string = ClashMode.RULE;

  // ---- Network / profile settings (in-memory fallback) ------------------
  // The local core keeps these editable settings for the lifetime of the
  // process, mirroring the real kernel holding them in its running config.
  // They are re-derived from the active profile once a real kernel takes over.
  private outbound: ClashNetworkOutbound = { ipv6: false };
  private resolver: ClashResolver = {
    primaryServers: [],
    fallbackServers: [],
    bootstrapServers: [],
    fallbackFilter: { geoip: false, geoipCode: '', ipcidr: [], domains: [] },
    nameServerPolicy: {}
  };
  private fakeIP: ClashFakeIP = { enabled: false, range: '', filter: [] };
  private iface: ClashNetworkInterface = { name: '', autoDetect: false };
  private hosts: ClashHosts = { hosts: {} };
  private profilesConfig: ClashProfilesConfig = {
    updater: {
      notify: { onSuccess: true, onFailure: true },
      maxRetryCount: 3,
      withTunnel: false
    }
  };
  private listenerConfigs: Map<string, ClashListenerConfig> = new Map();

  // ---- Lifecycle --------------------------------------------------------

  attach(context: common.Context): void {
    this.context = context;
    ProfileFiles.attach(context);
    this.restoreActiveProfile();
  }

  configure(host: string, port: number, secret: string): void {
    // The local core has no endpoint to configure.
  }

  isReady(): boolean {
    return true;
  }

  private requireContext(): common.Context {
    if (this.context === null) {
      throw new Error('Local core is not attached');
    }
    return this.context;
  }

  private async restoreActiveProfile(): Promise<void> {
    try {
      const stored = await Preferences.get().getString(PreferenceKeys.ACTIVE_PROFILE, '');
      if (stored.length > 0) {
        const existing = await this.findProfile(stored);
        this.activeId = existing !== null ? existing.id : '';
      }
    } catch (error) {
      this.activeId = '';
    }
  }

  // ---- General / status -------------------------------------------------

  async getGeneral(): Promise<ClashGeneralConfig> {
    return { mode: this.mode };
  }

  async patchGeneral(mode: string): Promise<void> {
    this.mode = mode;
  }

  async getStatus(): Promise<ClashExecutorStatus> {
    return {
      type: this.activeId.length > 0 ? 'Loaded' : 'Idle',
      profileId: this.activeId.length > 0 ? this.activeId : null
    };
  }

  async getListeners(): Promise<ClashListener[]> {
    return LocalCore.OVERVIEW_LISTENERS.map((type: string): ClashListener => {
      return { type: type, enabled: false, status: null };
    });
  }

  async setListenerEnabled(type: string, enabled: boolean): Promise<void> {
    // Listener toggles are applied by the running kernel; the local core
    // keeps the listeners disabled until a real core takes over.
  }

  async getListenerConfig(type: string): Promise<ClashListenerConfig> {
    const stored = this.listenerConfigs.get(type);
    if (stored !== undefined) {
      return stored;
    }
    return { type: type };
  }

  async patchListenerConfig(type: string, config: ClashListenerConfig): Promise<void> {
    this.listenerConfigs.set(type, config);
  }

  // ---- Proxies ----------------------------------------------------------

  async getProxy(name: string): Promise<ClashProxy> {
    return { name: name, type: 'Selector', udp: true, history: [], proxies: [] };
  }

  async selectProxy(group: string, name: string): Promise<void> {
    // No-op for the local fallback.
  }

  // ---- Providers --------------------------------------------------------

  async getProxyProviders(): Promise<ClashProvider[]> {
    return [];
  }

  async getRuleProviders(): Promise<ClashProvider[]> {
    return [];
  }

  async updateProxyProvider(name: string): Promise<void> {
    // No-op for the local fallback.
  }

  async updateRuleProvider(name: string): Promise<void> {
    // No-op for the local fallback.
  }

  async testProxyProvider(name: string): Promise<void> {
    // No-op for the local fallback.
  }

  async testProviderProxy(provider: string, proxy: string): Promise<void> {
    // No-op for the local fallback.
  }

  // ---- Profiles ---------------------------------------------------------

  async getProfiles(): Promise<ClashProfile[]> {
    const stored = await ProfileStorage.get().list(this.requireContext());
    return stored.map((entry: StoredProfile): ClashProfile => {
      return {
        id: entry.id,
        attributes: {
          name: entry.name,
          updatedAt: entry.updatedAt,
          remoteURL: entry.remoteURL,
          updateExpr: entry.updateExpr
        },
        userInfo: null
      };
    });
  }

  async selectProfile(id: string): Promise<void> {
    const existing = await this.findProfile(id);
    if (existing === null) {
      throw new Error('Profile not found');
    }
    this.activeId = existing.id;
    await Preferences.get().putString(PreferenceKeys.ACTIVE_PROFILE, existing.id);
  }

  async updateProfile(id: string): Promise<void> {
    const existing = await this.findProfile(id);
    if (existing === null) {
      throw new Error('Profile not found');
    }
    if (existing.remoteURL.length === 0) {
      return;
    }
    const content = await this.fetchRemote(existing.remoteURL);
    if (content.trim().length === 0) {
      throw new Error('Empty remote configuration');
    }
    const refreshed: StoredProfile = {
      id: existing.id,
      name: existing.name,
      remoteURL: existing.remoteURL,
      updateExpr: existing.updateExpr,
      updatedAt: LocalCore.nowIso(),
      content: content
    };
    await ProfileStorage.get().put(this.requireContext(), refreshed);
  }

  async deleteProfile(id: string): Promise<void> {
    await ProfileStorage.get().remove(this.requireContext(), id);
    if (this.activeId === id) {
      this.activeId = '';
      await Preferences.get().putString(PreferenceKeys.ACTIVE_PROFILE, '');
    }
  }

  async getProfilesConfig(): Promise<ClashProfilesConfig> {
    return this.profilesConfig;
  }

  async patchProfilesConfig(config: ClashProfilesConfig): Promise<void> {
    this.profilesConfig = config;
  }

  // ---- Sessions ---------------------------------------------------------

  async createSession(spec: ClashSessionSpec): Promise<ClashSessionResult> {
    let config: string = '';
    let url: string = spec.url ?? '';
    let fileName: string = spec.fileName ?? '';
    const sourceProfileId: string = spec.profileId ?? '';

    if (spec.type === 'NewURL') {
      if (url.length === 0) {
        throw new Error('Empty subscription URL');
      }
      config = await this.fetchRemote(url);
      if (config.trim().length === 0) {
        throw new Error('Empty remote configuration');
      }
      if (fileName.length === 0) {
        fileName = LocalCore.displayNameFromUrl(url);
      }
    } else if (spec.type === 'NewFile') {
      const fileContent = spec.fileContent;
      if (fileContent === null || fileContent === undefined || fileContent.length === 0) {
        throw new Error('Empty uploaded configuration');
      }
      const bytes = await ProfileFiles.decodeUpload(fileContent);
      config = ProfileFiles.decodeUtf8(bytes);
      if (config.trim().length === 0) {
        throw new Error('Empty uploaded configuration');
      }
    } else {
      const stored = await this.findProfile(sourceProfileId);
      if (stored === null) {
        throw new Error('Profile not found');
      }
      config = stored.content;
      url = stored.remoteURL;
      fileName = stored.name;
    }

    const sessionId = this.newId();
    const fallbackName = fileName.length > 0
      ? LocalCore.baseName(fileName)
      : (url.length > 0 ? LocalCore.displayNameFromUrl(url) : 'Profile');
    const session: LocalSession = {
      id: sessionId,
      kind: spec.type,
      url: url,
      fileName: fileName,
      config: config,
      sourceProfileId: sourceProfileId,
      attributes: {
        name: fallbackName,
        updatedAt: LocalCore.nowIso(),
        remoteURL: url,
        updateExpr: ''
      },
      providerFiles: {}
    };
    this.sessions.set(sessionId, session);
    return { sessionId: sessionId };
  }

  async deleteSession(id: string): Promise<void> {
    this.sessions.delete(id);
  }

  async getSessionAttributes(id: string): Promise<ClashSessionAttributes> {
    const session = this.requireSession(id);
    return {
      name: session.attributes.name,
      updatedAt: session.attributes.updatedAt,
      remoteURL: session.attributes.remoteURL,
      updateExpr: session.attributes.updateExpr
    };
  }

  async putSessionAttributes(id: string, attributes: ClashSessionAttributes): Promise<void> {
    const session = this.requireSession(id);
    session.attributes = {
      name: attributes.name,
      updatedAt: attributes.updatedAt,
      remoteURL: attributes.remoteURL,
      updateExpr: attributes.updateExpr
    };
  }

  async updateSessionConfig(id: string): Promise<void> {
    const session = this.requireSession(id);
    if (session.url.length === 0) {
      throw new Error('Profile has no remote link');
    }
    const content = await this.fetchRemote(session.url);
    if (content.trim().length === 0) {
      throw new Error('Empty remote configuration');
    }
    session.config = content;
  }

  async getSessionProviders(id: string): Promise<ClashSessionProviderAll> {
    const session = this.requireSession(id);
    return { providers: this.descriptors(session) };
  }

  async getSessionConfig(id: string): Promise<string> {
    const session = this.requireSession(id);
    return session.config;
  }

  async putSessionConfig(id: string, content: string): Promise<void> {
    const session = this.requireSession(id);
    session.config = content;
  }

  async getSessionProvider(id: string, type: string, name: string): Promise<string> {
    const session = this.requireSession(id);
    return session.providerFiles[`${type}/${name}`] ?? '';
  }

  async putSessionProvider(id: string, type: string, name: string, content: string): Promise<void> {
    const session = this.requireSession(id);
    session.providerFiles[`${type}/${name}`] = content;
  }

  async storeSession(id: string, onProgress?: (status: ClashSessionStoreStatus) => void): Promise<void> {
    const session = this.requireSession(id);
    if (session.config.trim().length === 0) {
      throw new Error('Empty configuration');
    }
    const profileId = session.sourceProfileId.length > 0 ? session.sourceProfileId : this.newId();
    const stored: StoredProfile = {
      id: profileId,
      name: session.attributes.name.length > 0 ? session.attributes.name : session.fileName || 'Profile',
      remoteURL: session.attributes.remoteURL,
      updateExpr: session.attributes.updateExpr,
      updatedAt: LocalCore.nowIso(),
      content: session.config
    };
    await ProfileStorage.get().put(this.requireContext(), stored);
    this.activeId = profileId;
    await Preferences.get().putString(PreferenceKeys.ACTIVE_PROFILE, profileId);
    this.sessions.delete(id);
    if (onProgress !== undefined) {
      onProgress({ stage: 'Completed', providerProgress: { total: 1, completed: 1 } });
    }
  }

  // ---- Network ----------------------------------------------------------

  async getInterface(): Promise<ClashNetworkInterface> {
    return this.iface;
  }

  async patchInterface(value: ClashNetworkInterface): Promise<void> {
    this.iface = value;
  }

  async getOutbound(): Promise<ClashNetworkOutbound> {
    return this.outbound;
  }

  async patchOutbound(value: ClashNetworkOutbound): Promise<void> {
    this.outbound = value;
  }

  async getResolver(): Promise<ClashResolver> {
    return this.resolver;
  }

  async patchResolver(value: ClashResolver): Promise<void> {
    this.resolver = value;
  }

  async getFakeIP(): Promise<ClashFakeIP> {
    return this.fakeIP;
  }

  async patchFakeIP(value: ClashFakeIP): Promise<void> {
    this.fakeIP = value;
  }

  async getHosts(): Promise<ClashHosts> {
    return this.hosts;
  }

  async patchHosts(value: ClashHosts): Promise<void> {
    this.hosts = value;
  }

  // ---- Statistics -------------------------------------------------------

  async resetStatistics(): Promise<void> {
    // No-op for the local fallback.
  }

  async pollTraffic(): Promise<ClashTransmitBytes> {
    return LocalCore.zeroTransmit();
  }

  async pollBandwidth(): Promise<ClashTransmitBytes> {
    return LocalCore.zeroTransmit();
  }

  async pollConnectionsCount(): Promise<ClashConnectionsCount> {
    return { now: 0, history: 0 };
  }

  // ---- Helpers ----------------------------------------------------------

  private requireSession(id: string): LocalSession {
    const session = this.sessions.get(id);
    if (session === undefined) {
      throw new Error('Session not found');
    }
    return session;
  }

  private async findProfile(id: string): Promise<StoredProfile | null> {
    const stored = await ProfileStorage.get().list(this.requireContext());
    for (const entry of stored) {
      if (entry.id === id) {
        return entry;
      }
    }
    return null;
  }

  private descriptors(session: LocalSession): ClashSessionProviderDescriptor[] {
    const model = ClashConfigParser.parse(session.config);
    const result: ClashSessionProviderDescriptor[] = [];
    for (const provider of model.proxyProviders) {
      const remote = provider.url.length > 0;
      result.push({
        type: 'Proxy',
        name: provider.name,
        vehicleType: remote ? 'HTTP' : 'File',
        length: remote ? 1 : 0
      });
    }
    for (const provider of model.ruleProviders) {
      const remote = provider.url.length > 0;
      result.push({
        type: 'Rule',
        name: provider.name,
        vehicleType: remote ? 'HTTP' : 'File',
        length: remote ? 1 : 0
      });
    }
    return result;
  }

  private async fetchRemote(url: string): Promise<string> {
    const request = http.createHttp();
    try {
      const response = await request.request(url, {
        method: http.RequestMethod.GET,
        expectDataType: http.HttpDataType.STRING,
        connectTimeout: 8000,
        readTimeout: 10000
      });
      if (response.responseCode < 200 || response.responseCode >= 300) {
        throw new Error(`HTTP ${response.responseCode}`);
      }
      return typeof response.result === 'string' ? response.result : JSON.stringify(response.result);
    } finally {
      request.destroy();
    }
  }

  private static zeroTransmit(): ClashTransmitBytes {
    return { up: 0, down: 0, directUp: 0, directDown: 0, proxyUp: 0, proxyDown: 0 };
  }

  private static nowIso(): string {
    return new Date().toISOString();
  }

  private newId(): string {
    const bytes = new Uint8Array(16);
    for (let index = 0; index < 16; index++) {
      bytes[index] = Math.floor(Math.random() * 256);
    }
    bytes[6] = (bytes[6] & 0x0f) | 0x40;
    bytes[8] = (bytes[8] & 0x3f) | 0x80;
    const hex = Array.from(bytes).map((byte: number): string => {
      return byte.toString(16).padStart(2, '0');
    }).join('');
    return `${hex.substring(0, 8)}-${hex.substring(8, 12)}-${hex.substring(12, 16)}-` +
      `${hex.substring(16, 20)}-${hex.substring(20, 32)}`;
  }

  private static displayNameFromUrl(url: string): string {
    let rest = url;
    const scheme = rest.indexOf('://');
    if (scheme >= 0) {
      rest = rest.substring(scheme + 3);
    }
    const slash = rest.indexOf('/');
    if (slash > 0) {
      rest = rest.substring(0, slash);
    }
    const at = rest.indexOf('@');
    if (at >= 0) {
      rest = rest.substring(at + 1);
    }
    const colon = rest.indexOf(':');
    if (colon > 0) {
      rest = rest.substring(0, colon);
    }
    return rest.length > 0 ? rest : url;
  }

  private static baseName(fileName: string): string {
    const slash = fileName.lastIndexOf('/');
    const name = slash >= 0 ? fileName.substring(slash + 1) : fileName;
    const dot = name.lastIndexOf('.');
    return dot > 0 ? name.substring(0, dot) : name;
  }
}
