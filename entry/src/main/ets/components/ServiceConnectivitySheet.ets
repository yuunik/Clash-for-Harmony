import { Theme } from '../common/Theme';
import { I18n } from '../common/I18n';
import { CoreService } from '../service/CoreService';
import { ClashProxy } from '../model/ClashModels';
import {
  ProbeOutcome, ProbeStatus, ServiceProbe, ServiceProber, ServiceTarget, SERVICE_TARGETS
} from '../service/ServiceConnectivity';

/**
 * "Service Connectivity" sheet.
 *
 * Mirrors the reference sheet: one row per popular service with its URL, a
 * "Test all" action in the header and a per-row verdict. Every probe is run by
 * the kernel through the tunnel, so the sheet names the group it used — a
 * result is only meaningful together with the node that produced it.
 */
@Component
export struct ServiceConnectivitySheet {
  @State private probes: ServiceProbe[] = [];
  @State private testing: boolean = false;
  @State private tunnelRunning: boolean = false;
  /** The group the checks run through, resolved when the sheet opens. */
  @State private via: string = '';
  /** Bumped whenever a new run starts, so stale results are dropped. */
  private generation: number = 0;
  private core: CoreService = CoreService.get();

  aboutToAppear(): void {
    const rows: ServiceProbe[] = [];
    for (const target of SERVICE_TARGETS) {
      rows.push(new ServiceProbe(target));
    }
    this.probes = rows;
    this.tunnelRunning = this.core.isRunning;
    this.resolveGroup();
  }

  /** Reads the group the checks will use; empty when nothing is loaded. */
  private async resolveGroup(): Promise<void> {
    if (!this.core.isRunning) {
      this.via = '';
      return;
    }
    try {
      const groups: ClashProxy[] = await this.core.getProxies();
      this.via = ServiceProber.chooseGroup(groups);
    } catch (error) {
      this.via = '';
    }
  }

  /** Runs every probe, three at a time, updating each row as it lands. */
  private async testAll(): Promise<void> {
    if (this.testing) {
      return;
    }
    this.testing = true;
    this.tunnelRunning = this.core.isRunning;
    this.generation++;
    const generation: number = this.generation;
    await this.resolveGroup();
    this.resetRows();
    const window: number = 3;
    for (let start = 0; start < this.probes.length; start += window) {
      if (generation !== this.generation) {
        return;
      }
      const end: number = Math.min(start + window, this.probes.length);
      const batch: Promise<void>[] = [];
      for (let index = start; index < end; index++) {
        batch.push(this.probeAt(index, generation));
      }
      await Promise.all(batch);
    }
    if (generation === this.generation) {
      this.testing = false;
    }
  }

  private resetRows(): void {
    const rows: ServiceProbe[] = [];
    for (const probe of this.probes) {
      const row = new ServiceProbe(new ServiceTarget(probe.name, probe.url, probe.icon));
      row.status = ProbeStatus.TESTING;
      rows.push(row);
    }
    this.probes = rows;
  }

  private async probeAt(index: number, generation: number): Promise<void> {
    const probe: ServiceProbe = this.probes[index];
    const outcome: ProbeOutcome = await ServiceProber.probe(this.core.api, this.via, probe.url);
    if (generation !== this.generation || index >= this.probes.length) {
      return;
    }
    const rows: ServiceProbe[] = this.probes.slice();
    const row = new ServiceProbe(new ServiceTarget(probe.name, probe.url, probe.icon));
    row.status = outcome.status;
    row.latency = outcome.latency;
    row.detail = outcome.detail;
    rows[index] = row;
    this.probes = rows;
  }

  private canTest(): boolean {
    return !this.testing && this.tunnelRunning && this.via.length > 0;
  }

  private statusColor(status: ProbeStatus): ResourceColor {
    if (status === ProbeStatus.REACHABLE) {
      return Theme.SUCCESS;
    }
    if (status === ProbeStatus.TIMEOUT || status === ProbeStatus.FAILED) {
      return Theme.ERROR;
    }
    if (status === ProbeStatus.TESTING) {
      return Theme.PRIMARY;
    }
    return Theme.OUTLINE;
  }

  private statusText(row: ServiceProbe): string {
    if (row.status === ProbeStatus.REACHABLE) {
      return I18n.format($r('app.string.i18n_connectivity_status_reachable'), [row.latency]);
    }
    if (row.status === ProbeStatus.TIMEOUT) {
      return I18n.text($r('app.string.i18n_connectivity_status_timeout'));
    }
    if (row.status === ProbeStatus.FAILED) {
      return I18n.text($r('app.string.i18n_connectivity_status_failed'));
    }
    if (row.status === ProbeStatus.TESTING) {
      return I18n.text($r('app.string.i18n_connectivity_status_testing'));
    }
    return I18n.text($r('app.string.i18n_connectivity_status_pending'));
  }

  @Builder
  HeaderSection() {
    Row({ space: 12 }) {
      Column({ space: 2 }) {
        Text(I18n.format($r('app.string.i18n_connectivity_services_count'), [this.probes.length]))
          .fontSize(14)
          .fontColor(Theme.ON_SURFACE_VARIANT)
        Text($r('app.string.i18n_connectivity_description'))
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
        if (this.via.length > 0) {
          Text(I18n.format($r('app.string.i18n_connectivity_via'), [this.via]))
            .fontSize(12)
            .fontColor(Theme.PRIMARY)
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Button($r('app.string.i18n_connectivity_test_all'))
        .height(40)
        .padding({ left: 20, right: 20 })
        .borderRadius(20)
        .fontSize(14)
        .fontColor(Theme.ON_PRIMARY)
        .backgroundColor(Theme.PRIMARY)
        .enabled(this.canTest())
        .opacity(this.canTest() ? 1 : 0.6)
        .onClick(() => {
          this.testAll();
        })
    }
    .width('100%')
    .alignItems(VerticalAlign.Center)
    .padding({ top: 4, bottom: 8 })
  }

  @Builder
  TunnelNotice() {
    Text($r('app.string.i18n_connectivity_tunnel_required'))
      .fontSize(12)
      .fontColor(Theme.ON_SECONDARY)
      .width('100%')
      .padding({ left: 12, right: 12, top: 8, bottom: 8 })
      .borderRadius(8)
      .backgroundColor(Theme.NOTICE_BAR)
  }

  @Builder
  ServiceRow(row: ServiceProbe) {
    Row({ space: 12 }) {
      Image(row.icon)
        .width(28)
        .height(28)
        .objectFit(ImageFit.Contain)
        .draggable(false)
        .accessibilityLevel('no')
        .width(44)
        .height(44)
        .padding(8)
        .borderRadius(Theme.RADIUM_MEDIUM)
        .backgroundColor(Theme.ICON_PLATE)

      Column({ space: 2 }) {
        Text(row.name)
          .fontSize(16)
          .fontColor(Theme.ON_SURFACE)
          .maxLines(1)
        Text(row.url)
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
        if (row.status === ProbeStatus.FAILED && row.detail.length > 0) {
          Text(row.detail)
            .fontSize(11)
            .fontColor(Theme.ERROR)
            .maxLines(2)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Row({ space: 6 }) {
        Circle({ width: 8, height: 8 })
          .fill(this.statusColor(row.status))
        Text(this.statusText(row))
          .fontSize(14)
          .fontColor(this.statusColor(row.status))
      }
      .alignItems(VerticalAlign.Center)
    }
    .width('100%')
    .alignItems(VerticalAlign.Center)
    .padding({ left: 12, right: 12, top: 12, bottom: 12 })
    .borderRadius(Theme.RADIUM_LARGE)
    .backgroundColor(Theme.SURFACE_CONTAINER)
  }

  build() {
    Column({ space: 8 }) {
      this.HeaderSection()
      if (!this.tunnelRunning || this.via.length === 0) {
        this.TunnelNotice()
      }
      List({ space: 8 }) {
        ForEach(this.probes, (row: ServiceProbe) => {
          ListItem() {
            this.ServiceRow(row)
          }
        }, (row: ServiceProbe) => `${row.name}-${row.status}-${row.latency}`)
      }
      .width('100%')
      .layoutWeight(1)
      .scrollBar(BarState.Off)
    }
    .width('100%')
    .height('100%')
    .padding({ left: Theme.PAGE_PADDING, right: Theme.PAGE_PADDING, bottom: Theme.PAGE_PADDING })
  }
}
