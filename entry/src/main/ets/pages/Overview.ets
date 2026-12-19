import { CoreService, CoreSnapshot } from '../service/CoreService';
import {
  ClashListener, ClashMode, ClashProfile, ClashProvider, ClashExecutorStatusType
} from '../model/ClashModels';
import { Theme } from '../common/Theme';
import { EmptyState, LabelValueRow } from '../components/Common';
import { formatSize, formatDateTime } from '../common/Format';
import { I18n } from '../common/I18n';
import { APP_FULL_NAME } from '../common/Constants';

/**
 * Overview page, mirroring the Android `OverviewBody` layout:
 * banner -> status -> traffic -> general -> listeners -> statistics.
 */
@Component
export struct Overview {
  @State private snapshot: CoreSnapshot = CoreService.get().snapshot;
  @State private running: boolean = false;
  @State private providers: ClashProvider[] = [];
  @State private showProviders: boolean = false;
  @State private updatingProviders: string[] = [];
  @State private activeProfileName: string = '';

  private core: CoreService = CoreService.get();
  private lastProfileId: string = '';

  aboutToAppear(): void {
    this.core.onSnapshot((next: CoreSnapshot) => {
      this.snapshot = next;
      this.syncProfileName();
    });
    this.core.onRunningChanged((next: boolean) => {
      this.running = next;
    });
    this.running = this.core.isRunning;
    this.core.refresh().catch((error: Error) => {
      console.warn(`Overview refresh failed: ${error.message}`);
    });
    this.snapshot = this.core.snapshot;
    this.loadProviders();
    this.syncProfileName();
  }

  private async loadProviders(): Promise<void> {
    try {
      this.providers = await this.core.getProviders();
    } catch (error) {
      this.providers = [];
    }
  }

  /**
   * Resolves the name of the profile the core is currently running, which the
   * running status uses as its description.
   */
  private async syncProfileName(): Promise<void> {
    const profileId: string = this.snapshot.status.profileId ?? '';
    if (profileId === this.lastProfileId) {
      return;
    }
    this.lastProfileId = profileId;
    if (profileId.length === 0) {
      this.activeProfileName = '';
      return;
    }
    try {
      const profiles: ClashProfile[] = await this.core.getProfiles();
      for (const profile of profiles) {
        if (profile.id === profileId) {
          this.activeProfileName = profile.attributes.name;
          return;
        }
      }
      this.activeProfileName = '';
    } catch (error) {
      this.activeProfileName = '';
    }
  }

  private statusType(): string {
    return this.snapshot.status.type;
  }

  /**
   * The core reports the profile that is currently loaded. Without it the
   * client cannot forward any traffic, which is the "No Profile" state of the
   * reference client.
   */
  private hasProfile(): boolean {
    const profileId: string | null | undefined = this.snapshot.status.profileId;
    return profileId !== undefined && profileId !== null && profileId.length > 0;
  }

  private statusTitle(): ResourceStr {
    switch (this.statusType()) {
      case ClashExecutorStatusType.ERROR:
        return $r('app.string.i18n_overview_status_types_error');
      case ClashExecutorStatusType.LOADING:
        return $r('app.string.i18n_overview_status_types_loading');
      case ClashExecutorStatusType.IDLE:
        return this.hasProfile()
          ? $r('app.string.i18n_overview_status_types_idle')
          : $r('app.string.i18n_overview_status_types_no_profile');
      default:
        return $r('app.string.i18n_overview_status_types_running');
    }
  }

  private statusDescription(): ResourceStr {
    switch (this.statusType()) {
      case ClashExecutorStatusType.ERROR:
        return this.snapshot.status.error ?? '';
      case ClashExecutorStatusType.LOADING:
        return $r('app.string.i18n_overview_status_descriptions_loading');
      case ClashExecutorStatusType.IDLE:
        return this.hasProfile()
          ? $r('app.string.i18n_overview_status_descriptions_idle')
          : $r('app.string.i18n_overview_status_descriptions_no_profile');
      default:
        if (this.activeProfileName.length > 0) {
          return I18n.format($r('app.string.i18n_overview_status_descriptions_running'),
            [this.activeProfileName]);
        }
        return $r('app.string.i18n_overview_status_descriptions_running');
    }
  }

  /**
   * The hint shown under the status card. The reference client only shows a
   * hint while the core is idle, telling the user what to activate first.
   */
  private showTips(): boolean {
    return this.statusType() === ClashExecutorStatusType.IDLE;
  }

  private statusTips(): ResourceStr {
    return this.hasProfile()
      ? $r('app.string.i18n_overview_status_tips_idle')
      : $r('app.string.i18n_overview_status_tips_no_profile');
  }

  private modeLabel(mode: string): ResourceStr {
    switch (mode) {
      case ClashMode.DIRECT:
        return $r('app.string.i18n_overview_general_modes_direct');
      case ClashMode.GLOBAL:
        return $r('app.string.i18n_overview_general_modes_global');
      case ClashMode.SCRIPT:
        return $r('app.string.i18n_overview_general_modes_script');
      default:
        return $r('app.string.i18n_overview_general_modes_rule');
    }
  }

  private listenerTitle(type: string): ResourceStr {
    switch (type) {
      case 'VPN':
        return $r('app.string.i18n_overview_listeners_types_vpn');
      case 'SystemProxy':
        return $r('app.string.i18n_overview_listeners_types_system_proxy');
      case 'TUN':
        return $r('app.string.i18n_overview_listeners_types_tun');
      case 'DNS':
        return $r('app.string.i18n_overview_listeners_types_dns');
      case 'HTTPSocks5':
        return $r('app.string.i18n_overview_listeners_types_http_and_socks5');
      case 'Redirect':
        return $r('app.string.i18n_overview_listeners_types_redirect');
      case 'TransProxy':
        return $r('app.string.i18n_overview_listeners_types_transport_proxy');
      default:
        return $r('app.string.i18n_overview_listeners_types_external_controller');
    }
  }

  private booleanText(value: boolean | undefined): ResourceStr {
    if (value === undefined) {
      return $r('app.string.i18n_overview_listeners_field_values_unsupported');
    }
    return value
      ? $r('app.string.i18n_overview_listeners_field_values_enabled')
      : $r('app.string.i18n_overview_listeners_field_values_disabled');
  }

  /** Splits a formatted speed into the numeric part and the unit part. */
  private trafficNumber(bytes: number): string {
    const text: string = formatSize(bytes, true);
    const index: number = text.indexOf(' ');
    return index > 0 ? text.substring(0, index) : text;
  }

  /** The unit of a formatted speed, e.g. "KiB/s". */
  private trafficUnit(bytes: number): string {
    const text: string = formatSize(bytes, true);
    const index: number = text.indexOf(' ');
    return index > 0 ? text.substring(index + 1) : '';
  }

  private async toggleListener(type: string, enabled: boolean): Promise<void> {
    try {
      await this.core.api.setListenerEnabled(type, enabled);
      await this.core.refresh();
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({
        message: I18n.format($r('app.string.i18n_overview_errors_start_listener'),
          [type, err.message]),
        duration: 3000
      });
    }
  }

  private async setMode(mode: string): Promise<void> {
    try {
      await this.core.setMode(mode);
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({ message: err.message, duration: 3000 });
    }
  }

  private async updateProvider(provider: ClashProvider): Promise<void> {
    this.updatingProviders.push(provider.name);
    try {
      if (provider.type === 'Rule') {
        await this.core.api.updateRuleProvider(provider.name);
      } else {
        await this.core.api.updateProxyProvider(provider.name);
      }
      await this.loadProviders();
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({ message: err.message, duration: 3000 });
    } finally {
      this.updatingProviders = this.updatingProviders.filter((name: string) => name !== provider.name);
    }
  }

  private async clearStatistics(): Promise<void> {
    try {
      await this.core.api.resetStatistics();
      await this.core.refresh();
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({ message: err.message, duration: 3000 });
    }
  }

  @Builder
  Banner() {
    Row({ space: 14 }) {
      Image($r('app.media.app_icon_transparent'))
        .width(40)
        .height(40)
      Text(APP_FULL_NAME)
        .fontSize(22)
        .fontColor(Theme.PRIMARY)
    }
    .width('100%')
    .alignItems(VerticalAlign.Center)
  }

  @Builder
  StatusCard() {
    Row({ space: 12 }) {
      if (!this.hasProfile()) {
        SymbolGlyph($r('sys.symbol.questionmark_circle'))
          .fontSize(24)
          .fontColor([Theme.ON_PRIMARY_CONTAINER])
      }
      Column({ space: 4 }) {
        Text(this.statusTitle())
          .fontSize(18)
          .fontWeight(FontWeight.Medium)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
        Text(this.statusDescription())
          .fontSize(13)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)
    }
    .width('100%')
    .padding(16)
    .borderRadius(12)
    .backgroundColor(Theme.PRIMARY_CONTAINER)
  }

  @Builder
  TipsCard() {
    if (this.showTips()) {
      Text(this.statusTips())
        .fontSize(13)
        .fontColor(Theme.ON_SECONDARY)
        .width('100%')
        .padding({ left: 12, right: 12, top: 8, bottom: 8 })
        .borderRadius(8)
        .backgroundColor(Theme.NOTICE_BAR)
    }
  }

  @Builder
  TrafficCard() {
    Column({ space: 16 }) {
      Row({ space: 12 }) {
        this.TrafficCell(this.snapshot.traffic.directUp, true,
          $r('app.string.i18n_overview_traffic_direct'))
        this.TrafficCell(this.snapshot.traffic.directDown, false,
          $r('app.string.i18n_overview_traffic_direct'))
      }
      .width('100%')

      Row({ space: 12 }) {
        this.TrafficCell(this.snapshot.traffic.proxyUp, true,
          $r('app.string.i18n_overview_traffic_proxy'))
        this.TrafficCell(this.snapshot.traffic.proxyDown, false,
          $r('app.string.i18n_overview_traffic_proxy'))
      }
      .width('100%')
    }
    .width('100%')
    .padding(16)
    .borderRadius(12)
    .backgroundColor(Theme.SURFACE)
    .border({ width: 1, color: Theme.OUTLINE_VARIANT })
  }

  @Builder
  TrafficCell(bytes: number, up: boolean, label: ResourceStr) {
    Column({ space: 4 }) {
      Row({ space: 4 }) {
        if (up) {
          SymbolGlyph($r('sys.symbol.arrow_up'))
            .fontSize(16)
            .fontColor([Theme.TRAFFIC_LABEL])
        } else {
          SymbolGlyph($r('sys.symbol.arrow_down'))
            .fontSize(16)
            .fontColor([Theme.TRAFFIC_LABEL])
        }
        Text(label)
          .fontSize(14)
          .fontColor(Theme.TRAFFIC_LABEL)
      }
      .alignItems(VerticalAlign.Center)

      Text() {
        Span(this.trafficNumber(bytes))
          .fontSize(20)
          .fontColor(Theme.ON_SURFACE)
        Span(` ${this.trafficUnit(bytes)}`)
          .fontSize(14)
          .fontColor(Theme.ON_SURFACE_VARIANT)
      }
    }
    .alignItems(HorizontalAlign.Start)
    .layoutWeight(1)
  }

  @Builder
  GeneralCard() {
    Row({ space: 8 }) {
      this.ModeChip(ClashMode.DIRECT, $r('app.string.i18n_overview_general_modes_direct'))
      this.ModeChip(ClashMode.GLOBAL, $r('app.string.i18n_overview_general_modes_global'))
      this.ModeChip(ClashMode.RULE, $r('app.string.i18n_overview_general_modes_rule'))
      this.ModeChip(ClashMode.SCRIPT, $r('app.string.i18n_overview_general_modes_script'))
    }
    .width('100%')
    .justifyContent(FlexAlign.Center)
    .padding(16)
    .borderRadius(12)
    .backgroundColor(Theme.PRIMARY_CONTAINER)
  }

  @Builder
  ModeChip(mode: string, label: ResourceStr) {
    Text(label)
      .fontSize(14)
      .fontColor(this.snapshot.general.mode === mode ? Theme.ON_PRIMARY : Theme.ON_PRIMARY_CONTAINER)
      .textAlign(TextAlign.Center)
      .width('100%')
      .padding({ left: 8, right: 8, top: 8, bottom: 8 })
      .borderRadius(8)
      .backgroundColor(this.snapshot.general.mode === mode ? Theme.PRIMARY : Color.Transparent)
      .onClick(() => this.setMode(mode))
  }

  @Builder
  ListenersCard() {
    Column({ space: 8 }) {
      ForEach(this.snapshot.listeners, (listener: ClashListener) => {
        Column({ space: 6 }) {
          Row() {
            Text(this.listenerTitle(listener.type))
              .fontSize(15)
              .fontColor(Theme.ON_PRIMARY_CONTAINER)
              .layoutWeight(1)
            Toggle({ type: ToggleType.Switch, isOn: listener.enabled })
              .selectedColor(Theme.PRIMARY)
              .switchStyle({ unselectedColor: Theme.OUTLINE })
              .onChange((next: boolean) => {
                this.toggleListener(listener.type, next);
              })
          }
          .width('100%')
          .alignItems(VerticalAlign.Center)

          if (listener.status !== undefined && listener.status !== null) {
            this.ListenerStatusRows(listener)
          }
        }
        .width('100%')
        .padding(16)
        .borderRadius(12)
        .backgroundColor(Theme.PRIMARY_CONTAINER)
        .alignItems(HorizontalAlign.Start)
      }, (listener: ClashListener) => listener.type)
    }
    .width('100%')
  }

  @Builder
  ListenerStatusRows(listener: ClashListener) {
    Column({ space: 4 }) {
      if (listener.status!.type === 'VPN') {
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_dns_hijack'),
          value: this.booleanText(listener.status!.dnsHijacked)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_system_proxy'),
          value: this.booleanText(listener.status!.systemProxyListening)
        })
      } else if (listener.status!.type === 'SystemProxy') {
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_address'),
          value: listener.status!.listenAt ?? ''
        })
      } else if (listener.status!.type === 'TUN') {
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_auto_route'),
          value: this.booleanText(listener.status!.routeInserted)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_boost'),
          value: this.booleanText(listener.status!.boosted)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_dns_hijack'),
          value: this.booleanText(listener.status!.dnsHijacked)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_ipv6'),
          value: listener.status!.address ?? ''
        })
      } else if (listener.status!.type === 'DNS') {
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_listen_at'),
          value: listener.status!.listenAt ?? ''
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_ipv6'),
          value: this.booleanText(listener.status!.ipv6)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_hosts'),
          value: this.booleanText(listener.status!.useHosts)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_udp'),
          value: this.booleanText(listener.status!.useHosts)
        })
      } else if (listener.status!.type === 'HTTPSocks5') {
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_authenticate'),
          value: this.booleanText((listener.status!.users ?? []).length > 0)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_listen_at'),
          value: listener.status!.listenAt ?? ''
        })
      } else if (listener.status!.type === 'Redirect') {
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_listen_at'),
          value: listener.status!.listenAt ?? ''
        })
      } else if (listener.status!.type === 'TransProxy') {
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_udp'),
          value: this.booleanText(listener.status!.udp)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_listen_at'),
          value: listener.status!.listenAt ?? ''
        })
      } else if (listener.status!.type === 'ExternalController') {
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_secret'),
          value: listener.status!.secret ?? ''
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_listeners_fields_listen_at'),
          value: listener.status!.listenAt ?? ''
        })
      }
    }
    .width('100%')
    .alignItems(HorizontalAlign.Start)
  }

  @Builder
  StatisticsCard() {
    Column({ space: 12 }) {
      this.StatRow($r('app.string.i18n_overview_statistics_fields_connected'),
        `${this.snapshot.connections.now}`)
      this.StatRow($r('app.string.i18n_overview_statistics_fields_relayed'),
        `${this.snapshot.connections.history}`)
      this.StatRow($r('app.string.i18n_overview_statistics_fields_direct_uploaded'),
        formatSize(this.snapshot.bandwidth.directUp))
      this.StatRow($r('app.string.i18n_overview_statistics_fields_direct_downloaded'),
        formatSize(this.snapshot.bandwidth.directDown))
      this.StatRow($r('app.string.i18n_overview_statistics_fields_proxy_uploaded'),
        formatSize(this.snapshot.bandwidth.proxyUp))
      this.StatRow($r('app.string.i18n_overview_statistics_fields_proxy_downloaded'),
        formatSize(this.snapshot.bandwidth.proxyDown))
    }
    .width('100%')
    .padding(16)
    .borderRadius(12)
    .backgroundColor(Theme.STATISTICS_CARD)
  }

  /** A single statistic line: the label on the left, the value on the right. */
  @Builder
  StatRow(label: ResourceStr, value: string) {
    Row() {
      Text(label)
        .fontSize(14)
        .fontColor(Theme.PRIMARY)
      Blank()
      Text(value)
        .fontSize(14)
        .fontColor(Theme.ON_SURFACE)
    }
    .width('100%')
  }

  @Builder
  ActionsCard() {
    Column({ space: 8 }) {
      Button($r('app.string.i18n_overview_statistics_actions_manage_providers'))
        .width('100%')
        .height(40)
        .borderRadius(20)
        .fontSize(14)
        .fontColor(Theme.ON_PRIMARY)
        .backgroundColor(Theme.PRIMARY)
        .onClick(() => {
          this.showProviders = true;
          this.loadProviders();
        })

      Button($r('app.string.i18n_overview_statistics_actions_clear_statistics'))
        .width('100%')
        .height(40)
        .borderRadius(20)
        .fontSize(14)
        .fontColor(Theme.ON_PRIMARY)
        .backgroundColor(Theme.PRIMARY)
        .onClick(() => {
          this.clearStatistics();
        })
    }
    .width('100%')
    .alignItems(HorizontalAlign.Start)
  }

  @Builder
  ProvidersDialog() {
    Column({ space: 8 }) {
      if (this.providers.length === 0) {
        EmptyState({ message: $r('app.string.i18n_overview_statistics_providers_no_provider') })
      } else {
        List({ space: 4 }) {
          ForEach(this.providers, (provider: ClashProvider) => {
            ListItem() {
              Row() {
                Column({ space: 2 }) {
                  Text(provider.type)
                    .fontSize(13)
                    .fontColor(Theme.PRIMARY)
                  Text(provider.name)
                    .fontSize(15)
                    .fontColor(Theme.ON_SURFACE)
                  if (provider.updatedAt !== undefined && provider.updatedAt !== null) {
                    Text(I18n.format($r('app.string.i18n_overview_statistics_providers_updated_at'),
                      [formatDateTime(provider.updatedAt)]))
                      .fontSize(11)
                      .fontColor(Theme.ON_SURFACE_VARIANT)
                  }
                }
                .alignItems(HorizontalAlign.Start)
                .layoutWeight(1)

                if (this.updatingProviders.indexOf(provider.name) >= 0) {
                  LoadingProgress()
                    .width(24)
                    .height(24)
                    .color(Theme.PRIMARY)
                } else if (provider.vehicleType === 'HTTP') {
                  SymbolGlyph($r('sys.symbol.arrow_clockwise'))
                    .fontSize(24)
                    .fontColor([Theme.PRIMARY])
                    .onClick(() => {
                      this.updateProvider(provider);
                    })
                }
              }
              .width('100%')
              .padding(12)
            }
          })
        }
        .width('100%')
        .layoutWeight(1)
      }
    }
    .width('100%')
    .height('100%')
    .padding(16)
  }

  build() {
    Scroll() {
      Column({ space: 10 }) {
        this.Banner()
        this.StatusCard()
        this.TipsCard()
        this.TrafficCard()
        this.GeneralCard()
        this.ListenersCard()
        this.StatisticsCard()
        this.ActionsCard()
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 8, bottom: 24 })
    }
    .width('100%')
    .height('100%')
    .scrollBar(BarState.Off)
    .backgroundColor(Theme.SURFACE)
    .bindSheet($$this.showProviders, this.ProvidersDialog(), {
      height: '70%',
      showClose: true,
      title: { title: $r('app.string.i18n_overview_statistics_providers_title') }
    })
  }
}
