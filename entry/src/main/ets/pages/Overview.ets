import { common } from '@kit.AbilityKit';
import { CoreService, CoreSnapshot } from '../service/CoreService';
import { Preferences, PreferenceKeys } from '../common/Preferences';
import {
  ClashListener, ClashMode, ClashProfile, ClashProvider, ClashExecutorStatusType
} from '../model/ClashModels';
import { Theme } from '../common/Theme';
import { Feedback } from '../common/Feedback';
import { CoreErrors } from '../service/CoreErrors';
import { BugReporter } from '../service/BugReporter';
import { EmptyState, LabelValueRow } from '../components/Common';
import { ServiceConnectivitySheet } from '../components/ServiceConnectivitySheet';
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
  @State private showServices: boolean = false;
  @State private updatingProviders: string[] = [];
  @State private activeProfileName: string = '';
  /** The profile the user selected, which is not always the one running. */
  @State private activeProfileId: string = '';
  @State private busy: boolean = false;
  /** Why the last connect attempt never produced a running tunnel. */
  @State private startupError: string = '';

  private core: CoreService = CoreService.get();
  private lastProfileId: string = '';

  /**
   * Incremented by the shell whenever this page becomes the visible
   * destination, so a profile imported on another tab is picked up here.
   */
  @Prop @Watch('onVisibleAgain') visibleTick: number = 0;

  /** One sample per poll (once a second), newest last, capped at a minute. */
  @State private upTrend: number[] = [];
  @State private downTrend: number[] = [];
  private trendSettings: RenderingContextSettings = new RenderingContextSettings(true);
  private trendContext: CanvasRenderingContext2D = new CanvasRenderingContext2D(this.trendSettings);
  private trendReady: boolean = false;
  private upColor: number = 0;
  private downColor: number = 0;

  /** Resolves the two line colours once; the canvas cannot take resources. */
  private resolveTrendColors(): void {
    try {
      const context = this.getUIContext().getHostContext();
      if (context === undefined || context === null) {
        return;
      }
      this.upColor = context.resourceManager.getColorSync($r('app.color.primary').id);
      this.downColor = context.resourceManager.getColorSync($r('app.color.secondary').id);
    } catch (error) {
      // Without the colours the chart stays invisible but the numbers stay.
    }
  }

  private pushTrendSample(up: number, down: number): void {
    const upNext: number[] = this.upTrend.slice();
    upNext.push(up > 0 ? up : 0);
    if (upNext.length > 60) {
      upNext.shift();
    }
    this.upTrend = upNext;
    const downNext: number[] = this.downTrend.slice();
    downNext.push(down > 0 ? down : 0);
    if (downNext.length > 60) {
      downNext.shift();
    }
    this.downTrend = downNext;
    this.drawTrend();
  }

  /** Redraws both lines against a shared scale, so they stay comparable. */
  private drawTrend(): void {
    if (!this.trendReady) {
      return;
    }
    const width = this.trendContext.width;
    const height = this.trendContext.height;
    this.trendContext.clearRect(0, 0, width, height);
    let peak = 0;
    for (const value of this.upTrend) {
      peak = Math.max(peak, value);
    }
    for (const value of this.downTrend) {
      peak = Math.max(peak, value);
    }
    // A quiet tunnel should draw a flat line, not divide by zero.
    peak = Math.max(peak, 1024);
    this.trendContext.lineWidth = 2;
    this.trendContext.lineJoin = 'round';
    this.strokeTrend(this.upTrend, peak, width, height, this.upColor);
    this.strokeTrend(this.downTrend, peak, width, height, this.downColor);
  }

  private strokeTrend(samples: number[], peak: number, width: number, height: number,
    color: number): void {
    if (samples.length < 2) {
      return;
    }
    const step = width / 59;
    const right = width;
    this.trendContext.strokeStyle = color;
    this.trendContext.beginPath();
    for (let index = 0; index < samples.length; index++) {
      // Anchor at the right edge so a fresh sample appears at "now".
      const x = right - (samples.length - 1 - index) * step;
      const y = height - (samples[index] / peak) * (height - 4) - 2;
      if (index === 0) {
        this.trendContext.moveTo(x, y);
      } else {
        this.trendContext.lineTo(x, y);
      }
    }
    this.trendContext.stroke();
  }

  aboutToAppear(): void {
    this.core.onSnapshot((next: CoreSnapshot) => {
      this.snapshot = next;
      this.pushTrendSample(next.traffic.up, next.traffic.down);
      this.syncProfileName();
    });
    this.resolveTrendColors();
    this.core.onRunningChanged((next: boolean) => {
      this.running = next;
    });
    this.running = this.core.isRunning;
    this.reload();
  }

  onVisibleAgain(): void {
    this.reload();
  }

  /** Re-reads every value the page renders from the control surface. */
  private reload(): void {
    this.core.refresh().catch((error: Error) => {
      console.warn(`Overview refresh failed: ${error.message}`);
    });
    this.snapshot = this.core.snapshot;
    this.loadProviders();
    this.syncProfileName();
    this.syncActiveProfile();
  }

  /** Reads the profile the user selected, to tell it apart from the loaded one. */
  private async syncActiveProfile(): Promise<void> {
    this.activeProfileId = await Preferences.get().getString(PreferenceKeys.ACTIVE_PROFILE, '');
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
    if (this.busy) {
      // Booting the kernel is a state of its own in the reference client, and
      // saying "loading" hides whether the tunnel is coming up or going down.
      return this.running
        ? $r('app.string.i18n_overview_status_types_loading')
        : $r('app.string.i18n_startup_core_status_initializing');
    }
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
    if (this.busy) {
      return $r('app.string.i18n_overview_status_descriptions_loading');
    }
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
    return !this.busy && this.statusType() === ClashExecutorStatusType.IDLE;
  }

  /** A profile was edited on disk, or another profile became active. */
  private showsChanges(): boolean {
    if (!this.running) {
      return false;
    }
    if (this.snapshot.status.hasChanges === true) {
      return true;
    }
    const loaded = this.snapshot.status.profileId ?? '';
    return loaded.length > 0 && this.activeProfileId.length > 0 && loaded !== this.activeProfileId;
  }

  /** The kernel reported a fatal state instead of running. */
  private showsError(): boolean {
    return !this.busy && this.statusType() === ClashExecutorStatusType.ERROR;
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

  /**
   * Only the two listeners the tunnel owns are switched from here. The rest are
   * a read-out of the kernel's own configuration, and a switch that does nothing
   * reads as broken, so each of those rows says where the setting lives.
   */
  /**
   * The listeners the kernel can really switch: the two the tunnel owns - they
   * are the connect button - plus the mixed port and the DNS socket, which the
   * kernel binds and unbinds on request while it runs. Everything else has no
   * equivalent on this platform.
   */
  private listenerSwitchable(type: string): boolean {
    if (type === 'VPN' || type === 'TUN') {
      return true;
    }
    return (type === 'DNS' || type === 'HTTPSocks5') && this.running;
  }

  /** Whether the row explains why it cannot be switched. */
  private listenerNoteable(type: string): boolean {
    return type === 'SystemProxy' || type === 'Redirect' || type === 'TransProxy'
      || type === 'ExternalController';
  }

  /** Why a row cannot be switched, shown in place of a switch that does nothing. */
  private listenerNote(type: string): ResourceStr {
    switch (type) {
      case 'SystemProxy':
        return $r('app.string.i18n_settings_inbounds_unavailable_system_proxy');
      case 'Redirect':
        return $r('app.string.i18n_settings_inbounds_unavailable_redirect');
      case 'TransProxy':
        return $r('app.string.i18n_settings_inbounds_unavailable_trans_proxy');
      default:
        return $r('app.string.i18n_settings_inbounds_unavailable_external_controller');
    }
  }

  /**
   * The row key carries every value the row shows.
   *
   * ForEach reuses a row whose key it has seen, so a key made of the listener
   * type alone freezes the switch at the value it was built with: the row never
   * moves when the tunnel connects, and a tap on it lands on a control that is
   * still reporting the old state.
   */
  private listenerKey(listener: ClashListener): string {
    const status = listener.status;
    let detail: string = '';
    if (status !== undefined && status !== null) {
      const users: string[] = status.users ?? [];
      detail = `${status.listenAt ?? ''}|${status.secret ?? ''}|${users.length}` +
        `|${status.dnsHijacked ? 1 : 0}|${status.routeInserted ? 1 : 0}` +
        `|${status.boosted ? 1 : 0}|${status.ipv6 ? 1 : 0}|${status.useHosts ? 1 : 0}` +
        `|${status.udp ? 1 : 0}`;
    }
    return `${listener.type}:${listener.enabled ? 1 : 0}:${detail}`;
  }

  private booleanText(value: boolean | undefined): ResourceStr {
    if (value === undefined) {
      return $r('app.string.i18n_overview_listeners_field_values_unsupported');
    }
    return value
      ? $r('app.string.i18n_overview_listeners_field_values_enabled')
      : $r('app.string.i18n_overview_listeners_field_values_disabled');
  }

  /**
   * Switching a listener is two different actions: the tunnel's own listeners
   * follow the connection, and the kernel's socket listeners - the mixed port
   * and the DNS server - are bound or unbound by the kernel itself.
   */
  private async toggleListener(type: string, enabled: boolean): Promise<void> {
    if (type === 'VPN' || type === 'TUN') {
      if (this.busy || enabled === this.core.isRunning) {
        return;
      }
      this.busy = true;
      try {
        if (enabled) {
          await this.core.start();
        } else {
          await this.core.stop();
        }
      } catch (error) {
        Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
      } finally {
        this.busy = false;
        this.snapshot = this.core.snapshot;
      }
      return;
    }
    try {
      await this.core.api.setListenerEnabled(type, enabled);
      await this.core.refresh();
    } catch (error) {
      const err = error as Error;
      Feedback.error(this.getUIContext(), I18n.format(
        $r('app.string.i18n_overview_errors_start_listener'),
        [type, CoreErrors.describe(err)]));
      // Re-read the listeners so the switch snaps back to the real state
      // instead of staying on after a rejected toggle.
      await this.core.refresh().catch((refreshError: Error) => {
        console.warn(`Overview refresh failed: ${refreshError.message}`);
      });
    }
  }

  private async setMode(mode: string): Promise<void> {
    // The kernel runs the script only when the active profile carries one, so a
    // profile without a `script:` block says why instead of switching to a mode
    // that would drop every connection.
    if (mode === ClashMode.SCRIPT && this.snapshot.general.script !== true) {
      Feedback.error(this.getUIContext(),
        I18n.text($r('app.string.i18n_overview_general_modes_script_unsupported')));
      return;
    }
    try {
      await this.core.setMode(mode);
    } catch (error) {
      Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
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
      Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
    } finally {
      this.updatingProviders = this.updatingProviders.filter((name: string) => name !== provider.name);
    }
  }

  private async clearStatistics(): Promise<void> {
    try {
      await this.core.api.resetStatistics();
      await this.core.refresh();
    } catch (error) {
      Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
    }
  }

  /**
   * Connects or disconnects the tunnel owned by the VPN extension ability.
   *
   * A failure is reported with the reason the kernel gave, because "nothing
   * happened" is the one outcome the user cannot debug.
   */
  private async toggleConnection(): Promise<void> {
    if (this.busy) {
      return;
    }
    this.busy = true;
    // A new attempt replaces whatever the previous one failed with, otherwise a
    // stale "start failed" card would outlive the tunnel it belongs to.
    this.startupError = '';
    try {
      if (this.core.isRunning) {
        await this.core.stop();
      } else {
        await this.core.start();
      }
    } catch (error) {
      // The tunnel never came up, so the page keeps the reason and offers a
      // retry: the reference client's startup page exists for exactly this.
      this.startupError = CoreErrors.describe(error as Error);
      Feedback.error(this.getUIContext(), this.startupError);
    } finally {
      this.busy = false;
    }
  }

  /**
   * Applies a profile that changed on disk. The kernel cannot swap its
   * configuration in place, so this rebuilds the tunnel.
   */
  private async reloadProfile(): Promise<void> {
    if (this.busy) {
      return;
    }
    this.busy = true;
    try {
      await this.core.restart();
      this.reload();
    } catch (error) {
      Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
    } finally {
      this.busy = false;
    }
  }

  private async createBugReport(): Promise<void> {
    try {
      const context = this.getUIContext().getHostContext();
      if (context === undefined) {
        return;
      }
      const uri = await BugReporter.create(context as common.Context);
      if (uri.length === 0) {
        return;
      }
      Feedback.info(this.getUIContext(),
        I18n.text($r('app.string.i18n_components_bug_report_create')));
    } catch (error) {
      Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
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
          // Decorative: the status title right beside it already says this.
          .accessibilityLevel('no')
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

      if (this.busy) {
        LoadingProgress()
          .width(28)
          .height(28)
          .color(Theme.ON_PRIMARY_CONTAINER)
          .accessibilityText($r('app.string.i18n_overview_status_types_loading'))
      } else {
        Button(this.running
          ? $r('app.string.i18n_overview_status_actions_disconnect')
          : $r('app.string.i18n_overview_status_actions_connect'))
          .height(36)
          .padding({ left: 18, right: 18 })
          .borderRadius(18)
          .fontSize(14)
          .fontColor(Theme.ON_PRIMARY)
          .backgroundColor(Theme.PRIMARY)
          .onClick(() => {
            this.toggleConnection();
          })
      }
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

  /**
   * The traffic card. Every cell is a component, not a builder: a builder takes
   * its arguments by value and keeps the first snapshot forever, which is why
   * the rates used to stay at zero while the kernel was relaying traffic.
   */
  @Builder
  TrafficCard() {
    Column({ space: 16 }) {
      Row({ space: 12 }) {
        TrafficCell({
          bytes: this.snapshot.traffic.directUp,
          up: true,
          label: $r('app.string.i18n_overview_traffic_direct')
        })
        TrafficCell({
          bytes: this.snapshot.traffic.directDown,
          up: false,
          label: $r('app.string.i18n_overview_traffic_direct')
        })
      }
      .width('100%')

      Row({ space: 12 }) {
        TrafficCell({
          bytes: this.snapshot.traffic.proxyUp,
          up: true,
          label: $r('app.string.i18n_overview_traffic_proxy')
        })
        TrafficCell({
          bytes: this.snapshot.traffic.proxyDown,
          up: false,
          label: $r('app.string.i18n_overview_traffic_proxy')
        })
      }
      .width('100%')

      this.TrafficTrend()
    }
    .width('100%')
    .padding(16)
    .borderRadius(12)
    .backgroundColor(Theme.SURFACE)
    .border({ width: 1, color: Theme.OUTLINE_VARIANT })
  }

  /**
   * Last minute of upload and download rate. Both lines share one scale so the
   * taller one is always the busier direction.
   */
  @Builder
  TrafficTrend() {
    Canvas(this.trendContext)
      .width('100%')
      .height(64)
      .accessibilityLevel('no')
      .onReady(() => {
        this.trendReady = true;
        this.drawTrend();
      })
  }

  @Builder
  GeneralCard() {
    Row({ space: 8 }) {
      ModeChip({
        mode: ClashMode.DIRECT,
        label: $r('app.string.i18n_overview_general_modes_direct'),
        current: this.snapshot.general.mode,
        onSelect: () => {
          this.setMode(ClashMode.DIRECT);
        }
      })
      ModeChip({
        mode: ClashMode.GLOBAL,
        label: $r('app.string.i18n_overview_general_modes_global'),
        current: this.snapshot.general.mode,
        onSelect: () => {
          this.setMode(ClashMode.GLOBAL);
        }
      })
      ModeChip({
        mode: ClashMode.RULE,
        label: $r('app.string.i18n_overview_general_modes_rule'),
        current: this.snapshot.general.mode,
        onSelect: () => {
          this.setMode(ClashMode.RULE);
        }
      })
      ModeChip({
        mode: ClashMode.SCRIPT,
        label: $r('app.string.i18n_overview_general_modes_script'),
        current: this.snapshot.general.mode,
        supported: this.snapshot.general.script === true,
        onSelect: () => {
          this.setMode(ClashMode.SCRIPT);
        }
      })
    }
    .width('100%')
    .justifyContent(FlexAlign.Center)
    .padding(16)
    .borderRadius(12)
    .backgroundColor(Theme.PRIMARY_CONTAINER)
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
              // The tunnel's own listeners follow the connection and the kernel
              // binds its socket listeners on request; the rest have nothing to
              // switch, so their row says why instead of pretending.
              .enabled(this.listenerSwitchable(listener.type))
              .onChange((next: boolean) => {
                this.toggleListener(listener.type, next);
              })
          }
          .width('100%')
          .alignItems(VerticalAlign.Center)

          if (this.listenerNoteable(listener.type)) {
            Text(this.listenerNote(listener.type))
              .fontSize(12)
              .fontColor(Theme.ON_SURFACE_VARIANT)
              .width('100%')
          }

          if (listener.status !== undefined && listener.status !== null) {
            this.ListenerStatusRows(listener)
          }
        }
        .width('100%')
        .padding(16)
        .borderRadius(12)
        .backgroundColor(Theme.PRIMARY_CONTAINER)
        .alignItems(HorizontalAlign.Start)
      }, (listener: ClashListener) => this.listenerKey(listener))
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
      StatRow({
        label: $r('app.string.i18n_overview_statistics_fields_connected'),
        value: `${this.snapshot.connections.now}`
      })
      StatRow({
        label: $r('app.string.i18n_overview_statistics_fields_relayed'),
        value: `${this.snapshot.connections.history}`
      })
      StatRow({
        label: $r('app.string.i18n_overview_statistics_fields_direct_uploaded'),
        value: formatSize(this.snapshot.bandwidth.directUp)
      })
      StatRow({
        label: $r('app.string.i18n_overview_statistics_fields_direct_downloaded'),
        value: formatSize(this.snapshot.bandwidth.directDown)
      })
      StatRow({
        label: $r('app.string.i18n_overview_statistics_fields_proxy_uploaded'),
        value: formatSize(this.snapshot.bandwidth.proxyUp)
      })
      StatRow({
        label: $r('app.string.i18n_overview_statistics_fields_proxy_downloaded'),
        value: formatSize(this.snapshot.bandwidth.proxyDown)
      })
    }
    .width('100%')
    .padding(16)
    .borderRadius(12)
    .backgroundColor(Theme.STATISTICS_CARD)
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

      Button($r('app.string.i18n_overview_statistics_actions_test_services'))
        .width('100%')
        .height(40)
        .borderRadius(20)
        .fontSize(14)
        .fontColor(Theme.ON_PRIMARY)
        .backgroundColor(Theme.PRIMARY)
        .onClick(() => {
          this.showServices = true;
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
    .bindSheet($$this.showServices, this.ServicesDialog(), {
      height: '85%',
      showClose: true,
      title: { title: $r('app.string.i18n_connectivity_title') }
    })
  }

  @Builder
  ServicesDialog() {
    ServiceConnectivitySheet()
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
                    .width(44)
                    .height(44)
                    .accessibilityText($r('app.string.i18n_overview_statistics_providers_update'))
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

  /**
   * The tunnel was asked for and never appeared. The reference client shows a
   * startup page with the reason and a retry; here the same information sits
   * next to the status card, because the rest of the page still describes the
   * idle core the user is about to replace.
   */
  @Builder
  StartupCard() {
    Column({ space: 8 }) {
      Row({ space: 8 }) {
        Text($r('app.string.i18n_startup_core_status_start_failed'))
          .fontSize(14)
          .fontWeight(FontWeight.Medium)
          .fontColor(Theme.ON_SECONDARY)
          .layoutWeight(1)
        Button($r('app.string.i18n_overview_status_actions_connect'))
          .height(32)
          .padding({ left: 16, right: 16 })
          .borderRadius(16)
          .fontSize(13)
          .fontColor(Theme.ON_PRIMARY)
          .backgroundColor(Theme.PRIMARY)
          .onClick(() => {
            this.toggleConnection();
          })
      }
      .width('100%')
      .alignItems(VerticalAlign.Center)

      Text(I18n.format($r('app.string.i18n_startup_core_status_message'), [this.startupError]))
        .fontSize(13)
        .fontColor(Theme.ON_SECONDARY)
        .width('100%')

      Button($r('app.string.i18n_startup_core_status_open_bug_report'))
        .height(32)
        .padding({ left: 16, right: 16 })
        .borderRadius(16)
        .fontSize(13)
        .fontColor(Theme.ON_SECONDARY)
        .backgroundColor(Theme.SURFACE)
        .onClick(() => {
          this.createBugReport();
        })
    }
    .width('100%')
    .alignItems(HorizontalAlign.Start)
    .padding({ left: 12, right: 12, top: 10, bottom: 10 })
    .borderRadius(8)
    .backgroundColor(Theme.NOTICE_BAR)
  }

  /**
   * A failed connect attempt is over, so its reason only stands while nothing
   * else is in flight and no tunnel exists.
   */
  private showsStartupError(): boolean {
    return this.startupError.length > 0 && !this.busy && !this.running;
  }

  /**
   * The profile on disk no longer matches what the core loaded. The reference
   * client surfaces this as "changes waiting" with a reload action.
   */
  @Builder
  ChangesCard() {
    Row({ space: 12 }) {
      Text($r('app.string.i18n_overview_status_descriptions_changes'))
        .fontSize(13)
        .fontColor(Theme.ON_SECONDARY)
        .layoutWeight(1)
      Button($r('app.string.i18n_overview_status_actions_reload'))
        .height(32)
        .padding({ left: 16, right: 16 })
        .borderRadius(16)
        .fontSize(13)
        .fontColor(Theme.ON_PRIMARY)
        .backgroundColor(Theme.PRIMARY)
        .enabled(!this.busy)
        .onClick(() => {
          this.reloadProfile();
        })
    }
    .width('100%')
    .alignItems(VerticalAlign.Center)
    .padding({ left: 12, right: 12, top: 8, bottom: 8 })
    .borderRadius(8)
    .backgroundColor(Theme.NOTICE_BAR)
  }

  /**
   * The core died or rejected its configuration. The reason is shown verbatim
   * and the bug report entry turns it into something the user can send.
   */
  @Builder
  ErrorCard() {
    Column({ space: 8 }) {
      Text(this.snapshot.status.error ?? '')
        .fontSize(13)
        .fontColor(Theme.ON_SECONDARY)
        .width('100%')
      Row({ space: 8 }) {
        // A dead executor can simply be started again, so the reference
        // client's "reset" action is offered next to the report entry.
        Button($r('app.string.i18n_overview_status_actions_connect'))
          .height(32)
          .padding({ left: 16, right: 16 })
          .borderRadius(16)
          .fontSize(13)
          .fontColor(Theme.ON_PRIMARY)
          .backgroundColor(Theme.PRIMARY)
          .enabled(!this.busy)
          .onClick(() => {
            this.toggleConnection();
          })
        Button($r('app.string.i18n_startup_core_status_open_bug_report'))
          .height(32)
          .padding({ left: 16, right: 16 })
          .borderRadius(16)
          .fontSize(13)
          .fontColor(Theme.ON_SECONDARY)
          .backgroundColor(Theme.SURFACE)
          .onClick(() => {
            this.createBugReport();
          })
      }
    }
    .width('100%')
    .alignItems(HorizontalAlign.Start)
    .padding({ left: 12, right: 12, top: 10, bottom: 10 })
    .borderRadius(8)
    .backgroundColor(Theme.NOTICE_BAR)
  }

  build() {
    Scroll() {
      Column({ space: 10 }) {
        this.Banner()
        this.StatusCard()
        if (this.showsStartupError()) {
          this.StartupCard()
        }
        if (this.showsChanges()) {
          this.ChangesCard()
        }
        if (this.showsError()) {
          this.ErrorCard()
        }
        this.TipsCard()
        this.TrafficCard()
        this.GeneralCard()
        this.ListenersCard()
        this.StatisticsCard()
        this.ActionsCard()
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 8, bottom: 96 })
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

/** Splits a formatted speed into the numeric part. */
function trafficNumber(bytes: number): string {
  const text: string = formatSize(bytes, true);
  const index: number = text.indexOf(' ');
  return index > 0 ? text.substring(0, index) : text;
}

/** The unit of a formatted speed, e.g. "KiB/s". */
function trafficUnit(bytes: number): string {
  const text: string = formatSize(bytes, true);
  const index: number = text.indexOf(' ');
  return index > 0 ? text.substring(index + 1) : '';
}

/**
 * One traffic cell. A component instead of a builder: a builder receives its
 * arguments by value and never re-renders when a later snapshot arrives, which
 * is what kept the rates at zero while the kernel was relaying traffic.
 */
@Component
struct TrafficCell {
  @Prop bytes: number = 0;
  @Prop up: boolean = true;
  @Prop label: ResourceStr = '';

  build() {
    Column({ space: 4 }) {
      Row({ space: 4 }) {
        if (this.up) {
          SymbolGlyph($r('sys.symbol.arrow_up'))
            .fontSize(16)
            .fontColor([Theme.TRAFFIC_LABEL])
            .accessibilityLevel('no')
        } else {
          SymbolGlyph($r('sys.symbol.arrow_down'))
            .fontSize(16)
            .fontColor([Theme.TRAFFIC_LABEL])
            .accessibilityLevel('no')
        }
        Text(this.label)
          .fontSize(14)
          .fontColor(Theme.TRAFFIC_LABEL)
      }
      .alignItems(VerticalAlign.Center)

      Text() {
        Span(trafficNumber(this.bytes))
          .fontSize(20)
          .fontColor(Theme.ON_SURFACE)
        Span(` ${trafficUnit(this.bytes)}`)
          .fontSize(14)
          .fontColor(Theme.ON_SURFACE_VARIANT)
      }
    }
    .alignItems(HorizontalAlign.Start)
    .layoutWeight(1)
  }
}

/** A single statistic line: the label on the left, the value on the right. */
@Component
struct StatRow {
  @Prop label: ResourceStr = '';
  @Prop value: string = '';

  build() {
    Row() {
      Text(this.label)
        .fontSize(14)
        .fontColor(Theme.PRIMARY)
      Blank()
      Text(this.value)
        .fontSize(14)
        .fontColor(Theme.ON_SURFACE)
    }
    .width('100%')
  }
}

/**
 * One routing-mode chip. Same reason as TrafficCell: the highlighted mode has to
 * follow the live snapshot, so it takes the current mode as a prop.
 */
@Component
struct ModeChip {
  @Prop mode: string = '';
  @Prop label: ResourceStr = '';
  @Prop current: string = '';
  @Prop supported: boolean = true;
  onSelect: () => void = () => {};

  build() {
    Text(this.label)
      .fontSize(14)
      .fontColor(this.current === this.mode ? Theme.ON_PRIMARY : Theme.ON_PRIMARY_CONTAINER)
      .textAlign(TextAlign.Center)
      .layoutWeight(1)
      .padding({ left: 8, right: 8, top: 8, bottom: 8 })
      .borderRadius(8)
      .backgroundColor(this.current === this.mode ? Theme.PRIMARY : Color.Transparent)
      // A mode the kernel cannot enter stays visible for parity with the
      // reference client, but reads as unavailable instead of looking live.
      .opacity(this.supported ? 1 : 0.4)
      .onClick(() => {
        this.onSelect();
      })
  }
}
