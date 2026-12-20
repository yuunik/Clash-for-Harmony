import { HdsNavigation, HdsTabs, HdsTabsController, hdsMaterial } from '@kit.UIDesignKit';
import { common } from '@kit.AbilityKit';
import { CoreService } from '../service/CoreService';
import { Preferences, PreferenceKeys } from '../common/Preferences';
import { Overview } from './Overview';
import { Profiles } from './Profiles';
import { Proxy } from './Proxies';
import { Settings } from './Settings';
import { Theme } from '../common/Theme';

enum Destination {
  OVERVIEW = 0,
  PROFILES = 1,
  PROXY = 2,
  SETTINGS = 3
}

/**
 * Root shell: an HDS navigation container hosting a floating HDS tab bar.
 *
 * The tab bar uses the immersive light sense (沉浸光感) material effect, which
 * requires:
 *   - targetSdkVersion >= 26.0.0 (see build-profile.json5)
 *   - application level switch `ohos.arkui.UIMaterial.state` = enable
 *     (see module.json5)
 *   - barOverlap(true) + vertical(false) + barPosition(BarPosition.End)
 */
@Entry
@Component
struct Index {
  @State private currentIndex: number = Destination.OVERVIEW;
  @State private materialSupported: boolean = false;
  /**
   * Bumped whenever the overview becomes the visible destination.
   *
   * The tab contents stay alive once created, so the overview would otherwise
   * keep the snapshot it read on startup and miss a profile imported on the
   * profiles tab.
   */
  @State private overviewTick: number = 0;
  /** Bumped when the proxy tab becomes visible, so it reloads its groups. */
  @State private proxyTick: number = 0;
  /**
   * Wide windows (tablet, unfolded, desktop window) put the bar on the start
   * edge as a rail instead of a floating bottom island: a bottom island on a
   * 1000vp-wide screen sits far from the content it switches.
   */
  @State private wide: boolean = false;

  private controller: HdsTabsController = new HdsTabsController();
  private scroller: Scroller = new Scroller();
  private core: CoreService = CoreService.get();
  private prefs: Preferences = Preferences.get();

  aboutToAppear(): void {
    this.materialSupported = this.checkMaterialSupport();
    this.restoreDestination();
  }

  /**
   * The immersive material only takes effect on devices that support it and
   * expose one of the system material types.
   */
  private checkMaterialSupport(): boolean {
    try {
      const types = hdsMaterial.getSystemMaterialTypes();
      return types !== undefined && types.length > 0;
    } catch (error) {
      return false;
    }
  }

  private async restoreDestination(): Promise<void> {
    try {
      const saved = await this.prefs.getString(PreferenceKeys.DESTINATION, '0');
      const index = parseInt(saved);
      if (!isNaN(index) && index >= 0 && index <= 3) {
        this.currentIndex = index;
        this.controller.changeIndex(index);
      }
    } catch (error) {
      // Keep the default destination.
    }
  }

  private onTabChange(index: number): void {
    this.currentIndex = index;
    this.prefs.putString(PreferenceKeys.DESTINATION, `${index}`);
    if (index === Destination.OVERVIEW) {
      this.overviewTick++;
    }
    if (index === Destination.PROXY) {
      this.proxyTick++;
    }
  }

  build() {
    HdsNavigation() {
      HdsTabs({ controller: this.controller }) {
        TabContent() {
          Overview({ visibleTick: this.overviewTick })
        }
        .tabBar(new BottomTabBarStyle($r('app.media.ic_overview'),
          $r('app.string.i18n_overview_name')))

        TabContent() {
          Profiles()
        }
        .tabBar(new BottomTabBarStyle($r('app.media.ic_profiles'),
          $r('app.string.i18n_profiles_name')))

        TabContent() {
          Proxy({ visibleTick: this.proxyTick })
        }
        .tabBar(new BottomTabBarStyle($r('app.media.ic_proxy'),
          $r('app.string.i18n_proxy_name')))

        TabContent() {
          Settings()
        }
        .tabBar(new BottomTabBarStyle($r('app.media.ic_settings'),
          $r('app.string.i18n_settings_name')))
      }
      .barPosition(this.wide ? BarPosition.Start : BarPosition.End)
      .vertical(this.wide)
      // The floating style only takes effect when barOverlap is true,
      // vertical is false and barPosition is BarPosition.End.
      .barOverlap(!this.wide)
      .barFloatingStyle({
        barBottomMargin: 12,
        barSideMargin: 16,
        barWidth: {
          smallWidth: 280,
          mediumWidth: 320,
          largeWidth: 380
        },
        gradientMask: {
          maskColor: Theme.TAB_MASK,
          maskHeight: 120
        },
        // Immersive light sense for the floating tab bar.
        systemMaterialEffect: {
          materialType: hdsMaterial.MaterialType.ADAPTIVE,
          materialLevel: hdsMaterial.MaterialLevel.ADAPTIVE
        }
      })
      .onChange((index: number) => {
        this.onTabChange(index);
      })
    }
    .hideTitleBar(true)
    .hideBackButton(true)
    .mode(NavigationMode.Stack)
    .backgroundColor(Theme.SURFACE)
    .ignoreLayoutSafeArea([LayoutSafeAreaType.SYSTEM], [LayoutSafeAreaEdge.BOTTOM])
    .onAreaChange((_: Area, current: Area) => {
      const width = Number(current.width);
      if (!isNaN(width)) {
        this.wide = width >= 600;
      }
    })
  }
}
