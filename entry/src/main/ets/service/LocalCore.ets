import { common } from '@kit.AbilityKit';
import { http } from '@kit.NetworkKit';
import { Preferences, PreferenceKeys } from '../common/Preferences';
import { ProfileStorage, StoredProfile } from './ProfileStorage';
import { ProfileFiles } from '../common/ProfileFiles';
import { ClashConfigParser } from '../model/ClashConfigParser';
import { CoreApi } from './CoreApi';
import { CoreNotRunningError } from './CoreErrors';
import { ProfileUpdaterSettings } from './ProfileUpdaterSettings';
import { VpnListenerSettings } from './VpnListenerSettings';
import {
  ClashFakeIP, ClashGeneralConfig, ClashHosts, ClashListener, ClashListenerConfig,
  ClashNetworkInterface, ClashNetworkOutbound,
  ClashProfile, ClashProfilesConfig, ClashProvider, ClashProxy, ClashResolver,
  ClashSessionAttributes, ClashSessionProviderAll, ClashSessionProviderDescriptor,
  ClashSessionSpec, ClashSessionStoreStatus, ClashSessionResult, ClashExecutorStatus,
  ClashExecutorStatusType,
  ClashConnectionsCount, ClashTransmitBytes, ClashMode, ClashListenerType, idleListeners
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
  /** Script drafted in the session, empty when the profile has none. */
  script: string;
}

/**
 * Read-only placeholder for the Clash core control surface.
 *
 * The HarmonyOS port keeps the imported configurations inside the application
 * sandbox through {@link ProfileStorage}, so profile and editor-session
 * operations are real even before a kernel runs. Everything a running kernel
 * owns — the outbound mode, listeners, proxy selection, providers, network
 * settings and statistics — is rejected with {@link CoreNotRunningError}
 * instead of pretending to succeed, because a silent success left the UI
 * showing values that never took effect.
 */
export class LocalCore implements CoreApi {
  private context: common.Context | null = null;
  private sessions: Map<string, LocalSession> = new Map();
  private activeId: string = '';
  private mode: string = ClashMode.RULE;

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
    throw new CoreNotRunningError();
  }

  /**
   * No kernel means nothing is loaded: the reported profile id only marks the
   * configuration the user selected, so the status stays `Idle`.
   */
  async getStatus(): Promise<ClashExecutorStatus> {
    return {
      type: ClashExecutorStatusType.IDLE,
      profileId: this.activeId.length > 0 ? this.activeId : null
    };
  }

  async getListeners(): Promise<ClashListener[]> {
    // The same rows the running core reports, all off: a shorter list here is
    // what used to make rows appear and disappear across a connect.
    return idleListeners();
  }

  async setListenerEnabled(type: string, enabled: boolean): Promise<void> {
    throw new CoreNotRunningError();
  }

  async getListenerConfig(type: string): Promise<ClashListenerConfig> {
    if (type === ClashListenerType.VPN) {
      // The tunnel belongs to the VPN extension, so its settings live on the
      // device and can be read whether or not a kernel is up.
      return VpnListenerSettings.get();
    }
    throw new CoreNotRunningError();
  }

  async patchListenerConfig(type: string, config: ClashListenerConfig): Promise<void> {
    if (type !== ClashListenerType.VPN) {
      throw new CoreNotRunningError();
    }
    await VpnListenerSettings.put(config);
  }

  // ---- Proxies ----------------------------------------------------------

  async getProxy(name: string): Promise<ClashProxy> {
    return { name: name, type: 'Selector', udp: true, history: [], proxies: [] };
  }

  /** No kernel means no groups; the page shows its empty state, not an error. */
  async getAllProxies(): Promise<ClashProxy[]> {
    return [];
  }

  async selectProxy(group: string, name: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  // ---- Providers --------------------------------------------------------

  async getProxyProviders(): Promise<ClashProvider[]> {
    return [];
  }

  async getRuleProviders(): Promise<ClashProvider[]> {
    return [];
  }

  async updateProxyProvider(name: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  async updateRuleProvider(name: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  async testProxyProvider(name: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  async testProviderProxy(provider: string, proxy: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  async testProxyDelay(name: string, url: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  async testGroupDelay(name: string, url: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  async probeDelayThrough(group: string, url: string, timeoutMs: number): Promise<number> {
    throw new CoreNotRunningError();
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
    return { updater: await ProfileUpdaterSettings.get() };
  }

  async patchProfilesConfig(config: ClashProfilesConfig): Promise<void> {
    // These settings describe how this app downloads, not what the kernel runs,
    // so they are saved on the device and stay editable while it is offline.
    await ProfileUpdaterSettings.put(config.updater);
  }

  // ---- Sessions ---------------------------------------------------------

  async createSession(spec: ClashSessionSpec): Promise<ClashSessionResult> {
    let config: string = '';
    let url: string = spec.url ?? '';
    let fileName: string = '';
    // A profile keeps its user-visible name verbatim; only a picked file has an
    // extension worth stripping, so the two are tracked separately.
    let profileName: string = '';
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
      fileName = '';
      profileName = stored.name;
    }

    const sessionId = this.newId();
    const fallbackName = profileName.length > 0
      ? profileName
      : (fileName.length > 0
        ? LocalCore.baseName(fileName)
        : (url.length > 0 ? LocalCore.displayNameFromUrl(url) : 'Profile'));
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
      providerFiles: {},
      script: sourceProfileId.length > 0
        ? ProfileStorage.get().readScript(this.requireContext(), sourceProfileId)
        : ''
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
    // Editing the configuration of a stored profile writes it through right
    // away, so the change survives a restart and can be reloaded by the core.
    if (session.sourceProfileId.length === 0) {
      return;
    }
    const stored = await this.findProfile(session.sourceProfileId);
    if (stored !== null) {
      stored.content = content;
      stored.updatedAt = LocalCore.nowIso();
      await ProfileStorage.get().put(this.requireContext(), stored);
    }
  }

  async getSessionScript(id: string): Promise<string> {
    const session = this.requireSession(id);
    return session.script;
  }

  async putSessionScript(id: string, content: string): Promise<void> {
    const session = this.requireSession(id);
    session.script = content;
    // Same rule as the configuration: a stored profile takes the script
    // immediately, so a reconnect can pick it up without another edit.
    if (session.sourceProfileId.length === 0) {
      return;
    }
    ProfileStorage.get().writeScript(this.requireContext(), session.sourceProfileId, content);
  }

  async deleteSessionScript(id: string): Promise<void> {
    const session = this.requireSession(id);
    session.script = '';
    if (session.sourceProfileId.length === 0) {
      return;
    }
    ProfileStorage.removeScript(this.requireContext(), session.sourceProfileId);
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
    const report = (stage: string, total: number, completed: number): void => {
      if (onProgress === undefined) {
        return;
      }
      onProgress({ stage: stage, providerProgress: { total: total, completed: completed } });
    };
    report('Verifying', 0, 0);
    if (session.config.trim().length === 0) {
      throw new Error('Empty configuration');
    }
    // Parsing here is what turns a broken YAML into a readable reason instead of
    // a profile that only fails later, when the kernel tries to load it.
    const parsed = ClashConfigParser.validate(session.config);
    const providers = parsed.proxyProviders.length + parsed.ruleProviders.length;
    report(providers > 0 ? 'Uploading' : 'Saving', providers, 0);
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
    if (session.script.length > 0) {
      ProfileStorage.get().writeScript(this.requireContext(), profileId, session.script);
    }
    // Providers live in the same document, so the single write persists them all.
    report('Completed', providers, providers);
    this.activeId = profileId;
    await Preferences.get().putString(PreferenceKeys.ACTIVE_PROFILE, profileId);
    this.sessions.delete(id);
  }

  // ---- Network ----------------------------------------------------------
  // Network settings live in the running configuration, so they read back as
  // defaults and reject every change until a kernel owns them.

  async getInterface(): Promise<ClashNetworkInterface> {
    return { name: '', autoDetect: false };
  }

  async patchInterface(value: ClashNetworkInterface): Promise<void> {
    throw new CoreNotRunningError();
  }

  async getOutbound(): Promise<ClashNetworkOutbound> {
    return { ipv6: false };
  }

  async patchOutbound(value: ClashNetworkOutbound): Promise<void> {
    throw new CoreNotRunningError();
  }

  async getResolver(): Promise<ClashResolver> {
    return {
      primaryServers: [],
      fallbackServers: [],
      bootstrapServers: [],
      fallbackFilter: { geoip: false, geoipCode: '', ipcidr: [], domains: [] },
      nameServerPolicy: {}
    };
  }

  async patchResolver(value: ClashResolver): Promise<void> {
    throw new CoreNotRunningError();
  }

  async getFakeIP(): Promise<ClashFakeIP> {
    return { enabled: false, range: '', filter: [] };
  }

  async patchFakeIP(value: ClashFakeIP): Promise<void> {
    throw new CoreNotRunningError();
  }

  async getHosts(): Promise<ClashHosts> {
    return { hosts: {} };
  }

  async patchHosts(value: ClashHosts): Promise<void> {
    throw new CoreNotRunningError();
  }

  // ---- Statistics -------------------------------------------------------

  async resetStatistics(): Promise<void> {
    throw new CoreNotRunningError();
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
    let request: http.HttpRequest | null = null;
    try {
      request = http.createHttp();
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
    } catch (error) {
      throw error as Error;
    } finally {
      if (request !== null) {
        request.destroy();
      }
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
