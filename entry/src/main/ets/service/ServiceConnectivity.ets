import { ClashProxy } from '../model/ClashModels';
import { CoreApi } from './CoreApi';

/**
 * Reachability probe for the services a user actually cares about.
 *
 * The reference client's "Service Connectivity" sheet asks the tunnel whether
 * a handful of popular hosts answer at all, which is a different question from
 * the proxy list: it exercises DNS, the rule set and the chosen node end to
 * end. The measurement has to happen inside the core, because this
 * application is deliberately excluded from its own tunnel (see
 * `ClashVpnAbility`, where the bundle blocks itself to keep the kernel's
 * sockets out of the tun). An in-app HTTP client would therefore report the
 * direct network — in mainland China that means poisoned answers for most of
 * these hosts, which is exactly what an earlier version of this file did.
 *
 * `GET /proxies/{group}/delay?url=…` makes the kernel perform the request
 * through the group's selected node, so the number is the tunnel's round trip.
 * A host counts as reachable when the kernel reports a delay for any HTTP
 * status, because a friendly 403 from a CDN edge still proves the path works.
 */

/** Outcome of one probe, ordered so the sheet can map it to a colour. */
export enum ProbeStatus {
  PENDING = 0,
  TESTING = 1,
  REACHABLE = 2,
  TIMEOUT = 3,
  FAILED = 4
}

/** A host the sheet can test; `name` is a brand name and is not translated. */
export class ServiceTarget {
  readonly name: string;
  readonly url: string;
  /** The service's own favicon, stored in `media` so no network is needed. */
  readonly icon: Resource;

  constructor(name: string, url: string, icon: Resource) {
    this.name = name;
    this.url = url;
    this.icon = icon;
  }
}

/** One row of the sheet: the target plus the result of the last probe. */
export class ServiceProbe {
  readonly name: string;
  readonly url: string;
  readonly icon: Resource;
  status: ProbeStatus = ProbeStatus.PENDING;
  latency: number = 0;
  detail: string = '';

  constructor(target: ServiceTarget) {
    this.name = target.name;
    this.url = target.url;
    this.icon = target.icon;
  }
}

/** The same thirteen hosts and URLs the reference sheet lists. */
export const SERVICE_TARGETS: ServiceTarget[] = [
  new ServiceTarget('Google', 'https://www.google.com/generate_204', $r('app.media.svc_google')),
  new ServiceTarget('GitHub', 'https://github.com/', $r('app.media.svc_github')),
  new ServiceTarget('YouTube', 'https://www.youtube.com/', $r('app.media.svc_youtube')),
  new ServiceTarget('ChatGPT', 'https://chatgpt.com/', $r('app.media.svc_chatgpt')),
  new ServiceTarget('Claude', 'https://claude.ai/', $r('app.media.svc_claude')),
  new ServiceTarget('Gemini', 'https://gemini.google.com/', $r('app.media.svc_gemini')),
  new ServiceTarget('Netflix', 'https://www.netflix.com/title/81280792', $r('app.media.svc_netflix')),
  new ServiceTarget('Disney+', 'https://www.disneyplus.com/', $r('app.media.svc_disney')),
  new ServiceTarget('Prime Video', 'https://www.primevideo.com/', $r('app.media.svc_prime')),
  new ServiceTarget('Spotify', 'https://open.spotify.com/', $r('app.media.svc_spotify')),
  new ServiceTarget('TikTok', 'https://www.tiktok.com/', $r('app.media.svc_tiktok')),
  new ServiceTarget('Discord', 'https://discord.com/', $r('app.media.svc_discord')),
  new ServiceTarget('Bilibili', 'https://www.bilibili.com/', $r('app.media.svc_bilibili'))
];

/** Result of a single probe, without the target it belongs to. */
export interface ProbeOutcome {
  status: ProbeStatus;
  latency: number;
  detail: string;
}

export class ServiceProber {
  /** Upper bound asked of the kernel for each host. */
  static readonly TIMEOUT_MS: number = 8000;

  /**
   * Picks the group the checks run through: the first user selector in the
   * profile's own order, which is the group most rules point at. GLOBAL is
   * only used when the profile defines no selector of its own.
   */
  static chooseGroup(groups: ClashProxy[]): string {
    const selectors: string[] = [];
    const automatic: string[] = [];
    for (const group of groups) {
      if (group.type === 'Selector' && group.name !== 'GLOBAL') {
        selectors.push(group.name);
      } else if (group.type === 'URLTest' || group.type === 'Fallback' ||
        group.type === 'LoadBalance') {
        automatic.push(group.name);
      }
    }
    if (selectors.length > 0) {
      return selectors[0];
    }
    if (automatic.length > 0) {
      return automatic[0];
    }
    for (const group of groups) {
      if (group.type === 'Selector') {
        return group.name;
      }
    }
    return '';
  }

  /** Asks the kernel to fetch one URL through `group`. */
  static async probe(api: CoreApi, group: string, url: string): Promise<ProbeOutcome> {
    if (group.length === 0) {
      const missing: ProbeOutcome = {
        status: ProbeStatus.FAILED,
        latency: 0,
        detail: 'No proxy group'
      };
      return missing;
    }
    const started: number = Date.now();
    try {
      const delay: number = await api.probeDelayThrough(group, url, ServiceProber.TIMEOUT_MS);
      const reached: ProbeOutcome = {
        status: ProbeStatus.REACHABLE,
        latency: delay,
        detail: ''
      };
      return reached;
    } catch (error) {
      const message: string = (error as Error).message ?? '';
      // The kernel answers a failed probe with either "Timeout" or a generic
      // "An error occurred in the delay test", so the elapsed time is what
      // separates a host that never answered from a proxy that refused.
      const elapsed: number = Date.now() - started;
      const outOfTime: boolean = message.indexOf('imeout') >= 0 ||
        message.indexOf('deadline') >= 0 ||
        elapsed >= ServiceProber.TIMEOUT_MS - 500;
      const failed: ProbeOutcome = {
        status: outOfTime ? ProbeStatus.TIMEOUT : ProbeStatus.FAILED,
        latency: 0,
        detail: message
      };
      return failed;
    }
  }
}
