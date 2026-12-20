import { bundleManager } from '@kit.AbilityKit';
import { APP_FULL_NAME } from '../common/Constants';
import { formatSize } from '../common/Format';
import { CoreService } from './CoreService';
import { CoreSnapshot } from './CoreService';

/**
 * The state a report needs, as plain text.
 *
 * It is deliberately short: a user pasting this into a chat is giving whoever
 * helps them the version, the tunnel state and the counters, which is what
 * every "it does not work" question starts with.
 */
export class Diagnostics {
  static build(): string {
    const lines: string[] = [];
    lines.push(`app: ${APP_FULL_NAME}`);
    lines.push(`version: ${Diagnostics.version()}`);
    const service = CoreService.get();
    const snapshot: CoreSnapshot = service.snapshot;
    lines.push(`core: ${service.isRunning ? 'running' : 'stopped'}`);
    lines.push(`status: ${snapshot.status.type}`);
    if (snapshot.status.error !== undefined && snapshot.status.error !== null &&
      snapshot.status.error.length > 0) {
      lines.push(`error: ${snapshot.status.error}`);
    }
    lines.push(`mode: ${snapshot.general.mode}`);
    lines.push(`profile: ${snapshot.status.profileId ?? '-'}`);
    lines.push(`traffic: up ${formatSize(snapshot.traffic.up)} down ${formatSize(snapshot.traffic.down)}`);
    lines.push(`connections: ${snapshot.connections.now} now, ${snapshot.connections.history} total`);
    lines.push(`time: ${new Date().toISOString()}`);
    return lines.join('\n');
  }

  private static version(): string {
    try {
      const info = bundleManager.getBundleInfoForSelfSync(bundleManager.BundleFlag.GET_BUNDLE_INFO_DEFAULT);
      return `${info.versionName} (${info.versionCode})`;
    } catch (error) {
      return 'unknown';
    }
  }
}
