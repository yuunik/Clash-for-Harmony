import { common } from '@kit.AbilityKit';
import { CoreService, CoreSnapshot } from '../service/CoreService';
import {
  ClashListener, ClashMode, ClashProxy, ClashProvider, ClashProxyType, ClashExecutorStatusType
} from '../model/ClashModels';
import { Theme } from '../common/Theme';
import { BlockCard, EmptyState, LabelValueRow } from '../components/Common';
import { formatSize, formatDateTime } from '../common/Format';
import { I18n } from '../common/I18n';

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

  private core: CoreService = CoreService.get();

  aboutToAppear(): void {
    this.core.onSnapshot((next: CoreSnapshot) => {
      this.snapshot = next;
    });
    this.core.onRunningChanged((next: boolean) => {
      this.running = next;
    });
    this.running = this.core.isRunning;
    this.snapshot = this.core.snapshot;
    this.loadProviders();
  }

  private async loadProviders(): Promise<void> {
    try {
      this.providers = await this.core.getProviders();
    } catch (error) {
      this.providers = [];
    }
  }

  private statusType(): string {
    return this.snapshot.status.type;
  }

  private statusTitle(): ResourceStr {
    switch (this.statusType()) {
      case ClashExecutorStatusType.ERROR:
        return $r('app.string.i18n_overview_status_types_error');
      case ClashExecutorStatusType.LOADING:
        return $r('app.string.i18n_overview_status_types_loading');
      case ClashExecutorStatusType.IDLE:
        return $r('app.string.i18n_overview_status_types_idle');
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
        return $r('app.string.i18n_overview_status_descriptions_idle');
      default:
        return $r('app.string.i18n_overview_status_descriptions_running');
    }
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

  @Builder
  StatusCard() {
    BlockCard({ filled: true }) {
      Column({ space: 8 }) {
        Text(this.statusTitle())
          .fontSize(18)
          .fontWeight(FontWeight.Medium)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
        Text(this.statusDescription())
          .fontSize(13)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
          .width('100%')

        if (this.statusType() === ClashExecutorStatusType.IDLE) {
          Text($r('app.string.i18n_overview_status_tips_idle'))
            .fontSize(12)
            .fontColor(Theme.ON_PRIMARY_CONTAINER)
            .width('100%')
        }
      }
      .width('100%')
      .alignItems(HorizontalAlign.Start)
    }
  }

  @Builder
  TrafficCard() {
    BlockCard({ filled: false }) {
      Column({ space: 12 }) {
        this.TrafficLine(
          $r('app.string.i18n_overview_traffic_direct'),
          this.snapshot.traffic.directUp,
          this.snapshot.traffic.directDown
        )
        this.TrafficLine(
          $r('app.string.i18n_overview_traffic_proxy'),
          this.snapshot.traffic.proxyUp,
          this.snapshot.traffic.proxyDown
        )
      }
      .width('100%')
    }
  }

  @Builder
  TrafficLine(label: ResourceStr, up: number, down: number) {
    Column({ space: 4 }) {
      Row() {
        Image($r('app.media.ic_arrow_up'))
          .width(16)
          .height(16)
          .fillColor(Theme.PRIMARY)
        Text(label)
          .fontSize(12)
          .fontColor(Theme.PRIMARY)
          .margin({ left: 6 })
        Blank()
        Text(formatSize(up, true))
          .fontSize(15)
          .fontColor(Theme.ON_SURFACE)
      }
      .width('100%')

      Row() {
        Image($r('app.media.ic_arrow_down'))
          .width(16)
          .height(16)
          .fillColor(Theme.PRIMARY)
        Text(label)
          .fontSize(12)
          .fontColor(Theme.PRIMARY)
          .margin({ left: 6 })
        Blank()
        Text(formatSize(down, true))
          .fontSize(15)
          .fontColor(Theme.ON_SURFACE)
      }
      .width('100%')
    }
    .width('100%')
  }

  @Builder
  GeneralCard() {
    BlockCard({ filled: true }) {
      Column({ space: 10 }) {
        Text($r('app.string.i18n_overview_general_modes_direct'))
          .fontSize(14)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
          .width('100%')
          .padding(8)
          .borderRadius(Theme.RADIUM_SMALL)
          .backgroundColor(this.snapshot.general.mode === ClashMode.DIRECT
            ? Theme.PRIMARY : Theme.SURFACE_CONTAINER)
          .onClick(() => this.setMode(ClashMode.DIRECT))

        Text($r('app.string.i18n_overview_general_modes_global'))
          .fontSize(14)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
          .width('100%')
          .padding(8)
          .borderRadius(Theme.RADIUM_SMALL)
          .backgroundColor(this.snapshot.general.mode === ClashMode.GLOBAL
            ? Theme.PRIMARY : Theme.SURFACE_CONTAINER)
          .onClick(() => this.setMode(ClashMode.GLOBAL))

        Text($r('app.string.i18n_overview_general_modes_rule'))
          .fontSize(14)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
          .width('100%')
          .padding(8)
          .borderRadius(Theme.RADIUM_SMALL)
          .backgroundColor(this.snapshot.general.mode === ClashMode.RULE
            ? Theme.PRIMARY : Theme.SURFACE_CONTAINER)
          .onClick(() => this.setMode(ClashMode.RULE))

        Text($r('app.string.i18n_overview_general_modes_script'))
          .fontSize(14)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
          .width('100%')
          .padding(8)
          .borderRadius(Theme.RADIUM_SMALL)
          .backgroundColor(this.snapshot.general.mode === ClashMode.SCRIPT
            ? Theme.PRIMARY : Theme.SURFACE_CONTAINER)
          .onClick(() => this.setMode(ClashMode.SCRIPT))
      }
      .width('100%')
      .alignItems(HorizontalAlign.Start)
    }
  }

  @Builder
  ListenersCard() {
    if (this.snapshot.listeners.length > 0) {
      BlockCard({ filled: false }) {
        Column({ space: 12 }) {
          ForEach(this.snapshot.listeners, (listener: ClashListener, index: number) => {
            Column({ space: 6 }) {
              Row() {
                Text(this.listenerTitle(listener.type))
                  .fontSize(16)
                  .fontColor(Theme.ON_SURFACE)
                  .layoutWeight(1)
                Toggle({ type: ToggleType.Switch, isOn: listener.enabled })
                  .selectedColor(Theme.PRIMARY)
                  .onChange((next: boolean) => {
                    this.toggleListener(listener.type, next);
                  })
              }
              .width('100%')

              if (listener.status !== undefined && listener.status !== null) {
                this.ListenerStatusRows(listener)
              }
            }
            .width('100%')
            .alignItems(HorizontalAlign.Start)
          })
        }
        .width('100%')
      }
    }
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
    BlockCard({ filled: false }) {
      Column({ space: 6 }) {
        LabelValueRow({
          label: $r('app.string.i18n_overview_statistics_fields_connected'),
          value: `${this.snapshot.connections.now}`
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_statistics_fields_relayed'),
          value: `${this.snapshot.connections.history}`
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_statistics_fields_direct_uploaded'),
          value: formatSize(this.snapshot.bandwidth.directUp)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_statistics_fields_direct_downloaded'),
          value: formatSize(this.snapshot.bandwidth.directDown)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_statistics_fields_proxy_uploaded'),
          value: formatSize(this.snapshot.bandwidth.proxyUp)
        })
        LabelValueRow({
          label: $r('app.string.i18n_overview_statistics_fields_proxy_downloaded'),
          value: formatSize(this.snapshot.bandwidth.proxyDown)
        })

        Row({ space: 8 }) {
          Button($r('app.string.i18n_overview_statistics_actions_manage_providers'))
            .fontSize(13)
            .backgroundColor(Theme.PRIMARY)
            .layoutWeight(1)
            .onClick(() => {
              this.showProviders = true;
              this.loadProviders();
            })

          Button($r('app.string.i18n_overview_statistics_actions_clear_statistics'))
            .fontSize(13)
            .backgroundColor(Theme.SECONDARY)
            .layoutWeight(1)
            .onClick(() => {
              this.clearStatistics();
            })
        }
        .width('100%')
        .margin({ top: 8 })
      }
      .width('100%')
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
                  Image($r('app.media.ic_refresh'))
                    .width(24)
                    .height(24)
                    .fillColor(Theme.PRIMARY)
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
        // App banner
        Row({ space: 14 }) {
          Image($r('app.media.app_icon'))
            .width(42)
            .height(42)
            .borderRadius(8)
          Text($r('app.string.i18n_app_name'))
            .fontSize(22)
            .fontWeight(FontWeight.Medium)
            .fontColor(Theme.PRIMARY)
        }
        .width('100%')
        .padding({ left: 8, right: 8, top: 8, bottom: 4 })

        this.StatusCard()
        this.TrafficCard()
        this.GeneralCard()
        this.ListenersCard()
        this.StatisticsCard()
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
