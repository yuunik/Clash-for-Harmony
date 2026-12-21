import { CoreService } from '../service/CoreService';
import { CoreErrors } from '../service/CoreErrors';
import { I18n } from '../common/I18n';
import { Theme } from '../common/Theme';
import { Feedback } from '../common/Feedback';
import { Preferences, PreferenceKeys } from '../common/Preferences';
import { ThemeManager } from '../common/ThemeManager';
import { common } from '@kit.AbilityKit';
import { BugReporter } from '../service/BugReporter';
import { Diagnostics } from '../service/Diagnostics';
import { Clipboard } from '../service/Clipboard';
import {
  SelectorOption, SwitchPreference, SelectorPreference, TextFieldPreference,
  LinkPreference, UniqueListPreference, PairListPreference
} from '../components/PreferenceWidgets';
import { EmptyState } from '../components/Common';
import { PackagePicker } from '../components/PackagePicker';
import { CoreSecret } from '../service/CoreSecret';
import { HdsNavigation, HdsNavDestination } from '@kit.UIDesignKit';
import {
  ClashAccessControlConfig, ClashFakeIP, ClashHosts, ClashListenerConfig,
  ClashListenerType, ClashNetworkInterface,
  ClashNetworkOutbound, ClashProfileUpdater, ClashProfileUpdaterNotify,
  ClashProfilesConfig, ClashResolver, ClashResolverFallbackFilter
} from '../model/ClashModels';

/**
 * Settings page, mirroring the Android `SettingsBody`: a category list that
 * opens one of six category pages (Launching, App, Inbounds, Profiles,
 * Network, Help).
 *
 * Every editable value is mirrored into a flat `@State` field because ArkUI
 * does not observe nested mutations of observed objects, and every callback
 * of the reusable preference widgets is passed through the constructor.
 */
@Component
export struct Settings {
  @State private category: number = -1;
  @State private inboundType: string = '';
  /**
   * Route stack for the category pages.
   *
   * Categories are destinations of their own so they get the system back
   * gesture, the title bar material and its scroll effect for free, instead of
   * hand-rolling a header row inside the page.
   */
  private stack: NavPathStack = new NavPathStack();

  // ---- App ---------------------------------------------------------------
  @State private colorMode: number = 0;
  @State private autoStart: boolean = false;

  // ---- Profiles updater -------------------------------------------------
  @State private updaterWithTunnel: boolean = false;
  @State private updaterNotifySuccess: boolean = false;
  @State private updaterNotifyFailure: boolean = false;
  @State private updaterMaxRetryCount: string = '0';

  // ---- Network / outbound ------------------------------------------------
  @State private outboundIpv6: boolean = false;

  // ---- Network / resolver ------------------------------------------------
  @State private resolverPrimaryServers: string[] = [];
  @State private resolverFallbackServers: string[] = [];
  @State private resolverBootstrapServers: string[] = [];
  @State private resolverGeoip: boolean = false;
  @State private resolverGeoipCode: string = '';
  @State private resolverIpcidr: string[] = [];
  @State private resolverDomains: string[] = [];

  // ---- Network / fake ip -------------------------------------------------
  @State private fakeIpEnabled: boolean = false;
  @State private fakeIpRange: string = '';
  @State private fakeIpFilter: string[] = [];

  // ---- Network / interface -----------------------------------------------
  @State private ifaceAutoDetect: boolean = false;
  @State private ifaceName: string = '';

  // ---- Network / hosts ---------------------------------------------------
  @State private hostEntries: string[] = [];
  @State private showHosts: boolean = false;

  // ---- Inbounds ----------------------------------------------------------
  @State private inboundListenAt: string = '';
  @State private inboundListenAddr: string = '';
  @State private inboundSecret: string = '';
  @State private inboundAddress: string = '';
  @State private inboundAutoRoute: boolean = false;
  @State private inboundBoost: boolean = false;
  @State private inboundDnsHijack: boolean = false;
  @State private inboundIpv6: boolean = false;
  @State private inboundUseHosts: boolean = false;
  @State private inboundRouteMode: string = 'None';
  @State private inboundSystemProxyEnabled: boolean = false;
  @State private inboundSystemProxyExcludes: string[] = [];
  @State private inboundAccessControlMode: string = 'AllowAll';
  @State private inboundAccessControlPackages: string[] = [];
  @State private inboundUsers: string[] = [];
  @State private showPackagePicker: boolean = false;

  // ---- Help / tools ------------------------------------------------------
  @State private diagnostics: boolean = false;
  @State private showBugReportOptions: boolean = false;

  private core: CoreService = CoreService.get();
  private prefs: Preferences = Preferences.get();

  aboutToAppear(): void {
    this.load();
  }

  // ---- Loading -----------------------------------------------------------

  private async load(): Promise<void> {
    try {
      const mode = await this.prefs.getString(PreferenceKeys.COLOR_MODE, 'auto');
      this.colorMode = mode === 'light' ? 1 : (mode === 'dark' ? 2 : 0);
      this.autoStart = await this.prefs.getBoolean(PreferenceKeys.AUTO_START, false);
    } catch (error) {
      // Defaults are already applied.
    }
    await this.loadProfilesConfig();
    await this.loadNetwork();
    this.diagnostics = await this.prefs.getBoolean(PreferenceKeys.DIAGNOSTICS, false);
  }

  private async loadProfilesConfig(): Promise<void> {
    try {
      const config = await this.core.store.getProfilesConfig();
      const updater = config.updater;
      this.updaterWithTunnel = updater.withTunnel;
      this.updaterNotifySuccess = updater.notify.onSuccess;
      this.updaterNotifyFailure = updater.notify.onFailure;
      this.updaterMaxRetryCount = String(updater.maxRetryCount);
    } catch (error) {
      // Keep the defaults when the core is unreachable.
    }
  }

  private async loadNetwork(): Promise<void> {
    try {
      const outbound = await this.core.getOutbound();
      this.outboundIpv6 = outbound.ipv6;
    } catch (error) {
      this.outboundIpv6 = false;
    }
    try {
      const resolver = await this.core.getResolver();
      this.resolverPrimaryServers = resolver.primaryServers ?? [];
      this.resolverFallbackServers = resolver.fallbackServers ?? [];
      this.resolverBootstrapServers = resolver.bootstrapServers ?? [];
      this.resolverGeoip = resolver.fallbackFilter.geoip;
      this.resolverGeoipCode = resolver.fallbackFilter.geoipCode;
      this.resolverIpcidr = resolver.fallbackFilter.ipcidr ?? [];
      this.resolverDomains = resolver.fallbackFilter.domains ?? [];
    } catch (error) {
      // Keep the defaults when the core is unreachable.
    }
    try {
      const fakeIP = await this.core.getFakeIP();
      this.fakeIpEnabled = fakeIP.enabled;
      this.fakeIpRange = fakeIP.range;
      this.fakeIpFilter = fakeIP.filter ?? [];
    } catch (error) {
      // Keep the defaults when the core is unreachable.
    }
    try {
      const iface = await this.core.getInterface();
      this.ifaceAutoDetect = iface.autoDetect ?? false;
      this.ifaceName = iface.name;
    } catch (error) {
      // Keep the defaults when the core is unreachable.
    }
    try {
      const hosts = await this.core.getHosts();
      this.hostEntries = Settings.encodeHosts(hosts.hosts ?? {});
    } catch (error) {
      this.hostEntries = [];
    }
  }

  // ---- Helpers -----------------------------------------------------------

  private notifyError(message: string): void {
    Feedback.error(this.getUIContext(), message);
  }

  private notifySuccess(message: string): void {
    Feedback.info(this.getUIContext(), message);
  }

  private static encodeHosts(hosts: Record<string, string>): string[] {
    const result: string[] = [];
    for (const key of Object.keys(hosts)) {
      result.push(`${key}=${hosts[key]}`);
    }
    return result;
  }

  private static decodeHosts(entries: string[]): Record<string, string> {
    const result: Record<string, string> = {};
    for (const entry of entries) {
      const index = entry.indexOf('=');
      if (index <= 0) {
        continue;
      }
      result[entry.substring(0, index)] = entry.substring(index + 1);
    }
    return result;
  }

  // ---- Category list -----------------------------------------------------

  private categoryTitle(index: number): ResourceStr {
    switch (index) {
      case 0:
        return $r('app.string.i18n_settings_launching_name');
      case 1:
        return $r('app.string.i18n_settings_categories_items_app');
      case 2:
        return $r('app.string.i18n_settings_categories_items_inbounds');
      case 3:
        return $r('app.string.i18n_settings_categories_items_profiles');
      case 4:
        return $r('app.string.i18n_settings_categories_items_network');
      default:
        return $r('app.string.i18n_settings_categories_items_help');
    }
  }

  /**
   * Verified system symbol for a top level category. The inbounds category has
   * no matching semantic symbol in the registry, so it keeps its original
   * image resource (see `CategoryRow`).
   */
  private categorySymbol(index: number): Resource {
    switch (index) {
      case 1:
        return $r('sys.symbol.gearshape');
      case 3:
        return $r('sys.symbol.folder');
      case 4:
        return $r('sys.symbol.wifi');
      default:
        return $r('sys.symbol.questionmark_circle');
    }
  }

  /**
   * Launch mode summary card shown on top of the category list.
   *
   * The reference client shows the current launch mode with its description
   * and opens the launching page when the card is tapped.
   */
  @Builder
  LaunchModeCard() {
    Row({ space: 12 }) {
      SymbolGlyph($r('sys.symbol.hash'))
        .fontSize(24)
        .fontColor([Theme.PRIMARY])
        .accessibilityLevel('no')

      Column({ space: 2 }) {
        Text($r('app.string.i18n_settings_categories_launch_mode_basic_name'))
          .fontSize(18)
          .fontColor(Theme.PRIMARY)
        Text($r('app.string.i18n_settings_categories_launch_mode_basic_desc'))
          .fontSize(14)
          .fontColor(Theme.PRIMARY)
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)
    }
    .width('100%')
    .padding(16)
    .alignItems(VerticalAlign.Center)
    .margin({ bottom: 24 })
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(Theme.SURFACE)
    .border({ width: 1, color: Theme.OUTLINE_VARIANT })
    .onClick(() => {
      this.openCategory(0);
    })
  }

  /**
   * Top level category entry: an icon and its label, without any card
   * decoration, exactly like the reference client.
   */
  @Builder
  CategoryRow(index: number) {
    Row({ space: 12 }) {
      if (index === 2) {
        Image($r('app.media.ic_settings_inbounds'))
          .width(24)
          .height(24)
          .fillColor(Theme.PRIMARY)
          .accessibilityLevel('no')
      } else {
        SymbolGlyph(this.categorySymbol(index))
          .fontSize(24)
          .fontColor([Theme.PRIMARY])
          .accessibilityLevel('no')
      }
      Text(this.categoryTitle(index))
        .fontSize(18)
        .fontColor(Theme.PRIMARY)
    }
    .width('100%')
    .height(76)
    .padding({ left: 16 })
    .alignItems(VerticalAlign.Center)
    .onClick(() => {
      this.openCategory(index);
    })
  }

  /** Opens one category page as a navigation destination. */
  private openCategory(index: number): void {
    this.inboundType = '';
    this.category = index;
    this.stack.pushPathByName('category', `${index}`);
  }

  // ---- Launching ---------------------------------------------------------

  /**
   * A launch mode the platform cannot offer. Shown greyed with the shared
   * "Unsupported" label so the reference client's three modes stay traceable
   * instead of silently disappearing.
   */
  @Builder
  UnsupportedModeCard(name: ResourceStr, summary: ResourceStr) {
    Column({ space: 2 }) {
      Row() {
        Text(name)
          .fontSize(16)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .layoutWeight(1)

        Text($r('app.string.i18n_overview_listeners_field_values_unsupported'))
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 16, bottom: 4 })

      Text(summary)
        .fontSize(12)
        .fontColor(Theme.ON_SURFACE_VARIANT)
        .width('100%')
        .padding({ left: 16, right: 16, top: 0, bottom: 16 })
    }
    .width('100%')
    .backgroundColor(Theme.SURFACE)
  }

  @Builder
  LaunchingCategory() {
    Column({ space: 8 }) {
      Column({ space: 2 }) {
        Text($r('app.string.i18n_settings_launching_basic_mode_name'))
          .fontSize(16)
          .fontWeight(FontWeight.Medium)
          .fontColor(Theme.ON_SURFACE)
          .width('100%')
          .padding({ left: 16, right: 16, top: 16, bottom: 4 })
          .backgroundColor(Theme.SURFACE)

        Text($r('app.string.i18n_settings_launching_basic_mode_summary'))
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .width('100%')
          .padding({ left: 16, right: 16, top: 0, bottom: 8 })
          .backgroundColor(Theme.SURFACE)

        Text($r('app.string.i18n_settings_launching_basic_mode_features'))
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .width('100%')
          .padding({ left: 16, right: 16, top: 0, bottom: 16 })
          .backgroundColor(Theme.SURFACE)
      }
      .width('100%')

      this.UnsupportedModeCard(
        $r('app.string.i18n_settings_categories_launch_mode_run_as_name'),
        $r('app.string.i18n_settings_categories_launch_mode_run_as_desc'))

      this.UnsupportedModeCard(
        $r('app.string.i18n_settings_categories_launch_mode_shizuku_name'),
        $r('app.string.i18n_settings_categories_launch_mode_shizuku_desc'))
    }
    .width('100%')
  }

  // ---- App ---------------------------------------------------------------

  private colorModeOptions(): SelectorOption[] {
    return [
      {
        label: $r('app.string.i18n_settings_app_ui_ui_mode_auto_name'),
        summary: $r('app.string.i18n_settings_app_ui_ui_mode_auto_desc')
      },
      {
        label: $r('app.string.i18n_settings_app_ui_ui_mode_light_name'),
        summary: $r('app.string.i18n_settings_app_ui_ui_mode_light_desc')
      },
      {
        label: $r('app.string.i18n_settings_app_ui_ui_mode_dark_name'),
        summary: $r('app.string.i18n_settings_app_ui_ui_mode_dark_desc')
      }
    ];
  }

  /** Section label inside a category, matching the reference client's groups. */
  @Builder
  CategoryHeading(title: ResourceStr) {
    Text(title)
      .fontSize(12)
      .fontWeight(FontWeight.Medium)
      .fontColor(Theme.ON_SURFACE_VARIANT)
      .width('100%')
      .padding({ left: 16, right: 16, top: 8, bottom: 2 })
  }

  @Builder
  AppCategory() {
    Column({ space: 2 }) {
      this.CategoryHeading($r('app.string.i18n_settings_app_app_name'))

      SwitchPreference({
        title: $r('app.string.i18n_settings_app_app_auto_start_name'),
        summary: this.autoStart
          ? $r('app.string.i18n_settings_app_app_auto_start_summary_enabled')
          : $r('app.string.i18n_settings_app_app_auto_start_summary_disabled'),
        value: this.autoStart,
        isEnabled: false,
        onValueChange: (next: boolean) => {
          this.autoStart = next;
          this.prefs.putBoolean(PreferenceKeys.AUTO_START, next);
        }
      })

      this.CategoryHeading($r('app.string.i18n_settings_app_ui_name'))

      SelectorPreference({
        title: $r('app.string.i18n_settings_app_ui_ui_mode_name'),
        options: this.colorModeOptions(),
        selectedIndex: this.colorMode,
        onSelectedIndex: (index: number) => {
          this.colorMode = index;
          const value = index === 1 ? 'light' : (index === 2 ? 'dark' : 'auto');
          this.prefs.putString(PreferenceKeys.COLOR_MODE, value);
          ThemeManager.get().apply(value);
        }
      })
    }
    .width('100%')
  }

  // ---- Inbounds ----------------------------------------------------------

  private inboundTitle(type: string): ResourceStr {
    switch (type) {
      case ClashListenerType.VPN:
        return $r('app.string.i18n_settings_inbounds_vpn_name');
      case ClashListenerType.SYSTEM_PROXY:
        return $r('app.string.i18n_settings_inbounds_system_proxy_name');
      case ClashListenerType.TUN:
        return $r('app.string.i18n_settings_inbounds_tun_name');
      case ClashListenerType.DNS:
        return $r('app.string.i18n_settings_inbounds_dns_name');
      case ClashListenerType.HTTP_SOCKS5:
        return $r('app.string.i18n_settings_inbounds_http_and_socks5_name');
      case ClashListenerType.REDIRECT:
        return $r('app.string.i18n_settings_inbounds_redirect_name');
      case ClashListenerType.TRANS_PROXY:
        return $r('app.string.i18n_settings_inbounds_transproxy_name');
      default:
        return $r('app.string.i18n_settings_inbounds_external_controller_name');
    }
  }

  private async openInbound(type: string): Promise<void> {
    this.inboundType = type;
    this.resetInbound();
    try {
      const config = await this.core.getListenerConfig(type);
      this.applyInbound(type, config);
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format($r('app.string.i18n_settings_errors_set_listener_cfg'),
        [CoreErrors.describe(err)]));
    }
  }

  private resetInbound(): void {
    this.inboundListenAt = '';
    this.inboundListenAddr = '';
    this.inboundSecret = '';
    this.inboundAddress = '';
    this.inboundAutoRoute = false;
    this.inboundBoost = false;
    this.inboundDnsHijack = false;
    this.inboundIpv6 = false;
    this.inboundUseHosts = false;
    this.inboundRouteMode = 'None';
    this.inboundSystemProxyEnabled = false;
    this.inboundSystemProxyExcludes = [];
    this.inboundAccessControlMode = 'AllowAll';
    this.inboundAccessControlPackages = [];
    this.inboundUsers = [];
  }

  private applyInbound(type: string, config: ClashListenerConfig): void {
    this.inboundListenAt = config.listenAt ?? '';
    this.inboundListenAddr = config.listenAddr ?? '';
    this.inboundSecret = config.secret ?? '';
    this.inboundAddress = config.address ?? '';
    this.inboundAutoRoute = config.autoRoute ?? false;
    this.inboundBoost = config.boost ?? false;
    this.inboundDnsHijack = config.dnsHijack ?? false;
    this.inboundIpv6 = config.ipv6 ?? false;
    this.inboundUseHosts = config.useHosts ?? false;
    this.inboundRouteMode = config.routeMode ?? 'None';
    if (this.inboundRouteMode.length === 0) {
      this.inboundRouteMode = 'None';
    }
    const systemProxy = config.systemProxy;
    if (systemProxy !== undefined && systemProxy !== null) {
      this.inboundSystemProxyEnabled = systemProxy.enabled;
      this.inboundSystemProxyExcludes = systemProxy.excludes ?? [];
    }
    const accessControl = config.accessControl;
    if (accessControl !== undefined && accessControl !== null) {
      this.inboundAccessControlMode = accessControl.mode;
      if (this.inboundAccessControlMode.length === 0) {
        this.inboundAccessControlMode = 'AllowAll';
      }
      this.inboundAccessControlPackages = accessControl.packages ?? [];
    }
    const users = config.users;
    if (users !== undefined && users !== null) {
      for (const key of Object.keys(users)) {
        this.inboundUsers.push(`${key}:${users[key]}`);
      }
    }
    if (type === ClashListenerType.VPN) {
      this.inboundDnsHijack = config.dnsHijack ?? false;
    }
  }

  private async saveInbound(): Promise<void> {
    const type = this.inboundType;
    if (type.length === 0) {
      return;
    }
    const config = this.buildInboundConfig(type);
    try {
      // The service routes the VPN plan to the device store and the kernel-owned
      // listeners to the control surface, and refuses the ones this platform
      // cannot honour.
      await this.core.patchListenerConfig(type, config);
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format($r('app.string.i18n_settings_errors_set_listener_cfg'),
        [CoreErrors.describe(err)]));
      // Re-read the listener so the detail page stops showing the rejected edit.
      await this.openInbound(type);
    }
  }

  private buildInboundConfig(type: string): ClashListenerConfig {
    const config: ClashListenerConfig = { type: type };
    switch (type) {
      case ClashListenerType.VPN: {
        const accessControl: ClashAccessControlConfig = {
          mode: this.inboundAccessControlMode,
          packages: this.inboundAccessControlPackages
        };
        config.dnsHijack = this.inboundDnsHijack;
        config.routeMode = this.inboundRouteMode;
        config.accessControl = accessControl;
        break;
      }
      case ClashListenerType.SYSTEM_PROXY:
        config.listenAddr = this.inboundListenAddr;
        config.excludes = this.inboundSystemProxyExcludes;
        break;
      case ClashListenerType.TUN:
        config.address = this.inboundAddress;
        config.autoRoute = this.inboundAutoRoute;
        config.boost = this.inboundBoost;
        config.dnsHijack = this.inboundDnsHijack;
        break;
      case ClashListenerType.DNS:
        config.listenAt = this.inboundListenAt;
        config.ipv6 = this.inboundIpv6;
        config.useHosts = this.inboundUseHosts;
        break;
      case ClashListenerType.HTTP_SOCKS5:
        config.listenAt = this.inboundListenAt;
        config.users = this.buildUsers();
        break;
      case ClashListenerType.REDIRECT:
        config.listenAt = this.inboundListenAt;
        break;
      case ClashListenerType.TRANS_PROXY:
        config.listenAt = this.inboundListenAt;
        break;
      default:
        config.listenAt = this.inboundListenAt;
        config.secret = this.inboundSecret;
        break;
    }
    return config;
  }

  private buildUsers(): Record<string, string> {
    const users: Record<string, string> = {};
    for (const entry of this.inboundUsers) {
      const index = entry.indexOf(':');
      if (index <= 0) {
        continue;
      }
      users[entry.substring(0, index)] = entry.substring(index + 1);
    }
    return users;
  }

  private routeModeOptions(): SelectorOption[] {
    return [
      {
        label: $r('app.string.i18n_settings_inbounds_vpn_route_mode_items_none'),
        summary: $r('app.string.i18n_settings_inbounds_vpn_route_mode_summary_none')
      },
      {
        label: $r('app.string.i18n_settings_inbounds_vpn_route_mode_items_as_default'),
        summary: $r('app.string.i18n_settings_inbounds_vpn_route_mode_summary_as_default')
      },
      {
        label: $r('app.string.i18n_settings_inbounds_vpn_route_mode_items_exclude_private'),
        summary: $r('app.string.i18n_settings_inbounds_vpn_route_mode_summary_exclude_private')
      }
    ];
  }

  private routeModeIndex(): number {
    switch (this.inboundRouteMode) {
      case 'AsDefault':
        return 1;
      case 'ExcludesPrivate':
        return 2;
      default:
        return 0;
    }
  }

  private accessControlOptions(): SelectorOption[] {
    return [
      {
        label: $r('app.string.i18n_settings_inbounds_vpn_access_control_mode_items_allow_all'),
        summary: $r('app.string.i18n_settings_inbounds_vpn_access_control_mode_summary_allow_all')
      },
      {
        label: $r('app.string.i18n_settings_inbounds_vpn_access_control_mode_items_allow_packages'),
        summary: $r('app.string.i18n_settings_inbounds_vpn_access_control_mode_summary_allow_packages')
      },
      {
        label: $r('app.string.i18n_settings_inbounds_vpn_access_control_mode_items_disallow_packages'),
        summary: $r('app.string.i18n_settings_inbounds_vpn_access_control_mode_summary_disallow_packages')
      }
    ];
  }

  private accessControlIndex(): number {
    switch (this.inboundAccessControlMode) {
      case 'AllowPackages':
        return 1;
      case 'DisallowPackages':
        return 2;
      default:
        return 0;
    }
  }

  @Builder
  InboundsCategory() {
    Column({ space: 2 }) {
      ForEach(ClashListenerType.ALL, (type: string) => {
        Row() {
          Column({ space: 2 }) {
            Text(this.inboundTitle(type))
              .fontSize(16)
              .fontColor(CoreService.isListenerConfigurable(type) ? Theme.ON_SURFACE : Theme.OUTLINE)
              .width('100%')
            if (!CoreService.isListenerConfigurable(type)) {
              Text(this.inboundUnavailableReason(type))
                .fontSize(12)
                .fontColor(Theme.OUTLINE)
                .width('100%')
            }
          }
          .layoutWeight(1)
          .alignItems(HorizontalAlign.Start)

          if (CoreService.isListenerConfigurable(type)) {
            SymbolGlyph($r('sys.symbol.chevron_right'))
              .fontSize(16)
              .fontColor([Theme.OUTLINE])
              .accessibilityLevel('no')
          }
        }
        .width('100%')
        .padding({ left: 16, right: 16, top: 14, bottom: 14 })
        .backgroundColor(Theme.SURFACE)
        .enabled(CoreService.isListenerConfigurable(type))
        .onClick(() => {
          if (CoreService.isListenerConfigurable(type)) {
            this.openInbound(type);
          }
        })
      })
    }
    .width('100%')
  }

  /** Why a listener is listed but cannot be edited in this build. */
  private inboundUnavailableReason(type: string): Resource {
    switch (type) {
      case ClashListenerType.TUN:
        return $r('app.string.i18n_settings_inbounds_unavailable_tun');
      case ClashListenerType.SYSTEM_PROXY:
        return $r('app.string.i18n_settings_inbounds_unavailable_system_proxy');
      case ClashListenerType.EXTERNAL_CONTROLLER:
        return $r('app.string.i18n_settings_inbounds_unavailable_external_controller');
      case ClashListenerType.TRANS_PROXY:
        return $r('app.string.i18n_settings_inbounds_unavailable_trans_proxy');
      default:
        return $r('app.string.i18n_settings_inbounds_unavailable_redirect');
    }
  }

  @Builder
  InboundDetail() {
    Column({ space: 2 }) {
      if (this.inboundType === ClashListenerType.VPN) {
        SelectorPreference({
          title: $r('app.string.i18n_settings_inbounds_vpn_route_mode_title'),
          options: this.routeModeOptions(),
          selectedIndex: this.routeModeIndex(),
          onSelectedIndex: (index: number) => {
            if (index === 1) {
              this.inboundRouteMode = 'AsDefault';
            } else if (index === 2) {
              this.inboundRouteMode = 'ExcludesPrivate';
            } else {
              this.inboundRouteMode = 'None';
            }
            this.saveInbound();
          }
        })

        SwitchPreference({
          title: $r('app.string.i18n_settings_inbounds_vpn_dns_hijack_title'),
          summary: this.inboundDnsHijack
            ? $r('app.string.i18n_settings_inbounds_vpn_dns_hijack_summary_enable')
            : $r('app.string.i18n_settings_inbounds_vpn_dns_hijack_summary_disable'),
          value: this.inboundDnsHijack,
          onValueChange: (next: boolean) => {
            this.inboundDnsHijack = next;
            this.saveInbound();
          }
        })

        // The reference client can also install itself as the system HTTP proxy.
        // A HarmonyOS app cannot set a proxy for other apps, so this stays an
        // explanation rather than a switch that would never take effect.
        Column({ space: 4 }) {
          Text($r('app.string.i18n_settings_inbounds_vpn_system_proxy_title'))
            .fontSize(16)
            .fontColor(Theme.OUTLINE)
            .width('100%')
          Text($r('app.string.i18n_settings_inbounds_vpn_system_proxy_unavailable'))
            .fontSize(12)
            .fontColor(Theme.OUTLINE)
            .width('100%')
        }
        .width('100%')
        .alignItems(HorizontalAlign.Start)
        .padding({ left: 16, right: 16, top: 14, bottom: 14 })
        .backgroundColor(Theme.SURFACE)

        SelectorPreference({
          title: $r('app.string.i18n_settings_inbounds_vpn_access_control_mode_title'),
          options: this.accessControlOptions(),
          selectedIndex: this.accessControlIndex(),
          onSelectedIndex: (index: number) => {
            if (index === 1) {
              this.inboundAccessControlMode = 'AllowPackages';
            } else if (index === 2) {
              this.inboundAccessControlMode = 'DisallowPackages';
            } else {
              this.inboundAccessControlMode = 'AllowAll';
            }
            this.saveInbound();
          }
        })

        UniqueListPreference({
          title: $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_title'),
          summary: I18n.format(
            $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_summary'),
            [this.inboundAccessControlPackages.length]),
          itemLabel: $r('app.string.i18n_settings_network_hosts_hostname'),
          items: this.inboundAccessControlPackages,
          onItemsChange: (items: string[]) => {
            this.inboundAccessControlPackages = items;
            this.saveInbound();
          }
        })

        LinkPreference({
          title: $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_title'),
          summary: $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_hint'),
          onTap: () => {
            this.showPackagePicker = true;
          }
        })
      } else if (this.inboundType === ClashListenerType.SYSTEM_PROXY) {
        TextFieldPreference({
          title: $r('app.string.i18n_settings_inbounds_system_proxy_listen_address_title'),
          summary: I18n.format(
            $r('app.string.i18n_settings_inbounds_system_proxy_listen_address_summary'),
            [this.inboundListenAddr]),
          value: this.inboundListenAddr,
          onTextCommit: (value: string) => {
            this.inboundListenAddr = value;
            this.saveInbound();
          }
        })

        UniqueListPreference({
          title: $r('app.string.i18n_settings_inbounds_system_proxy_excludes_title'),
          summary: this.inboundSystemProxyExcludes.length === 0
            ? $r('app.string.i18n_settings_inbounds_system_proxy_excludes_summary_none')
            : I18n.format(
              $r('app.string.i18n_settings_inbounds_system_proxy_excludes_summary_some'),
              [this.inboundSystemProxyExcludes.length]),
          itemLabel: $r('app.string.i18n_settings_inbounds_system_proxy_excludes_host'),
          items: this.inboundSystemProxyExcludes,
          onItemsChange: (items: string[]) => {
            this.inboundSystemProxyExcludes = items;
            this.saveInbound();
          }
        })
      } else if (this.inboundType === ClashListenerType.TUN) {
        TextFieldPreference({
          title: $r('app.string.i18n_settings_inbounds_tun_device_address_title'),
          summary: I18n.format(
            $r('app.string.i18n_settings_inbounds_tun_device_address_summary'),
            [this.inboundAddress]),
          value: this.inboundAddress,
          onTextCommit: (value: string) => {
            this.inboundAddress = value;
            this.saveInbound();
          }
        })

        SwitchPreference({
          title: $r('app.string.i18n_settings_inbounds_tun_auto_route_title'),
          summary: this.inboundAutoRoute
            ? $r('app.string.i18n_settings_inbounds_tun_auto_route_summary_enabled')
            : $r('app.string.i18n_settings_inbounds_tun_auto_route_summary_disable'),
          value: this.inboundAutoRoute,
          onValueChange: (next: boolean) => {
            this.inboundAutoRoute = next;
            this.saveInbound();
          }
        })

        SwitchPreference({
          title: $r('app.string.i18n_settings_inbounds_tun_boost_title'),
          summary: this.inboundBoost
            ? $r('app.string.i18n_settings_inbounds_tun_boost_summary_enabled')
            : $r('app.string.i18n_settings_inbounds_tun_boost_summary_disable'),
          value: this.inboundBoost,
          onValueChange: (next: boolean) => {
            this.inboundBoost = next;
            this.saveInbound();
          }
        })

        SwitchPreference({
          title: $r('app.string.i18n_settings_inbounds_tun_dns_hijack_title'),
          summary: this.inboundDnsHijack
            ? $r('app.string.i18n_settings_inbounds_tun_dns_hijack_summary_enabled')
            : $r('app.string.i18n_settings_inbounds_tun_dns_hijack_summary_disable'),
          value: this.inboundDnsHijack,
          onValueChange: (next: boolean) => {
            this.inboundDnsHijack = next;
            this.saveInbound();
          }
        })
      } else if (this.inboundType === ClashListenerType.DNS) {
        TextFieldPreference({
          title: $r('app.string.i18n_settings_inbounds_dns_listen_address_title'),
          summary: I18n.format(
            $r('app.string.i18n_settings_inbounds_dns_listen_address_summary'),
            [this.inboundListenAt]),
          value: this.inboundListenAt,
          onTextCommit: (value: string) => {
            this.inboundListenAt = value;
            this.saveInbound();
          }
        })

        SwitchPreference({
          title: $r('app.string.i18n_settings_inbounds_dns_ipv6_title'),
          summary: this.inboundIpv6
            ? $r('app.string.i18n_settings_inbounds_dns_ipv6_summary_enable')
            : $r('app.string.i18n_settings_inbounds_dns_ipv6_summary_disable'),
          value: this.inboundIpv6,
          onValueChange: (next: boolean) => {
            this.inboundIpv6 = next;
            this.saveInbound();
          }
        })

        SwitchPreference({
          title: $r('app.string.i18n_settings_inbounds_dns_use_hosts_title'),
          summary: this.inboundUseHosts
            ? $r('app.string.i18n_settings_inbounds_dns_use_hosts_summary_enable')
            : $r('app.string.i18n_settings_inbounds_dns_use_hosts_summary_disable'),
          value: this.inboundUseHosts,
          onValueChange: (next: boolean) => {
            this.inboundUseHosts = next;
            this.saveInbound();
          }
        })
      } else if (this.inboundType === ClashListenerType.HTTP_SOCKS5) {
        TextFieldPreference({
          title: $r('app.string.i18n_settings_inbounds_http_and_socks5_listen_address_title'),
          summary: I18n.format(
            $r('app.string.i18n_settings_inbounds_http_and_socks5_listen_address_summary'),
            [this.inboundListenAt]),
          value: this.inboundListenAt,
          onTextCommit: (value: string) => {
            this.inboundListenAt = value;
            this.saveInbound();
          }
        })

        PairListPreference({
          title: $r('app.string.i18n_settings_inbounds_http_and_socks5_users_title'),
          summary: this.inboundUsers.length === 0
            ? $r('app.string.i18n_settings_inbounds_http_and_socks5_users_summary_none')
            : I18n.format(
              $r('app.string.i18n_settings_inbounds_http_and_socks5_users_summary_some'),
              [this.inboundUsers.length]),
          keyLabel: $r('app.string.i18n_settings_inbounds_http_and_socks5_users_username'),
          valueLabel: $r('app.string.i18n_settings_inbounds_http_and_socks5_users_password'),
          separator: ':',
          entries: this.inboundUsers,
          onEntriesChange: (items: string[]) => {
            this.inboundUsers = items;
            this.saveInbound();
          }
        })
      } else if (this.inboundType === ClashListenerType.EXTERNAL_CONTROLLER) {
        TextFieldPreference({
          title: $r('app.string.i18n_settings_inbounds_external_controller_listen_address_title'),
          summary: I18n.format(
            $r('app.string.i18n_settings_inbounds_external_controller_listen_address_summary'),
            [this.inboundListenAt]),
          value: this.inboundListenAt,
          onTextCommit: (value: string) => {
            this.inboundListenAt = value;
            this.saveInbound();
          }
        })

        TextFieldPreference({
          title: $r('app.string.i18n_settings_inbounds_external_controller_secret_title'),
          summary: this.inboundSecret.length > 0
            ? $r('app.string.i18n_settings_inbounds_external_controller_secret_summary_some')
            : $r('app.string.i18n_settings_inbounds_external_controller_secret_summary_none'),
          value: this.inboundSecret,
          onTextCommit: (value: string) => {
            this.inboundSecret = value;
            this.saveInbound();
          }
        })

        LinkPreference({
          title: $r('app.string.i18n_settings_inbounds_external_controller_secret_generate'),
          summary: $r('app.string.i18n_settings_inbounds_external_controller_secret_generate_summary'),
          onTap: () => {
            this.generateSecret();
          }
        })
      } else if (this.inboundType === ClashListenerType.TRANS_PROXY) {
        TextFieldPreference({
          title: $r('app.string.i18n_settings_inbounds_transproxy_listen_address_title'),
          summary: I18n.format(
            $r('app.string.i18n_settings_inbounds_transproxy_listen_address_summary'),
            [this.inboundListenAt]),
          value: this.inboundListenAt,
          onTextCommit: (value: string) => {
            this.inboundListenAt = value;
            this.saveInbound();
          }
        })
      } else {
        TextFieldPreference({
          title: $r('app.string.i18n_settings_inbounds_redirect_listen_address_title'),
          summary: I18n.format(
            $r('app.string.i18n_settings_inbounds_redirect_listen_address_summary'),
            [this.inboundListenAt]),
          value: this.inboundListenAt,
          onTextCommit: (value: string) => {
            this.inboundListenAt = value;
            this.saveInbound();
          }
        })
      }
    }
    .width('100%')
  }

  // ---- Profiles ----------------------------------------------------------

  private async patchProfilesConfig(): Promise<void> {
    const notify: ClashProfileUpdaterNotify = {
      onSuccess: this.updaterNotifySuccess,
      onFailure: this.updaterNotifyFailure
    };
    const updater: ClashProfileUpdater = {
      notify: notify,
      maxRetryCount: parseInt(this.updaterMaxRetryCount) || 0,
      withTunnel: this.updaterWithTunnel
    };
    const config: ClashProfilesConfig = { updater: updater };
    try {
      await this.core.store.patchProfilesConfig(config);
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format($r('app.string.i18n_settings_errors_update_profiles'),
        [CoreErrors.describe(err)]));
      // The switch moved before the write; re-read so it shows the real value.
      await this.loadProfilesConfig();
    }
  }

  @Builder
  ProfilesCategory() {
    Column({ space: 2 }) {
      Text($r('app.string.i18n_settings_profiles_updater_name'))
        .fontSize(14)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.PRIMARY)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 6 })
        .backgroundColor(Theme.SURFACE)

      SwitchPreference({
        title: $r('app.string.i18n_settings_profiles_updater_download_with_proxy_title'),
        // A download happens in the UI process, which has no proxy-aware HTTP
        // client, so the switch would be a control that never takes effect.
        summary: $r('app.string.i18n_settings_profiles_updater_download_with_proxy_summary_unsupported'),
        isEnabled: false,
        value: this.updaterWithTunnel,
        onValueChange: (next: boolean) => {
          this.updaterWithTunnel = next;
          this.patchProfilesConfig();
        }
      })

      SwitchPreference({
        title: $r('app.string.i18n_settings_profiles_updater_notify_on_success_title'),
        summary: this.updaterNotifySuccess
          ? $r('app.string.i18n_settings_profiles_updater_notify_on_success_summary_enable')
          : $r('app.string.i18n_settings_profiles_updater_notify_on_success_summary_disable'),
        value: this.updaterNotifySuccess,
        onValueChange: (next: boolean) => {
          this.updaterNotifySuccess = next;
          this.patchProfilesConfig();
        }
      })

      SwitchPreference({
        title: $r('app.string.i18n_settings_profiles_updater_notify_on_failed_title'),
        summary: this.updaterNotifyFailure
          ? $r('app.string.i18n_settings_profiles_updater_notify_on_failed_summary_enable')
          : $r('app.string.i18n_settings_profiles_updater_notify_on_failed_summary_disable'),
        value: this.updaterNotifyFailure,
        onValueChange: (next: boolean) => {
          this.updaterNotifyFailure = next;
          this.patchProfilesConfig();
        }
      })

      TextFieldPreference({
        title: $r('app.string.i18n_settings_profiles_updater_max_retry_count_title'),
        summary: parseInt(this.updaterMaxRetryCount) > 0
          ? I18n.format(
            $r('app.string.i18n_settings_profiles_updater_max_retry_count_summary_some'),
            [parseInt(this.updaterMaxRetryCount)])
          : $r('app.string.i18n_settings_profiles_updater_max_retry_count_summary_none'),
        numeric: true,
        value: this.updaterMaxRetryCount,
        onTextCommit: (value: string) => {
          this.updaterMaxRetryCount = value;
          this.patchProfilesConfig();
        }
      })
    }
    .width('100%')
  }

  // ---- Network -----------------------------------------------------------

  private async patchResolver(): Promise<void> {
    const fallbackFilter: ClashResolverFallbackFilter = {
      geoip: this.resolverGeoip,
      geoipCode: this.resolverGeoipCode,
      ipcidr: this.resolverIpcidr,
      domains: this.resolverDomains
    };
    const policy: Record<string, string> = {};
    const config: ClashResolver = {
      primaryServers: this.resolverPrimaryServers,
      fallbackServers: this.resolverFallbackServers,
      bootstrapServers: this.resolverBootstrapServers,
      fallbackFilter: fallbackFilter,
      nameServerPolicy: policy
    };
    try {
      await this.core.patchResolver(config);
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format($r('app.string.i18n_settings_errors_update_resolver'), [CoreErrors.describe(err)]));
      // The field already shows the edited value; re-read the real one.
      await this.loadNetwork();
    }
  }

  private async patchFakeIp(): Promise<void> {
    const config: ClashFakeIP = {
      enabled: this.fakeIpEnabled,
      range: this.fakeIpRange,
      filter: this.fakeIpFilter
    };
    try {
      await this.core.patchFakeIP(config);
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format($r('app.string.i18n_settings_errors_update_fakeip'), [CoreErrors.describe(err)]));
      // The field already shows the edited value; re-read the real one.
      await this.loadNetwork();
    }
  }

  private async patchOutbound(): Promise<void> {
    try {
      const outbound: ClashNetworkOutbound = { ipv6: this.outboundIpv6 };
      await this.core.patchOutbound(outbound);
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format($r('app.string.i18n_settings_errors_update_interface'), [CoreErrors.describe(err)]));
      // The field already shows the edited value; re-read the real one.
      await this.loadNetwork();
    }
  }

  private async patchInterface(): Promise<void> {
    try {
      const iface: ClashNetworkInterface = {
        name: this.ifaceName,
        autoDetect: this.ifaceAutoDetect
      };
      await this.core.patchInterface(iface);
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format($r('app.string.i18n_settings_errors_update_interface'), [CoreErrors.describe(err)]));
      // The field already shows the edited value; re-read the real one.
      await this.loadNetwork();
    }
  }

  private async patchHosts(): Promise<void> {
    try {
      const hosts: ClashHosts = { hosts: Settings.decodeHosts(this.hostEntries) };
      await this.core.patchHosts(hosts);
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format($r('app.string.i18n_settings_errors_update_hosts'), [CoreErrors.describe(err)]));
      // The field already shows the edited value; re-read the real one.
      await this.loadNetwork();
    }
  }

  @Builder
  NetworkCategory() {
    Column({ space: 2 }) {
      Text($r('app.string.i18n_settings_network_outbound_name'))
        .fontSize(14)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.PRIMARY)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 6 })
        .backgroundColor(Theme.SURFACE)

      SwitchPreference({
        title: $r('app.string.i18n_settings_network_outbound_ipv6_title'),
        summary: this.outboundIpv6
          ? $r('app.string.i18n_settings_network_outbound_ipv6_summary_enable')
          : $r('app.string.i18n_settings_network_outbound_ipv6_summary_disable'),
        value: this.outboundIpv6,
        onValueChange: (next: boolean) => {
          this.outboundIpv6 = next;
          this.patchOutbound();
        }
      })

      Text($r('app.string.i18n_settings_network_resolver_name'))
        .fontSize(14)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.PRIMARY)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 6 })
        .backgroundColor(Theme.SURFACE)

      UniqueListPreference({
        title: $r('app.string.i18n_settings_network_resolver_primary_server_title'),
        summary: I18n.format(
          $r('app.string.i18n_settings_network_resolver_primary_server_summary'),
          [this.resolverPrimaryServers.length]),
        itemLabel: $r('app.string.i18n_settings_network_nameservers_server'),
        items: this.resolverPrimaryServers,
        onItemsChange: (items: string[]) => {
          this.resolverPrimaryServers = items;
          this.patchResolver();
        }
      })

      UniqueListPreference({
        title: $r('app.string.i18n_settings_network_resolver_fallback_servers_title'),
        summary: this.resolverFallbackServers.length === 0
          ? $r('app.string.i18n_settings_network_resolver_fallback_servers_summary_none')
          : I18n.format(
            $r('app.string.i18n_settings_network_resolver_fallback_servers_summary_some'),
            [this.resolverFallbackServers.length]),
        itemLabel: $r('app.string.i18n_settings_network_nameservers_server'),
        items: this.resolverFallbackServers,
        onItemsChange: (items: string[]) => {
          this.resolverFallbackServers = items;
          this.patchResolver();
        }
      })

      UniqueListPreference({
        title: $r('app.string.i18n_settings_network_resolver_bootstrap_servers_title'),
        summary: I18n.format(
          $r('app.string.i18n_settings_network_resolver_bootstrap_servers_summary'),
          [this.resolverBootstrapServers.length]),
        itemLabel: $r('app.string.i18n_settings_network_nameservers_server'),
        items: this.resolverBootstrapServers,
        onItemsChange: (items: string[]) => {
          this.resolverBootstrapServers = items;
          this.patchResolver();
        }
      })

      SwitchPreference({
        title: $r('app.string.i18n_settings_network_resolver_fallback_geoip_title'),
        summary: this.resolverGeoip
          ? $r('app.string.i18n_settings_network_resolver_fallback_geoip_summary_enable')
          : $r('app.string.i18n_settings_network_resolver_fallback_geoip_summary_disable'),
        value: this.resolverGeoip,
        onValueChange: (next: boolean) => {
          this.resolverGeoip = next;
          this.patchResolver();
        }
      })

      TextFieldPreference({
        title: $r('app.string.i18n_settings_network_resolver_fallback_geoip_code_title'),
        summary: this.resolverGeoipCode.length > 0
          ? I18n.format(
            $r('app.string.i18n_settings_network_resolver_fallback_geoip_code_summary_some'),
            [this.resolverGeoipCode])
          : $r('app.string.i18n_settings_network_resolver_fallback_geoip_code_summary_none'),
        value: this.resolverGeoipCode,
        onTextCommit: (value: string) => {
          this.resolverGeoipCode = value;
          this.patchResolver();
        }
      })

      UniqueListPreference({
        title: $r('app.string.i18n_settings_network_resolver_fallback_ipcidr_title'),
        summary: this.resolverIpcidr.length === 0
          ? $r('app.string.i18n_settings_network_resolver_fallback_ipcidr_summary_none')
          : I18n.format(
            $r('app.string.i18n_settings_network_resolver_fallback_ipcidr_summary_some'),
            [this.resolverIpcidr.length]),
        itemLabel: $r('app.string.i18n_settings_network_resolver_fallback_ipcidr_cidr'),
        items: this.resolverIpcidr,
        onItemsChange: (items: string[]) => {
          this.resolverIpcidr = items;
          this.patchResolver();
        }
      })

      UniqueListPreference({
        title: $r('app.string.i18n_settings_network_resolver_fallback_hosts_title'),
        summary: this.resolverDomains.length === 0
          ? $r('app.string.i18n_settings_network_resolver_fallback_hosts_summary_none')
          : I18n.format(
            $r('app.string.i18n_settings_network_resolver_fallback_hosts_summary_some'),
            [this.resolverDomains.length]),
        itemLabel: $r('app.string.i18n_settings_network_resolver_fallback_hosts_host'),
        items: this.resolverDomains,
        onItemsChange: (items: string[]) => {
          this.resolverDomains = items;
          this.patchResolver();
        }
      })

      Text($r('app.string.i18n_settings_network_fake_ip_name'))
        .fontSize(14)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.PRIMARY)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 6 })
        .backgroundColor(Theme.SURFACE)

      SwitchPreference({
        title: $r('app.string.i18n_settings_network_fake_ip_enabled_title'),
        summary: this.fakeIpEnabled
          ? $r('app.string.i18n_settings_network_fake_ip_enabled_summary_enable')
          : $r('app.string.i18n_settings_network_fake_ip_enabled_summary_disable'),
        value: this.fakeIpEnabled,
        onValueChange: (next: boolean) => {
          this.fakeIpEnabled = next;
          this.patchFakeIp();
        }
      })

      TextFieldPreference({
        title: $r('app.string.i18n_settings_network_fake_ip_range_title'),
        summary: I18n.format(
          $r('app.string.i18n_settings_network_fake_ip_range_summary'),
          [this.fakeIpRange]),
        value: this.fakeIpRange,
        onTextCommit: (value: string) => {
          this.fakeIpRange = value;
          this.patchFakeIp();
        }
      })

      UniqueListPreference({
        title: $r('app.string.i18n_settings_network_fake_ip_filter_title'),
        summary: this.fakeIpFilter.length === 0
          ? $r('app.string.i18n_settings_network_fake_ip_filter_summary_none')
          : I18n.format(
            $r('app.string.i18n_settings_network_fake_ip_filter_summary_some'),
            [this.fakeIpFilter.length]),
        itemLabel: $r('app.string.i18n_settings_network_fake_ip_filter_host'),
        items: this.fakeIpFilter,
        onItemsChange: (items: string[]) => {
          this.fakeIpFilter = items;
          this.patchFakeIp();
        }
      })

      Text($r('app.string.i18n_settings_network_iface_name'))
        .fontSize(14)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.PRIMARY)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 6 })
        .backgroundColor(Theme.SURFACE)

      SwitchPreference({
        title: $r('app.string.i18n_settings_network_iface_auto_detect_title'),
        summary: this.ifaceAutoDetect
          ? $r('app.string.i18n_settings_network_iface_auto_detect_summary_enable')
          : $r('app.string.i18n_settings_network_iface_auto_detect_summary_disable'),
        value: this.ifaceAutoDetect,
        onValueChange: (next: boolean) => {
          this.ifaceAutoDetect = next;
          this.patchInterface();
        }
      })

      TextFieldPreference({
        title: $r('app.string.i18n_settings_network_iface_static_title'),
        summary: this.ifaceName.length > 0
          ? I18n.format(
            $r('app.string.i18n_settings_network_iface_static_summary_some'),
            [this.ifaceName])
          : $r('app.string.i18n_settings_network_iface_static_summary_none'),
        value: this.ifaceName,
        onTextCommit: (value: string) => {
          this.ifaceName = value;
          this.patchInterface();
        }
      })

      Text($r('app.string.i18n_settings_network_hosts_title'))
        .fontSize(14)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.PRIMARY)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 6 })
        .backgroundColor(Theme.SURFACE)

      PairListPreference({
        title: $r('app.string.i18n_settings_network_hosts_title'),
        summary: this.hostEntries.length === 0
          ? $r('app.string.i18n_settings_network_hosts_summary_none')
          : I18n.format(
            $r('app.string.i18n_settings_network_hosts_summary_some'),
            [this.hostEntries.length]),
        keyLabel: $r('app.string.i18n_settings_network_hosts_hostname'),
        valueLabel: $r('app.string.i18n_settings_network_hosts_address'),
        separator: '=',
        entries: this.hostEntries,
        onEntriesChange: (items: string[]) => {
          this.hostEntries = items;
          this.patchHosts();
        }
      })
    }
    .width('100%')
  }

  // ---- Help --------------------------------------------------------------

  @Builder
  HelpCategory() {
    Column({ space: 2 }) {
      Text($r('app.string.i18n_settings_help_tools_name'))
        .fontSize(14)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.PRIMARY)
        .width('100%')
        .padding({ left: 16, right: 16, top: 12, bottom: 6 })
        .backgroundColor(Theme.SURFACE)

      LinkPreference({
        title: $r('app.string.i18n_settings_help_tools_bug_report_title'),
        summary: $r('app.string.i18n_settings_help_tools_bug_report_summary'),
        onTap: () => {
          this.showBugReportOptions = true;
        }
      })

      LinkPreference({
        title: $r('app.string.i18n_settings_help_tools_copy_diagnostics_title'),
        summary: $r('app.string.i18n_settings_help_tools_copy_diagnostics_summary'),
        onTap: () => {
          this.copyDiagnostics();
        }
      })

      SwitchPreference({
        title: $r('app.string.i18n_settings_help_tools_verbose_log_name'),
        summary: this.diagnostics
          ? $r('app.string.i18n_settings_help_tools_verbose_log_summary_enabled')
          : $r('app.string.i18n_settings_help_tools_verbose_log_summary_disabled'),
        value: this.diagnostics,
        isEnabled: true,
        onValueChange: (next: boolean) => {
          this.diagnostics = next;
          this.prefs.putBoolean(PreferenceKeys.DIAGNOSTICS, next);
          // The kernel reads the flag from the plan, so a running tunnel has to
          // be re-established before the new level takes effect.
          this.core.syncVpnPlan();
        }
      })
    }
    .width('100%')
  }

  /** Puts the state block on the clipboard so a report can quote it. */
  private async copyDiagnostics(): Promise<void> {
    const copied: boolean = await Clipboard.copy(Diagnostics.build());
    if (copied) {
      this.notifySuccess(I18n.text($r('app.string.i18n_components_clipboard_copied')));
      return;
    }
    this.notifyError(I18n.text($r('app.string.i18n_components_clipboard_failed')));
  }

  private async createBugReport(encrypt: boolean): Promise<void> {
    try {
      const context = this.getUIContext().getHostContext();
      if (context === undefined) {
        return;
      }
      this.notifySuccess(I18n.text($r('app.string.i18n_components_bug_report_saving')));
      const uri = await BugReporter.create(context as common.Context, encrypt);
      if (uri.length === 0) {
        this.notifySuccess(I18n.text($r('app.string.i18n_components_bug_report_cancelled')));
        return;
      }
      this.notifySuccess(I18n.text($r('app.string.i18n_components_bug_report_saved')));
    } catch (error) {
      const err = error as Error;
      this.notifyError(I18n.format(
        $r('app.string.i18n_components_bug_report_failed'),
        [err.message]));
    }
  }

  // ---- Navigation --------------------------------------------------------

  /**
   * Asks whether the report should be encrypted.
   *
   * The reference client shows both entries side by side; a plain text report is
   * what a user falls back to when the crypto kit is unavailable, so the choice
   * is offered instead of failing on a device that cannot encrypt.
   */
  @Builder
  BugReportSheet() {
    Column({ space: 2 }) {
      LinkPreference({
        title: $r('app.string.i18n_components_bug_report_create'),
        onTap: () => {
          this.showBugReportOptions = false;
          this.createBugReport(true);
        }
      })

      LinkPreference({
        title: $r('app.string.i18n_components_bug_report_create_without_encrypt'),
        onTap: () => {
          this.showBugReportOptions = false;
          this.createBugReport(false);
        }
      })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 8, bottom: 16 })
  }

  @Builder
  PackagePickerSheet() {
    PackagePicker({
      selected: this.inboundAccessControlPackages,
      onConfirm: (packages: string[]) => {
        this.inboundAccessControlPackages = packages;
        this.showPackagePicker = false;
        this.saveInbound();
      },
      onCancel: () => {
        this.showPackagePicker = false;
      }
    })
  }

  /**
   * Generates a random secret for the external controller.
   *
   * The reference client only offers a plain text field; a random secret is
   * much safer than a user chosen one, so it is offered as an extra action.
   */
  private generateSecret(): void {
    this.inboundSecret = CoreSecret.generate();
    this.saveInbound();
  }

  @Builder
  CategoryContent() {
    if (this.category === 0) {
      this.LaunchingCategory()
    } else if (this.category === 1) {
      this.AppCategory()
    } else if (this.category === 2) {
      if (this.inboundType.length > 0) {
        this.InboundDetail()
      } else {
        this.InboundsCategory()
      }
    } else if (this.category === 3) {
      this.ProfilesCategory()
    } else if (this.category === 4) {
      this.NetworkCategory()
    } else if (this.category === 5) {
      this.HelpCategory()
    }
  }

  build() {
    HdsNavigation(this.stack) {
      Scroll() {
        Column() {
          this.LaunchModeCard()

          this.CategoryRow(1)
          this.CategoryRow(2)
          this.CategoryRow(3)
          this.CategoryRow(4)
          this.CategoryRow(5)
        }
        .width('100%')
        .padding({ left: 16, right: 16, top: 8, bottom: 96 })
      }
      .width('100%')
      .height('100%')
      .scrollBar(BarState.Off)
    }
    .hideTitleBar(true)
    .hideBackButton(true)
    .navDestination(this.CategoryDestination)
    .width('100%')
    .height('100%')
    .backgroundColor(Theme.SURFACE)
    .bindSheet($$this.showPackagePicker, this.PackagePickerSheet(), {
      height: '85%',
      showClose: true,
      title: { title: $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_title') }
    })
    .bindSheet($$this.showBugReportOptions, this.BugReportSheet(), {
      height: SheetSize.FIT_CONTENT,
      showClose: true,
      title: { title: $r('app.string.i18n_components_bug_report_title') }
    })
  }

  /**
   * A category page.
   *
   * `inboundType` is a second level inside Inbounds and stays a state of this
   * page rather than another destination, because it shares the page's loaded
   * listener configuration.
   */
  @Builder
  CategoryDestination(name: string, param: ESObject) {
    HdsNavDestination() {
      // The title bar insets a plain container but lets a bare Scroll slide
      // under itself for the scroll effect, so the content is wrapped once and
      // the Scroll only carries the rows.
      Column() {
        Scroll() {
          if (this.inboundType.length > 0) {
            this.InboundDetail()
          } else {
            this.CategoryContent()
          }
        }
        .width('100%')
        .layoutWeight(1)
        .scrollBar(BarState.Off)

        if (this.inboundType.length > 0) {
          Row() {
            Text($r('app.string.i18n_components_popups_cancel'))
              .fontSize(15)
              .fontColor(Theme.PRIMARY)
              .padding({ left: 16, right: 16, top: 12, bottom: 12 })
              .onClick(() => {
                this.inboundType = '';
              })
          }
          .width('100%')
          .justifyContent(FlexAlign.Start)
        }
      }
      .width('100%')
      .height('100%')
      // The floating tab bar overlays the bottom of the page.
      .padding({ bottom: 96 })
    }
    .backgroundColor(Theme.SURFACE)
    .titleBar({
      content: {
        title: {
          mainTitle: this.inboundType.length > 0
            ? this.inboundTitle(this.inboundType)
            : this.categoryTitle(this.category)
        }
      }
    })
    .onBackPressed(() => {
      if (this.inboundType.length > 0) {
        this.inboundType = '';
        return true;
      }
      this.category = -1;
      return false;
    })
  }
}
