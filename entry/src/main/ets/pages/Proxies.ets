import { display } from '@kit.ArkUI';
import { Preferences, PreferenceKeys } from '../common/Preferences';
import { I18n } from '../common/I18n';
import { CoreService } from '../service/CoreService';
import { ClashProxy, ClashProxyType } from '../model/ClashModels';
import { Theme } from '../common/Theme';
import { Feedback } from '../common/Feedback';
import { CoreErrors } from '../service/CoreErrors';
import { formatDelay } from '../common/Format';

/** Two members per row from the 600vp breakpoint the reference client uses. */
const TWO_COLUMN_WIDTH: number = 600;

/** Height of the toolbar that carries the page-level action. */
const TOOLBAR_HEIGHT: number = 56;

/** Gap between the toolbar and the panel that drops below it. */
const TOOLBAR_GAP: number = 8;

/** How far a member row is inset from its group header, so it reads as a child. */
const MEMBER_INDENT: number = 8;

/** Gap between a group header and its first member row. */
const MEMBER_GAP: number = 8;

/** One rendered line of a group: one member, or two when the window is wide. */
class ProxyRow {
  key: string;
  left: ClashProxy;
  right: ClashProxy | null;

  constructor(key: string, left: ClashProxy, right: ClashProxy | null) {
    this.key = key;
    this.left = left;
    this.right = right;
  }
}

/** Lazy data source over one group's rows. */
class ProxyRowsDataSource implements IDataSource {
  private rows: ProxyRow[];
  private listeners: DataChangeListener[] = [];

  constructor(rows: ProxyRow[]) {
    this.rows = rows;
  }

  totalCount(): number {
    return this.rows.length;
  }

  getData(index: number): ProxyRow {
    return this.rows[index];
  }

  registerDataChangeListener(listener: DataChangeListener): void {
    if (this.listeners.indexOf(listener) < 0) {
      this.listeners.push(listener);
    }
  }

  unregisterDataChangeListener(listener: DataChangeListener): void {
    const index = this.listeners.indexOf(listener);
    if (index >= 0) {
      this.listeners.splice(index, 1);
    }
  }
}

/**
 * One policy group as the page renders it: the header data plus the member rows
 * already paired for the current column count.
 */
class ProxyGroupView {
  name: string;
  type: string;
  now: string;
  /** Probe target the group itself declares, empty to let the client pick. */
  testUrl: string;
  providers: string[];
  members: ClashProxy[];
  source: ProxyRowsDataSource;

  constructor(group: ClashProxy, columns: number) {
    this.name = group.name;
    this.type = group.type;
    this.now = group.now ?? '';
    this.testUrl = group.testUrl ?? '';
    this.providers = group.providers ?? [];
    this.members = group.proxies ?? [];
    const rows: ProxyRow[] = [];
    for (let index = 0; index < this.members.length; index += columns) {
      const left = this.members[index];
      // A second member only joins the row on a wide window; on one column
      // every member keeps a row of its own.
      const right = columns > 1 && index + 1 < this.members.length
        ? this.members[index + 1]
        : null;
      // The key carries the measured delay: `LazyForEach` keeps an item whose
      // key did not change, so a fresh number is what makes it re-render.
      const key = right === null
        ? `${left.name}#${lastDelay(left)}`
        : `${left.name}#${lastDelay(left)} ${right.name}#${lastDelay(right)}`;
      rows.push(new ProxyRow(key, left, right));
    }
    this.source = new ProxyRowsDataSource(rows);
  }

  /** Delay of the selected member, shown next to the group name. */
  selectedDelay(): number {
    for (const member of this.members) {
      if (member.name === this.now) {
        const history = member.history;
        if (history !== undefined && history.length > 0) {
          return history[history.length - 1].delay;
        }
      }
    }
    return 0;
  }

  /**
   * Identity of this snapshot for the list's `ForEach`.
   *
   * The selection and the measured delays are part of it because a plain group
   * name key would let ArkUI keep the previous rows — including their empty
   * delay labels — after a health check.
   */
  revisionKey(): string {
    const delays: string[] = this.members.map((member: ClashProxy) => `${member.name}#${lastDelay(member)}`);
    return `${this.name}|${this.now}|${delays.join(',')}`;
  }
}

/** Last measured delay of a node, `0` before the first health check. */
function lastDelay(proxy: ClashProxy): number {
  const history = proxy.history;
  if (history === undefined || history.length === 0) {
    return 0;
  }
  return history[history.length - 1].delay;
}

/**
 * Proxy page, mirroring the Android `ProxyBody`: every policy group stacked in
 * one list with a sticky header each, the first visible group tracked for the
 * quick-jump panel, per-member delay colouring and provider health checks.
 */
@Component
export struct Proxy {
  /** Bumped by the shell whenever this tab becomes visible. */
  @Prop @Watch('onVisibleTick') visibleTick: number = 0;
  @State private views: ProxyGroupView[] = [];
  /** Every group, hidden ones included: the quick-jump panel is the only way back. */
  @State private panelGroups: ProxyGroupView[] = [];
  @State private loadError: string = '';
  @State private showGroupList: boolean = false;
  @State private testing: string[] = [];
  @State private hidden: string[] = [];
  @State private columns: number = 1;
  @State private firstVisible: number = 0;
  /** Cap for the groups panel, in vp, from the window height. */
  @State private panelMaxHeight: number = 420;

  private scroller: ListScroller = new ListScroller();
  private core: CoreService = CoreService.get();

  aboutToAppear(): void {
    this.columns = this.detectColumns();
    this.panelMaxHeight = this.detectPanelMaxHeight();
    // The tab stays alive once created, so a tunnel that comes up later would
    // otherwise never be seen: the page would keep the empty snapshot it read
    // while the kernel was still starting. A tunnel that stops drops the groups
    // for the same reason - they no longer describe anything reachable.
    this.core.onRunningChanged((running: boolean) => {
      if (running) {
        this.reload();
        return;
      }
      this.views = [];
      this.panelGroups = [];
      this.loadError = '';
      this.showGroupList = false;
    });
    this.loadHidden().then(() => this.reload());
  }

  /** The tunnel may have come up since the last visit, so the groups are re-read. */
  private onVisibleTick(): void {
    const next = this.detectColumns();
    if (next !== this.columns) {
      this.columns = next;
    }
    this.reload();
  }

  private async loadHidden(): Promise<void> {
    this.hidden = await Preferences.get().getStringSet(PreferenceKeys.HIDDEN_GROUPS);
  }

  private async reload(): Promise<void> {
    try {
      const groups: ClashProxy[] = await this.core.getProxies();
      this.panelGroups = groups.map((group: ClashProxy) => new ProxyGroupView(group, this.columns));
      this.views = this.panelGroups
        .filter((group: ProxyGroupView) => this.hidden.indexOf(group.name) < 0);
      this.loadError = '';
    } catch (error) {
      this.views = [];
      this.panelGroups = [];
      this.loadError = CoreErrors.describe(error as Error);
    }
  }

  /**
   * Two members per row from the 600vp breakpoint the reference client uses.
   *
   * The decision comes from the display rather than from an `onAreaChange`
   * callback: that callback reports pixels, and dividing by the density is the
   * only reading of it that holds on both a phone and a wide window.
   */
  private detectColumns(): number {
    try {
      const info: display.Display = display.getDefaultDisplaySync();
      if (info.densityPixels > 0) {
        return info.width / info.densityPixels >= TWO_COLUMN_WIDTH ? 2 : 1;
      }
    } catch (error) {
      console.warn(`Unable to read the display size: ${(error as Error).message}`);
    }
    return 1;
  }

  /**
   * Height budget for the groups panel: it may cover most of the list, never the
   * whole window, so the page behind it stays recognisable.
   */
  private detectPanelMaxHeight(): number {
    try {
      const info: display.Display = display.getDefaultDisplaySync();
      if (info.densityPixels > 0) {
        return Math.floor(info.height / info.densityPixels * 0.6);
      }
    } catch (error) {
      console.warn(`Unable to read the display size: ${(error as Error).message}`);
    }
    return 420;
  }

  private groupOf(name: string): ProxyGroupView | null {
    for (const view of this.views) {
      if (view.name === name) {
        return view;
      }
    }
    return null;
  }

  private delayText(proxy: ClashProxy): string {
    const history = proxy.history;
    if (history === undefined || history.length === 0) {
      return '';
    }
    const last = history[history.length - 1];
    return formatDelay(last.delay, last.meanDelay);
  }

  /**
   * The reference client colours a measured delay by band and leaves a timeout
   * or an untested node in the muted colour, so a failure reads as "no data"
   * rather than as a red node.
   */
  private delayColor(proxy: ClashProxy): ResourceColor {
    const history = proxy.history;
    if (history === undefined || history.length === 0) {
      return Theme.OUTLINE;
    }
    const delay = history[history.length - 1].delay;
    if (delay <= 0) {
      return Theme.OUTLINE;
    }
    if (delay < 300) {
      return Theme.SUCCESS;
    }
    if (delay < 1000) {
      return Theme.WARNING;
    }
    return Theme.ERROR;
  }

  private async selectMember(group: ProxyGroupView, proxy: ClashProxy): Promise<void> {
    if (!ClashProxyType.isGroup(group.type) || group.now === proxy.name) {
      return;
    }
    try {
      await this.core.api.selectProxy(group.name, proxy.name);
      await this.reload();
    } catch (error) {
      Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
    }
  }

  private async urlTestGroup(group: ProxyGroupView): Promise<void> {
    try {
      if (group.providers.length > 0) {
        for (const provider of group.providers) {
          await this.core.api.testProxyProvider(provider);
        }
      } else {
        // A group built from inline proxies has no provider to test; the kernel
        // health-checks the whole group and records the result per member.
        await this.core.api.testGroupDelay(group.name, group.testUrl);
      }
      await this.reload();
    } catch (error) {
      Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
    }
  }

  private async urlTestMember(group: ProxyGroupView, proxy: ClashProxy): Promise<void> {
    this.testing.push(proxy.name);
    try {
      const providers = proxy.providers;
      if (providers !== undefined && providers !== null && providers.length > 0) {
        for (const provider of providers) {
          await this.core.api.testProviderProxy(provider, proxy.name);
        }
      } else {
        await this.core.api.testProxyDelay(proxy.name, group.testUrl);
      }
      await this.reload();
    } catch (error) {
      Feedback.error(this.getUIContext(), CoreErrors.describe(error as Error));
    } finally {
      this.testing = this.testing.filter((name: string) => name !== proxy.name);
    }
  }

  /** Hides a group and remembers it; the settings page style of persistence. */
  private async toggleHidden(group: ProxyGroupView): Promise<void> {
    const next = this.hidden.filter((name: string) => name !== group.name);
    if (next.length === this.hidden.length) {
      next.push(group.name);
    }
    this.hidden = next;
    await Preferences.get().putStringSet(PreferenceKeys.HIDDEN_GROUPS, next);
    await this.reload();
  }

  private isFirstVisible(name: string): boolean {
    if (this.firstVisible < 0 || this.firstVisible >= this.views.length) {
      return false;
    }
    return this.views[this.firstVisible].name === name;
  }

  private panelColor(name: string): ResourceColor {
    if (this.hidden.indexOf(name) >= 0) {
      return Theme.ON_SURFACE_VARIANT;
    }
    return this.isFirstVisible(name) ? Theme.ON_SECONDARY_CONTAINER : Theme.ON_SURFACE;
  }

  private panelBackground(name: string): ResourceColor {
    return this.isFirstVisible(name) ? Theme.SECONDARY_CONTAINER : Theme.SURFACE;
  }

  private jumpTo(index: number): void {
    this.showGroupList = false;
    if (index < 0 || index >= this.views.length) {
      return;
    }
    this.scroller.scrollToIndex(index);
  }

  /**
   * Opens a group from the panel, unhiding it first when needed.
   *
   * The panel is the only place a hidden group is still listed, so picking one
   * there has to be able to bring it back — otherwise hiding the last group
   * would leave no way to restore it.
   */
  private async openGroup(name: string): Promise<void> {
    if (this.hidden.indexOf(name) >= 0) {
      const next = this.hidden.filter((item: string) => item !== name);
      this.hidden = next;
      await Preferences.get().putStringSet(PreferenceKeys.HIDDEN_GROUPS, next);
      await this.reload();
    }
    for (let index = 0; index < this.views.length; index++) {
      if (this.views[index].name === name) {
        this.jumpTo(index);
        return;
      }
    }
    this.showGroupList = false;
  }

  // ---- Sections ---------------------------------------------------------

  /**
   * Page-level action, kept out of the list body.
   *
   * It used to float over the list, which put it on top of the sticky group
   * header: the header's own icons were covered by it and the card ended in a
   * notch.
   */
  @Builder
  HeaderSection() {
    Row() {
      SymbolGlyph($r('sys.symbol.list_bullet'))
        .fontSize(22)
        .fontColor([this.panelGroups.length > 0 ? Theme.PRIMARY : Theme.OUTLINE])
        .width(44)
        .height(44)
        .borderRadius(Theme.RADIUM_SMALL)
        .backgroundColor(this.showGroupList ? Theme.SECONDARY_CONTAINER : Theme.SURFACE)
        .accessibilityText($r('app.string.i18n_proxy_group_header_open_groups_list'))
        .onClick(() => {
          if (this.panelGroups.length === 0) {
            return;
          }
          this.showGroupList = !this.showGroupList;
        })
    }
    .width('100%')
    .height(TOOLBAR_HEIGHT)
    .padding({ left: Theme.PAGE_PADDING, right: Theme.PAGE_PADDING })
    .justifyContent(FlexAlign.End)
  }

  @Builder
  EmptySection() {
    Column() {
      Text($r('app.string.i18n_proxy_no_group'))
        .fontSize(15)
        .fontColor(Theme.ON_SECONDARY)
        .backgroundColor(Theme.CHIP_BACKGROUND)
        .borderRadius(6)
        .padding({ left: 16, right: 16, top: 8, bottom: 8 })
    }
    .width('100%')
    .height('100%')
    .justifyContent(FlexAlign.Center)
    .alignItems(HorizontalAlign.Center)
  }

  @Builder
  ErrorSection() {
    Column({ space: 12 }) {
      Text($r('app.string.i18n_proxy_load_failed_title'))
        .fontSize(16)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.ON_SURFACE)
        .textAlign(TextAlign.Center)
      Text(this.loadError)
        .fontSize(13)
        .fontColor(Theme.ON_SURFACE_VARIANT)
        .textAlign(TextAlign.Center)
      Button($r('app.string.i18n_components_popups_retry'))
        .fontSize(15)
        .fontColor(Theme.ON_PRIMARY)
        .backgroundColor(Theme.PRIMARY)
        .height(40)
        .padding({ left: 24, right: 24 })
        .onClick(() => {
          this.reload();
        })
    }
    .width('100%')
    .height('100%')
    .padding({ left: 32, right: 32 })
    .justifyContent(FlexAlign.Center)
    .alignItems(HorizontalAlign.Center)
  }

  @Builder
  HeaderAction(symbol: Resource, label: Resource, tint: ResourceColor, onTap: () => void) {
    SymbolGlyph(symbol)
      .fontSize(20)
      .fontColor([tint])
      .width(44)
      .height(44)
      .accessibilityText(label)
      .onClick(() => {
        onTap();
      })
  }

  @Builder
  GroupHeader(group: ProxyGroupView) {
    Row({ space: 4 }) {
      // Name over selection: one line with `name > now` ran out of width and
      // cut the selected member off, which is the part worth reading.
      Column({ space: 2 }) {
        Text(group.name)
          .fontSize(16)
          .fontWeight(FontWeight.Medium)
          .fontColor(Theme.ON_PRIMARY_CONTAINER)
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
          .width('100%')

        if (group.now.length > 0) {
          Text(group.now)
            .fontSize(12)
            .fontColor(Theme.ON_PRIMARY_CONTAINER)
            .maxLines(1)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .width('100%')
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)
      .accessibilityText(group.now.length > 0
        ? I18n.format($r('app.string.i18n_proxy_group_header_with_now'), [group.name, group.now])
        : I18n.format($r('app.string.i18n_proxy_group_header_without_now'), [group.name]))

      this.HeaderAction(
        $r('sys.symbol.arrow_clockwise'),
        $r('app.string.i18n_proxy_group_header_url_test'),
        Theme.ON_PRIMARY_CONTAINER,
        () => {
          this.urlTestGroup(group);
        })

      this.HeaderAction(
        this.hidden.indexOf(group.name) >= 0 ? $r('sys.symbol.eye') : $r('sys.symbol.eye_slash'),
        this.hidden.indexOf(group.name) >= 0
          ? $r('app.string.i18n_proxy_group_header_set_visible')
          : $r('app.string.i18n_proxy_group_header_set_invisible'),
        Theme.ON_PRIMARY_CONTAINER,
        () => {
          this.toggleHidden(group);
        })
    }
    .width('100%')
    .padding({ left: 12, right: 4, top: 2, bottom: 2 })
    .borderRadius(Theme.RADIUM_SMALL)
    .backgroundColor(Theme.PRIMARY_CONTAINER)
    // `ListItemGroup` spaces the rows inside the group but leaves the header
    // glued to the first one; the margin is what separates a group from its
    // members.
    .margin({ bottom: MEMBER_GAP })
  }

  @Builder
  MemberCard(group: ProxyGroupView, proxy: ClashProxy) {
    Row() {
      Column({ space: 2 }) {
        Text(proxy.type)
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
        Text(proxy.name)
          .fontSize(15)
          .fontColor(Theme.ON_SURFACE)
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
        if (this.delayText(proxy).length > 0) {
          Text(this.delayText(proxy))
            .fontSize(12)
            .fontColor(this.delayColor(proxy))
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      SymbolGlyph($r('sys.symbol.arrow_clockwise'))
        .fontSize(20)
        .fontColor([this.testing.indexOf(proxy.name) >= 0 ? Theme.OUTLINE : Theme.PRIMARY])
        .width(44)
        .height(44)
        .accessibilityText($r('app.string.i18n_proxy_proxy_item_url_test'))
        .onClick(() => {
          this.urlTestMember(group, proxy);
        })
    }
    .width('100%')
    .padding({ left: 10, right: 4, top: 6, bottom: 6 })
    .borderRadius(Theme.RADIUM_SMALL)
    // A member sits on the container tone rather than on the page surface, and
    // the selected one is marked by a bar on its leading edge: a full fill in
    // the header's own blue made the chosen node look like a second group.
    .backgroundColor(group.now === proxy.name ? Theme.SECONDARY_CONTAINER : Theme.SURFACE_CONTAINER)
    .border(group.now === proxy.name
      ? { width: { left: 3 }, color: Theme.PRIMARY }
      : { width: 1, color: Theme.OUTLINE_VARIANT })
    .onClick(() => {
      this.selectMember(group, proxy);
    })
  }

  @Builder
  MemberRow(group: ProxyGroupView, row: ProxyRow) {
    Row({ space: 10 }) {
      Column() {
        this.MemberCard(group, row.left)
      }
      .layoutWeight(1)

      if (row.right !== null) {
        Column() {
          this.MemberCard(group, row.right as ClashProxy)
        }
        .layoutWeight(1)
      }
    }
    .width('100%')
    .padding({ left: MEMBER_INDENT, right: MEMBER_INDENT })
  }

  @Builder
  GroupListPanel() {
    Scroll() {
      Column() {
        ForEach(this.panelGroups, (group: ProxyGroupView) => {
          Text(group.name)
            .fontSize(15)
            .width('100%')
            .padding({ left: 10, right: 10, top: 12, bottom: 12 })
            .borderRadius(Theme.RADIUM_SMALL)
            .fontColor(this.panelColor(group.name))
            .backgroundColor(this.panelBackground(group.name))
            .maxLines(1)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .onClick(() => {
              this.openGroup(group.name);
            })
        }, (group: ProxyGroupView) => group.name)
      }
      .width('100%')
    }
    // Rows start at the top and the panel is only as tall as they need: a fixed
    // 60% sheet with one group read as an empty dialog over the list.
    .align(Alignment.Top)
    .scrollBar(BarState.Auto)
    .constraintSize({ maxHeight: this.panelMaxHeight })
    .width('70%')
    .padding(10)
    .margin({ top: TOOLBAR_HEIGHT + TOOLBAR_GAP, right: TOOLBAR_GAP })
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(Theme.SURFACE_CONTAINER)
    .border({ width: 1, color: Theme.OUTLINE_VARIANT })
  }

  @Builder
  ListSection() {
    List({ space: 12, scroller: this.scroller }) {
      ForEach(this.views, (group: ProxyGroupView) => {
        ListItemGroup({ header: this.GroupHeader(group), space: 6 }) {
          LazyForEach(group.source, (row: ProxyRow) => {
            ListItem() {
              this.MemberRow(group, row)
            }
          }, (row: ProxyRow) => row.key)
        }
      }, (group: ProxyGroupView) => group.revisionKey())
    }
    .width('100%')
    .layoutWeight(1)
    .sticky(StickyStyle.Header)
    .scrollBar(BarState.Off)
    // Bottom inset for the floating tab island, which overlaps the page.
    .padding({ left: 16, right: 16, top: 4, bottom: 96 })
    .onScrollIndex((start: number) => {
      if (start !== this.firstVisible) {
        this.firstVisible = start;
      }
    })
  }

  build() {
    Stack({ alignContent: Alignment.TopEnd }) {
      Column() {
        this.HeaderSection()

        if (this.loadError.length > 0) {
          this.ErrorSection()
        } else if (this.views.length === 0) {
          this.EmptySection()
        } else {
          this.ListSection()
        }
      }
      .width('100%')
      .height('100%')

      if (this.showGroupList && this.panelGroups.length > 0) {
        // The panel floats over the list, so everything outside it takes the
        // tap and closes it; a member underneath must not be selected instead.
        Column()
          .width('100%')
          .height('100%')
          .backgroundColor(Theme.SCRIM)
          .onClick(() => {
            this.showGroupList = false;
          })

        this.GroupListPanel()
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor(Theme.SURFACE)
  }
}
