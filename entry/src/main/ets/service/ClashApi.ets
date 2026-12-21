import { http, webSocket } from '@kit.NetworkKit';
import { util } from '@kit.ArkTS';
import { common } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';
import { CoreApi } from './CoreApi';
import { CoreNotRunningError } from './CoreErrors';
import {
  ClashProxy, ClashProxiesAll, ClashProvider, ClashProviderAll, ClashProfile, ClashProfileAll,
  ClashProfilesConfig, ClashExecutorStatus, ClashGeneralConfig, ClashListener,
  ClashListenerAll, ClashListenerConfig, ClashConnectionsCount, ClashTransmitBytes,
  ClashNetworkInterface, ClashNetworkOutbound, ClashResolver, ClashFakeIP, ClashHosts,
  ClashSessionSpec, ClashSessionResult, ClashSessionProviderAll, ClashSessionAttributes,
  ClashSessionStoreStatus, ClashDelayResult, listenerRank
} from '../model/ClashModels';

/**
 * Thin REST client for the Clash core's local control API.
 *
 * The core exposes the same endpoint set that the Android client consumes:
 *   /general /status /listeners /proxies /providers /profiles /network ...
 */
export class ClashApi implements CoreApi {
  /** 204 endpoint the reference client uses for delay probes. */
  static readonly DEFAULT_TEST_URL: string = 'https://www.gstatic.com/generate_204';
  /** Upper bound the reference asks the core to honour per probe. */
  static readonly TEST_TIMEOUT_MS: number = 5000;

  private baseUrl: string = '';
  private secret: string = '';
  private eventsRequest: http.HttpRequest | null = null;

  configure(host: string, port: number, secret: string): void {
    this.baseUrl = `http://${host}:${port}`;
    this.secret = secret;
  }

  /** The HTTP client is configured by host/port/secret, so the context is unused. */
  attach(context: common.Context): void {
  }

  /**
   * Opens the event stream the core pushes status and mode on.
   *
   * The reference client subscribes instead of polling, so a profile edit, a
   * crash or a mode change reaches the page without waiting for the next tick.
   * Frames are `data: {json}` separated by blank lines, as in server-sent
   * events; a lone `: ping` line is a heartbeat.
   */
  openEvents(onFrame: (frame: string) => void, onClosed: () => void): void {
    this.closeEvents();
    if (!this.configured) {
      return;
    }
    const request = http.createHttp();
    this.eventsRequest = request;
    let buffer = '';
    const decoder = util.TextDecoder.create('utf-8', { ignoreBOM: true });
    request.on('dataReceive', (chunk: ArrayBuffer) => {
      buffer += decoder.decodeToString(new Uint8Array(chunk));
      let boundary = buffer.indexOf('\n\n');
      while (boundary >= 0) {
        const block = buffer.substring(0, boundary);
        buffer = buffer.substring(boundary + 2);
        for (const line of block.split('\n')) {
          const trimmed = line.trim();
          if (trimmed.startsWith('data:')) {
            const payload = trimmed.substring(5).trim();
            if (payload.length > 0) {
              onFrame(payload);
            }
          }
        }
        boundary = buffer.indexOf('\n\n');
      }
    });
    request.on('dataEnd', () => {
      this.eventsRequest = null;
      onClosed();
    });
    request.requestInStream(`${this.baseUrl}/events`, {
      method: http.RequestMethod.GET,
      header: this.headers(),
      connectTimeout: 3000,
      // The stream never ends on its own; a read timeout would cut it at 60 s.
      readTimeout: 0
    }, (error: BusinessError) => {
      if (error) {
        this.eventsRequest = null;
        onClosed();
      }
    });
  }

  /** Drops the event stream; the core sees the client disappear and stops. */
  closeEvents(): void {
    const request = this.eventsRequest;
    if (request === null) {
      return;
    }
    this.eventsRequest = null;
    try {
      request.off('dataReceive');
      request.off('dataEnd');
      request.destroy();
    } catch (error) {
      // A stream that is already gone needs no cleanup.
    }
  }

  isReady(): boolean {
    return this.configured;
  }

  get configured(): boolean {
    return this.baseUrl.length > 0;
  }

  private headers(): Record<string, string> {
    const headers: Record<string, string> = { 'Content-Type': 'application/json; charset=utf-8' };
    if (this.secret.length > 0) {
      headers['Authorization'] = `Bearer ${this.secret}`;
    }
    return headers;
  }

  private async requestRaw(method: http.RequestMethod, path: string, body?: string): Promise<string> {
    let request: http.HttpRequest | null = null;
    try {
      request = http.createHttp();
      const response = await request.request(`${this.baseUrl}${path}`, {
        method: method,
        header: this.headers(),
        extraData: body,
        expectDataType: http.HttpDataType.STRING,
        connectTimeout: 5000,
        readTimeout: 10000
      });
      if (response.responseCode < 200 || response.responseCode >= 300) {
        throw new Error(`HTTP ${response.responseCode}: ${response.result}`);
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

  private async requestJson<T>(method: http.RequestMethod, path: string, body?: string): Promise<T> {
    const raw = await this.requestRaw(method, path, body);
    if (raw.length === 0) {
      throw new Error(`Empty response for ${path}`);
    }
    return JSON.parse(raw) as T;
  }

  private async requestUnit(method: http.RequestMethod, path: string, body?: string): Promise<void> {
    await this.requestRaw(method, path, body);
  }

  private static encode(value: string): string {
    return encodeURIComponent(value);
  }

  // ---- General / status -------------------------------------------------

  async getGeneral(): Promise<ClashGeneralConfig> {
    return this.requestJson<ClashGeneralConfig>(http.RequestMethod.GET, '/general');
  }

  async patchGeneral(mode: string): Promise<void> {
    await this.requestUnit(http.RequestMethod.PATCH, '/general', JSON.stringify({ mode: mode }));
  }

  async getStatus(): Promise<ClashExecutorStatus> {
    return this.requestJson<ClashExecutorStatus>(http.RequestMethod.GET, '/status');
  }

  // ---- Listeners --------------------------------------------------------

  async getListeners(): Promise<ClashListener[]> {
    const all = await this.requestJson<ClashListenerAll>(http.RequestMethod.GET, '/listeners');
    const result: ClashListener[] = [];
    const map = all.listeners;
    if (map) {
      for (const key of Object.keys(map)) {
        const listener = map[key];
        result.push({
          type: key,
          enabled: listener.enabled,
          status: listener.status
        });
      }
    }
    // The response is a map, so its order is a walk of it, not a list the core
    // decided on. Sorting here is what keeps the overview rows from moving.
    result.sort((left: ClashListener, right: ClashListener) =>
      listenerRank(left.type) - listenerRank(right.type));
    return result;
  }

  async setListenerEnabled(type: string, enabled: boolean): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.PUT,
      `/listeners/${ClashApi.encode(type)}/enabled`,
      JSON.stringify({ enabled: enabled })
    );
  }

  async getListenerConfig(type: string): Promise<ClashListenerConfig> {
    return this.requestJson<ClashListenerConfig>(
      http.RequestMethod.GET, `/listeners/${ClashApi.encode(type)}/config`);
  }

  async patchListenerConfig(type: string, config: ClashListenerConfig): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.PATCH,
      `/listeners/${ClashApi.encode(type)}/config`,
      JSON.stringify(config)
    );
  }

  // ---- Proxies ----------------------------------------------------------

  async getProxy(name: string): Promise<ClashProxy> {
    return this.requestJson<ClashProxy>(http.RequestMethod.GET, `/proxies/${ClashApi.encode(name)}`);
  }

  /**
   * Every proxy and group the kernel knows, in the order the document lists
   * them. A group only carries the names of its members, so one request for the
   * whole map is what lets a page show every group without a request per group.
   */
  async getAllProxies(): Promise<ClashProxy[]> {
    const all = await this.requestJson<ClashProxiesAll>(http.RequestMethod.GET, '/proxies');
    const map = all.proxies;
    const result: ClashProxy[] = [];
    if (map) {
      for (const key of Object.keys(map)) {
        result.push(map[key]);
      }
    }
    return result;
  }

  async selectProxy(group: string, name: string): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.PUT,
      `/proxies/${ClashApi.encode(group)}`,
      JSON.stringify({ name: name })
    );
  }

  /**
   * Health-checks one proxy or one whole group.
   *
   * The kernel's own endpoints update the `history` of every probed proxy, which
   * is where the delay shown next to a node comes from. A provider health check
   * only covers nodes that belong to a provider, so it is not a substitute.
   */
  async testProxyDelay(name: string, url: string): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.GET,
      `/proxies/${ClashApi.encode(name)}/delay${ClashApi.delayQuery(url)}`
    );
  }

  async testGroupDelay(name: string, url: string): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.GET,
      `/group/${ClashApi.encode(name)}/delay${ClashApi.delayQuery(url)}`
    );
  }

  /**
   * Measures one URL through a group and returns the delay in milliseconds.
   *
   * The kernel performs the request itself, so the traffic leaves through the
   * group's selected node: this application is always excluded from its own
   * tunnel (otherwise the kernel's own sockets would loop back into it), which
   * makes an in-app HTTP client useless for measuring the tunnel.
   */
  async probeDelayThrough(group: string, url: string, timeoutMs: number): Promise<number> {
    const path = `/proxies/${ClashApi.encode(group)}/delay` +
      `?url=${ClashApi.encode(url)}&timeout=${timeoutMs}`;
    try {
      const result = await this.requestJson<ClashDelayResult>(http.RequestMethod.GET, path);
      return result.delay;
    } catch (error) {
      throw new Error(ClashApi.kernelMessage((error as Error).message));
    }
  }

  /** Pulls the kernel's `{"message":"..."}` body out of an HTTP failure. */
  private static kernelMessage(raw: string): string {
    const match = raw.match(/"message"\s*:\s*"([^"]*)"/);
    if (match !== null && match.length > 1) {
      return match[1];
    }
    return raw;
  }

  private static delayQuery(url: string): string {
    const target = url.length > 0 ? url : ClashApi.DEFAULT_TEST_URL;
    return `?url=${ClashApi.encode(target)}&timeout=${ClashApi.TEST_TIMEOUT_MS}`;
  }

  // ---- Providers --------------------------------------------------------

  async getProxyProviders(): Promise<ClashProvider[]> {
    const all = await this.requestJson<ClashProviderAll>(http.RequestMethod.GET, '/providers/proxies');
    return ClashApi.toProviderList(all);
  }

  async getRuleProviders(): Promise<ClashProvider[]> {
    const all = await this.requestJson<ClashProviderAll>(http.RequestMethod.GET, '/providers/rules');
    return ClashApi.toProviderList(all);
  }

  private static toProviderList(all: ClashProviderAll): ClashProvider[] {
    const result: ClashProvider[] = [];
    const map = all.providers;
    if (map) {
      for (const key of Object.keys(map)) {
        result.push(map[key]);
      }
    }
    return result;
  }

  async updateProxyProvider(name: string): Promise<void> {
    await this.requestUnit(http.RequestMethod.PUT, `/providers/proxies/${ClashApi.encode(name)}`);
  }

  async updateRuleProvider(name: string): Promise<void> {
    await this.requestUnit(http.RequestMethod.PUT, `/providers/rules/${ClashApi.encode(name)}`);
  }

  async testProxyProvider(name: string): Promise<void> {
    await this.requestUnit(http.RequestMethod.GET, `/providers/proxies/${ClashApi.encode(name)}/healthcheck`);
  }

  async testProviderProxy(provider: string, proxy: string): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.GET,
      `/providers/proxies/${ClashApi.encode(provider)}/${ClashApi.encode(proxy)}/healthcheck`
    );
  }

  // ---- Profiles ---------------------------------------------------------

  async getProfiles(): Promise<ClashProfile[]> {
    const all = await this.requestJson<ClashProfileAll>(http.RequestMethod.GET, '/profiles');
    return all.profiles ?? [];
  }

  async selectProfile(id: string): Promise<void> {
    await this.requestUnit(http.RequestMethod.PUT, `/profiles/${ClashApi.encode(id)}`);
  }

  async updateProfile(id: string): Promise<void> {
    await this.requestUnit(http.RequestMethod.PUT, `/profiles/${ClashApi.encode(id)}`);
  }

  async deleteProfile(id: string): Promise<void> {
    await this.requestUnit(http.RequestMethod.DELETE, `/profiles/${ClashApi.encode(id)}`);
  }

  async getProfilesConfig(): Promise<ClashProfilesConfig> {
    return this.requestJson<ClashProfilesConfig>(http.RequestMethod.GET, '/profiles/config');
  }

  async patchProfilesConfig(config: ClashProfilesConfig): Promise<void> {
    await this.requestUnit(http.RequestMethod.PATCH, '/profiles/config', JSON.stringify(config));
  }

  // ---- Sessions (profile editor scratch space) --------------------------

  async createSession(spec: ClashSessionSpec): Promise<ClashSessionResult> {
    return this.requestJson<ClashSessionResult>(
      http.RequestMethod.POST, '/profiles/sessions', JSON.stringify(spec));
  }

  async deleteSession(id: string): Promise<void> {
    await this.requestUnit(http.RequestMethod.DELETE, `/profiles/sessions/${ClashApi.encode(id)}`);
  }

  async getSessionAttributes(id: string): Promise<ClashSessionAttributes> {
    return this.requestJson<ClashSessionAttributes>(
      http.RequestMethod.GET, `/profiles/sessions/${ClashApi.encode(id)}/attributes`);
  }

  async putSessionAttributes(id: string, attributes: ClashSessionAttributes): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.PUT,
      `/profiles/sessions/${ClashApi.encode(id)}/attributes`,
      JSON.stringify(attributes)
    );
  }

  /** Triggers a refresh of the session configuration from its remote link. */
  async updateSessionConfig(id: string): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.PUT, `/profiles/sessions/${ClashApi.encode(id)}/config`);
  }

  async getSessionProviders(id: string): Promise<ClashSessionProviderAll> {
    return this.requestJson<ClashSessionProviderAll>(
      http.RequestMethod.GET, `/profiles/sessions/${ClashApi.encode(id)}/providers`);
  }

  async getSessionConfig(id: string): Promise<string> {
    return this.requestRaw(http.RequestMethod.GET, `/profiles/sessions/${ClashApi.encode(id)}/config`);
  }

  async putSessionConfig(id: string, content: string): Promise<void> {
    await this.requestUnit(
      http.RequestMethod.PUT, `/profiles/sessions/${ClashApi.encode(id)}/config`, content);
  }

  async getSessionProvider(id: string, type: string, name: string): Promise<string> {
    const kind = type === 'Rule' ? 'rules' : 'proxies';
    return this.requestRaw(
      http.RequestMethod.GET,
      `/profiles/sessions/${ClashApi.encode(id)}/providers/${kind}/${ClashApi.encode(name)}`);
  }

  async putSessionProvider(id: string, type: string, name: string, content: string): Promise<void> {
    const kind = type === 'Rule' ? 'rules' : 'proxies';
    await this.requestUnit(
      http.RequestMethod.PUT,
      `/profiles/sessions/${ClashApi.encode(id)}/providers/${kind}/${ClashApi.encode(name)}`,
      content
    );
  }

  /**
   * The kernels that answer over HTTP (the Android one, Clash Premium) keep the
   * script inside their own profile store and have no endpoint for it, and this
   * port always stores profiles on the device. Reaching these means a caller
   * bypassed {@link CoreService.store}.
   */
  async getSessionScript(id: string): Promise<string> {
    throw new CoreNotRunningError();
  }

  async putSessionScript(id: string, content: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  async deleteSessionScript(id: string): Promise<void> {
    throw new CoreNotRunningError();
  }

  /**
   * Stores the session, turning it into a real profile.
   *
   * The reference client opens a WebSocket on `/profiles/sessions/{id}/store`
   * and consumes a stream of `StoreStatus` frames until the stage turns into
   * `Completed` (success) or `Failed` (error).
   */
  async storeSession(id: string, onProgress?: (status: ClashSessionStoreStatus) => void): Promise<void> {
    const url = this.websocketUrl(`/profiles/sessions/${ClashApi.encode(id)}/store`);
    const socket = webSocket.createWebSocket();
    const header: Record<string, string> = this.headers();
    return new Promise<void>((resolve, reject) => {
      let settled = false;
      const succeed = (): void => {
        if (!settled) {
          settled = true;
          socket.close();
          resolve();
        }
      };
      const fail = (message: string): void => {
        if (!settled) {
          settled = true;
          socket.close();
          reject(new Error(message));
        }
      };
      socket.on('open', (): void => {
        // The core starts streaming the store status right after the handshake.
      });
      socket.on('message', (error: BusinessError, data: string | ArrayBuffer): void => {
        if (error !== undefined && error !== null) {
          fail(error.message);
          return;
        }
        if (typeof data !== 'string') {
          return;
        }
        try {
          const status = JSON.parse(data) as ClashSessionStoreStatus;
          if (status.stage === 'Completed') {
            succeed();
            return;
          }
          if (status.stage === 'Failed') {
            fail(status.error ?? 'Unknown');
            return;
          }
          if (onProgress !== undefined) {
            onProgress(status);
          }
        } catch (error) {
          // Ignore frames that do not carry a store status.
        }
      });
      socket.on('error', (error: BusinessError): void => {
        fail(error.message);
      });
      socket.on('close', (): void => {
        fail('Connection closed');
      });
      socket.connect(url, { header: header })
        .catch((error: BusinessError) => {
          fail(error.message);
        });
    });
  }

  /** Builds the WebSocket URL of the core control API. */
  private websocketUrl(path: string): string {
    return `ws://${this.baseUrl.replace(/^https?:\/\//, '')}${path}`;
  }

  // ---- Network ----------------------------------------------------------

  async getInterface(): Promise<ClashNetworkInterface> {
    return this.requestJson<ClashNetworkInterface>(http.RequestMethod.GET, '/network/interface');
  }

  async patchInterface(value: ClashNetworkInterface): Promise<void> {
    await this.requestUnit(http.RequestMethod.PATCH, '/network/interface', JSON.stringify(value));
  }

  async getOutbound(): Promise<ClashNetworkOutbound> {
    return this.requestJson<ClashNetworkOutbound>(http.RequestMethod.GET, '/network/outbound');
  }

  async patchOutbound(value: ClashNetworkOutbound): Promise<void> {
    await this.requestUnit(http.RequestMethod.PATCH, '/network/outbound', JSON.stringify(value));
  }

  async getResolver(): Promise<ClashResolver> {
    return this.requestJson<ClashResolver>(http.RequestMethod.GET, '/network/resolver');
  }

  async patchResolver(value: ClashResolver): Promise<void> {
    await this.requestUnit(http.RequestMethod.PATCH, '/network/resolver', JSON.stringify(value));
  }

  async getFakeIP(): Promise<ClashFakeIP> {
    return this.requestJson<ClashFakeIP>(http.RequestMethod.GET, '/network/fakeip');
  }

  async patchFakeIP(value: ClashFakeIP): Promise<void> {
    await this.requestUnit(http.RequestMethod.PATCH, '/network/fakeip', JSON.stringify(value));
  }

  async getHosts(): Promise<ClashHosts> {
    return this.requestJson<ClashHosts>(http.RequestMethod.GET, '/network/hosts');
  }

  async patchHosts(value: ClashHosts): Promise<void> {
    await this.requestUnit(http.RequestMethod.PATCH, '/network/hosts', JSON.stringify(value));
  }

  // ---- Statistics -------------------------------------------------------

  async resetStatistics(): Promise<void> {
    await this.requestUnit(http.RequestMethod.DELETE, '/connections/count');
    await this.requestUnit(http.RequestMethod.DELETE, '/bandwidth');
  }

  /**
   * Polls the streaming endpoints over plain HTTP.
   * The Android client uses WebSockets for these; polling keeps the same
   * payloads while working with cores that only expose the REST surface.
   */
  async pollTraffic(): Promise<ClashTransmitBytes> {
    return this.requestJson<ClashTransmitBytes>(http.RequestMethod.GET, '/traffic');
  }

  async pollBandwidth(): Promise<ClashTransmitBytes> {
    return this.requestJson<ClashTransmitBytes>(http.RequestMethod.GET, '/bandwidth');
  }

  async pollConnectionsCount(): Promise<ClashConnectionsCount> {
    return this.requestJson<ClashConnectionsCount>(http.RequestMethod.GET, '/connections/count');
  }
}
