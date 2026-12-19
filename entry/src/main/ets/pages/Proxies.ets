import { CoreService } from '../service/CoreService';
import { ClashProxy, ClashProxyType } from '../model/ClashModels';
import { Theme } from '../common/Theme';
import { formatDelay } from '../common/Format';

/**
 * Proxy page, mirroring the Android `ProxyBody`: a list of proxy groups with
 * sticky headers, per-proxy delay display and URL-test actions, plus a group
 * filter panel.
 */
@Component
export struct Proxy {
  @State private groups: ClashProxy[] = [];
  @State private members: ClashProxy[] = [];
  @State private currentGroup: string = '';
  @State private showGroupList: boolean = false;
  @State private testing: string[] = [];

  private core: CoreService = CoreService.get();

  aboutToAppear(): void {
    this.reload();
  }

  private async reload(): Promise<void> {
    try {
      this.groups = await this.core.getProxies();
      if (this.currentGroup.length === 0 && this.groups.length > 0) {
        await this.selectGroup(this.groups[0].name);
      } else if (this.currentGroup.length > 0) {
        await this.selectGroup(this.currentGroup);
      }
    } catch (error) {
      this.groups = [];
      this.members = [];
    }
  }

  private async selectGroup(name: string): Promise<void> {
    this.currentGroup = name;
    try {
      const group = await this.core.api.getProxy(name);
      this.members = group.proxies ?? [];
    } catch (error) {
      this.members = [];
    }
  }

  private isSelected(proxy: ClashProxy): boolean {
    return this.currentGroup === proxy.name;
  }

  private delayText(proxy: ClashProxy): string {
    const history = proxy.history;
    if (history === undefined || history.length === 0) {
      return '';
    }
    const last = history[history.length - 1];
    return formatDelay(last.delay, last.meanDelay);
  }

  private delayColor(proxy: ClashProxy): ResourceColor {
    const history = proxy.history;
    if (history === undefined || history.length === 0) {
      return Theme.ON_SURFACE_VARIANT;
    }
    const delay = history[history.length - 1].delay;
    if (delay <= 0) {
      return Theme.ERROR;
    }
    if (delay < 300) {
      return Theme.SUCCESS;
    }
    if (delay < 1000) {
      return '#E6A700';
    }
    return Theme.ERROR;
  }

  private async selectMember(proxy: ClashProxy): Promise<void> {
    if (!ClashProxyType.isGroup(this.currentGroupType())) {
      return;
    }
    try {
      await this.core.api.selectProxy(this.currentGroup, proxy.name);
      await this.selectGroup(this.currentGroup);
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({ message: err.message, duration: 3000 });
    }
  }

  private currentGroupType(): string {
    for (const group of this.groups) {
      if (group.name === this.currentGroup) {
        return group.type;
      }
    }
    return '';
  }

  private async urlTest(proxy: ClashProxy): Promise<void> {
    this.testing.push(proxy.name);
    try {
      const providers = proxy.providers;
      if (providers !== undefined && providers !== null && providers.length > 0) {
        for (const provider of providers) {
          await this.core.api.testProviderProxy(provider, proxy.name);
        }
      } else {
        await this.core.api.testProxyProvider(proxy.name);
      }
      await this.reload();
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({ message: err.message, duration: 3000 });
    } finally {
      this.testing = this.testing.filter((name: string) => name !== proxy.name);
    }
  }

  private async urlTestAll(): Promise<void> {
    try {
      for (const group of this.groups) {
        const providers = group.providers;
        if (providers !== undefined && providers !== null) {
          for (const provider of providers) {
            await this.core.api.testProxyProvider(provider);
          }
        }
      }
      await this.reload();
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({ message: err.message, duration: 3000 });
    }
  }

  /**
   * Empty state of the proxy page: the reference client renders a single
   * slate chip labelled "No Group" in the middle of the page.
   */
  @Builder
  EmptyChip() {
    Text($r('app.string.i18n_proxy_no_group'))
      .fontSize(15)
      .fontColor(Theme.ON_SECONDARY)
      .backgroundColor(Theme.CHIP_BACKGROUND)
      .borderRadius(6)
      .padding({ left: 16, right: 16, top: 8, bottom: 8 })
  }

  @Builder
  GroupHeader(group: ClashProxy) {
    Row() {
      Text(this.headerLabel(group))
        .fontSize(16)
        .fontWeight(FontWeight.Medium)
        .fontColor(Theme.ON_PRIMARY_CONTAINER)
        .layoutWeight(1)
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })

      SymbolGlyph($r('sys.symbol.arrow_clockwise'))
        .fontSize(20)
        .fontColor([Theme.ON_PRIMARY_CONTAINER])
        .padding(4)
        .onClick(() => {
          this.urlTest(group);
        })
    }
    .width('100%')
    .padding(10)
    .borderRadius(Theme.RADIUM_SMALL)
    .backgroundColor(Theme.PRIMARY_CONTAINER)
  }

  private headerLabel(group: ClashProxy): string {
    const now = group.now;
    if (now !== undefined && now !== null && now.length > 0) {
      return `${group.name} > ${now}`;
    }
    return group.name;
  }

  @Builder
  GroupHeaderBuilder() {
    this.GroupHeader(this.currentGroupProxy())
  }

  @Builder
  MemberItem(proxy: ClashProxy) {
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
        .padding(4)
        .onClick(() => {
          this.urlTest(proxy);
        })
    }
    .width('100%')
    .padding(10)
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(this.isSelected(proxy) ? Theme.SECONDARY_CONTAINER : Theme.SURFACE)
    .border(this.isSelected(proxy)
      ? { width: 0 }
      : { width: 1, color: Theme.SECONDARY_CONTAINER })
    .onClick(() => {
      this.selectMember(proxy);
    })
  }

  @Builder
  GroupListPanel() {
    Column({ space: 4 }) {
      Scroll() {
        Column({ space: 2 }) {
          ForEach(this.groups, (group: ClashProxy) => {
            Row() {
              Text(group.name)
                .fontSize(15)
                .fontColor(this.currentGroup === group.name ? Theme.ON_SECONDARY_CONTAINER : Theme.ON_SURFACE)
                .layoutWeight(1)
                .maxLines(1)
                .textOverflow({ overflow: TextOverflow.Ellipsis })
            }
            .width('100%')
            .padding({ left: 10, right: 10, top: 8, bottom: 8 })
            .borderRadius(Theme.RADIUM_SMALL)
            .backgroundColor(this.currentGroup === group.name ? Theme.SECONDARY_CONTAINER : Theme.SURFACE)
            .onClick(() => {
              this.selectGroup(group.name);
              this.showGroupList = false;
            })
          }, (group: ClashProxy) => group.name)
        }
        .width('100%')
      }
      .layoutWeight(1)
    }
    .width('100%')
    .height('100%')
    .padding(10)
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(Theme.SURFACE)
  }

  build() {
    Stack({ alignContent: Alignment.TopEnd }) {
      Column() {
        if (this.groups.length === 0) {
          Column() {
            this.EmptyChip()
          }
          .width('100%')
          .layoutWeight(1)
          .justifyContent(FlexAlign.Center)
          .alignItems(HorizontalAlign.Center)
        } else {
          List({ space: 8 }) {
            ListItemGroup({ header: this.GroupHeaderBuilder() }) {
              ForEach(this.members, (proxy: ClashProxy) => {
                ListItem() {
                  this.MemberItem(proxy)
                }
              }, (proxy: ClashProxy) => proxy.name)
            }
          }
          .width('100%')
          .layoutWeight(1)
          .sticky(StickyStyle.Header)
          .scrollBar(BarState.Off)
          .padding({ left: 16, right: 16, top: 12, bottom: 12 })
        }
      }
      .width('100%')
      .height('100%')

      Column({ space: 8 }) {
        if (this.showGroupList) {
          Column() {
            this.GroupListPanel()
          }
          .width('70%')
          .height('60%')
        }

        if (this.groups.length > 0) {
          SymbolGlyph($r('sys.symbol.list_bullet'))
            .fontSize(24)
            .fontColor([Theme.PRIMARY])
            .padding(8)
            .borderRadius(Theme.RADIUM_SMALL)
            .backgroundColor(Theme.SURFACE)
            .onClick(() => {
              this.showGroupList = !this.showGroupList;
            })
        }
      }
      .padding({ top: 12, right: 12 })
      .alignItems(HorizontalAlign.End)
    }
    .width('100%')
    .height('100%')
    .backgroundColor(Theme.SURFACE)
  }

  private currentGroupProxy(): ClashProxy {
    for (const group of this.groups) {
      if (group.name === this.currentGroup) {
        return group;
      }
    }
    return { name: this.currentGroup, type: 'Selector', udp: true, history: [] };
  }
}
