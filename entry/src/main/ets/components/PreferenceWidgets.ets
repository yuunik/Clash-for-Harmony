import { Theme } from '../common/Theme';
import {
  HdsListItemCard,
  SuffixSwitch,
  SuffixArrow,
  SuffixTextAndArrow
} from '@kit.UIDesignKit';

export interface SelectorOption {
  label: ResourceStr;
  summary: ResourceStr;
}

/**
 * Switch preference row, matching the Android `Switch` preference widget.
 *
 * Rendered with the HDS structured list-item card; the public props and the
 * `onValueChange` callback are kept unchanged.
 */
@Component
export struct SwitchPreference {
  @Prop title: ResourceStr = '';
  @Prop summary: ResourceStr = '';
  @Prop isEnabled: boolean = true;
  @Prop value: boolean = false;
  onValueChange: (value: boolean) => void = () => {};

  build() {
    HdsListItemCard({
      textItem: {
        primaryText: { text: this.title },
        secondaryText: this.summary !== '' ? { text: this.summary } : undefined
      },
      suffixItem: new SuffixSwitch({
        isCheck: this.value,
        enable: this.isEnabled,
        selectColor: Theme.PRIMARY,
        onChange: (next: boolean) => {
          this.onValueChange(next);
        }
      }),
      enable: this.isEnabled,
      cardBackgroundColor: Theme.SURFACE
    })
  }
}

/**
 * Selector preference row, matching the Android `Selector` preference widget.
 * Tapping opens a sheet with the available options.
 */
@Component
export struct SelectorPreference {
  @Prop title: ResourceStr = '';
  @Prop summary: ResourceStr = '';
  @Prop options: SelectorOption[] = [];
  @Prop selectedIndex: number = -1;
  @Prop isEnabled: boolean = true;
  onSelectedIndex: (index: number) => void = () => {};

  @State private showSheet: boolean = false;

  private selectedLabel(): ResourceStr {
    if (this.selectedIndex >= 0 && this.selectedIndex < this.options.length) {
      return this.options[this.selectedIndex].label;
    }
    return '';
  }

  build() {
    HdsListItemCard({
      textItem: {
        primaryText: { text: this.title },
        secondaryText: this.summary !== '' ? { text: this.summary } : undefined
      },
      suffixItem: new SuffixTextAndArrow(
        { text: this.selectedLabel() },
        { color: Theme.OUTLINE }
      ),
      enable: this.isEnabled,
      cardBackgroundColor: Theme.SURFACE,
      onClick: () => {
        if (this.isEnabled) {
          this.showSheet = true;
        }
      }
    })
    .bindSheet($$this.showSheet, this.buildSelectorSheet(), {
      height: SheetSize.LARGE,
      showClose: true,
      title: { title: this.title }
    })
  }

  @Builder
  buildSelectorSheet() {
    List() {
      ForEach(this.options, (option: SelectorOption, index: number) => {
        ListItem() {
          Row() {
            Column({ space: 2 }) {
              Text(option.label)
                .fontSize(16)
                .fontColor(Theme.ON_SURFACE)
              if (option.summary !== '') {
                Text(option.summary)
                  .fontSize(12)
                  .fontColor(Theme.ON_SURFACE_VARIANT)
              }
            }
            .alignItems(HorizontalAlign.Start)
            .layoutWeight(1)

            if (index === this.selectedIndex) {
              SymbolGlyph($r('sys.symbol.checkmark'))
                .fontSize(20)
                .fontColor([Theme.PRIMARY])
                .accessibilityLevel('no')
            }
          }
          .width('100%')
          .padding(16)
          .onClick(() => {
            this.onSelectedIndex(index);
            this.showSheet = false;
          })
        }
      })
    }
    .width('100%')
    .height('100%')
  }
}

/**
 * Text field preference row, matching the Android `TextField` preference widget.
 *
 * The card has no HDS slot for an inline input field, so the text editor keeps
 * its native layout while the surrounding surface still follows the theme.
 */
@Component
export struct TextFieldPreference {
  @Prop title: ResourceStr = '';
  @Prop summary: ResourceStr = '';
  @Prop placeholder: ResourceStr = '';
  @Prop numeric: boolean = false;
  @Prop isEnabled: boolean = true;
  @Prop value: string = '';
  onTextCommit: (value: string) => void = () => {};

  @State private draft: string = '';

  aboutToAppear(): void {
    this.draft = this.value;
  }

  build() {
    Column({ space: 4 }) {
      Text(this.title)
        .fontSize(16)
        .fontColor(this.isEnabled ? Theme.ON_SURFACE : Theme.OUTLINE)
      if (this.summary !== '') {
        Text(this.summary)
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
      }
      TextInput({
        placeholder: this.placeholder !== '' ? this.placeholder : this.title,
        text: this.draft
      })
        .type(this.numeric ? InputType.Number : InputType.Normal)
        .fontSize(15)
        .enabled(this.isEnabled)
        .backgroundColor(Theme.SURFACE_CONTAINER)
        .borderRadius(Theme.RADIUM_SMALL)
        .onChange((next: string) => {
          this.draft = next;
        })
        .onSubmit(() => {
          this.onTextCommit(this.draft);
        })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .backgroundColor(Theme.SURFACE)
  }
}

/**
 * Click-through preference row, matching the Android clickable preference
 * that opens another page (e.g. "Manage Providers", "BugReport").
 */
@Component
export struct LinkPreference {
  @Prop title: ResourceStr = '';
  @Prop summary: ResourceStr = '';
  onTap: () => void = () => {};

  build() {
    HdsListItemCard({
      textItem: {
        primaryText: { text: this.title },
        secondaryText: this.summary !== '' ? { text: this.summary } : undefined
      },
      suffixItem: new SuffixArrow({ color: Theme.OUTLINE }),
      cardBackgroundColor: Theme.SURFACE,
      onClick: () => {
        this.onTap();
      }
    })
  }
}

/**
 * Editable list of "name and value" pairs, matching the reference client's
 * two-field editors (proxy users, hosts entries).
 *
 * Entries are kept in the `name<separator>value` form the callers already use,
 * and a name that already exists replaces its value instead of adding a second
 * row: both editors describe a map, where a duplicate name is meaningless.
 */
@Component
export struct PairListPreference {
  @Prop title: ResourceStr = '';
  @Prop summary: ResourceStr = '';
  @Prop keyLabel: ResourceStr = '';
  @Prop valueLabel: ResourceStr = '';
  @Prop separator: string = '=';
  @Prop entries: string[] = [];
  onEntriesChange: (entries: string[]) => void = () => {};

  @State private showSheet: boolean = false;
  @State private draftKey: string = '';
  @State private draftValue: string = '';

  build() {
    HdsListItemCard({
      textItem: {
        primaryText: { text: this.title },
        secondaryText: this.summary !== '' ? { text: this.summary } : undefined
      },
      suffixItem: new SuffixArrow({ color: Theme.OUTLINE }),
      cardBackgroundColor: Theme.SURFACE,
      onClick: () => {
        this.draftKey = '';
        this.draftValue = '';
        this.showSheet = true;
      }
    })
    .bindSheet($$this.showSheet, this.buildEditor(), {
      height: SheetSize.LARGE,
      showClose: true,
      title: { title: this.title }
    })
  }

  @Builder
  buildEditor() {
    Column({ space: 12 }) {
      Row({ space: 8 }) {
        TextInput({ placeholder: this.keyLabel, text: this.draftKey })
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((next: string) => {
            this.draftKey = next;
          })

        Text(this.separator)
          .fontSize(15)
          .fontColor(Theme.OUTLINE)

        TextInput({ placeholder: this.valueLabel, text: this.draftValue })
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((next: string) => {
            this.draftValue = next;
          })
      }
      .width('100%')

      Button($r('app.string.i18n_settings_preference_new_item'))
        .fontSize(14)
        .width('100%')
        .backgroundColor(Theme.PRIMARY)
        .enabled(this.canAdd())
        .onClick(() => {
          this.addEntry();
        })

      List({ space: 4 }) {
        ForEach(this.entries, (entry: string) => {
          ListItem() {
            Row() {
              Column({ space: 2 }) {
                Text(PairListPreference.nameOf(entry, this.separator))
                  .fontSize(15)
                  .fontColor(Theme.ON_SURFACE)
                  .width('100%')
                Text(PairListPreference.valueOf(entry, this.separator))
                  .fontSize(13)
                  .fontColor(Theme.OUTLINE)
                  .width('100%')
              }
              .layoutWeight(1)
              .alignItems(HorizontalAlign.Start)

              SymbolGlyph($r('sys.symbol.trash'))
                .fontSize(20)
                .fontColor([Theme.ERROR])
                .width(44)
                .height(44)
                .accessibilityText($r('app.string.i18n_settings_preference_delete'))
                .onClick(() => {
                  const next = this.entries.filter((item: string) => item !== entry);
                  this.onEntriesChange(next);
                })
            }
            .width('100%')
            .padding(12)
            .backgroundColor(Theme.SURFACE_CONTAINER)
            .borderRadius(Theme.RADIUM_SMALL)
          }
        }, (entry: string) => entry)
      }
      .width('100%')
      .layoutWeight(1)
    }
    .width('100%')
    .height('100%')
    .padding(16)
  }

  private canAdd(): boolean {
    return this.draftKey.trim().length > 0 && this.draftValue.trim().length > 0;
  }

  private addEntry(): void {
    if (!this.canAdd()) {
      return;
    }
    const name = this.draftKey.trim();
    const next = this.entries.filter(
      (item: string) => PairListPreference.nameOf(item, this.separator) !== name);
    next.push(`${name}${this.separator}${this.draftValue.trim()}`);
    this.onEntriesChange(next);
    this.draftKey = '';
    this.draftValue = '';
  }

  private static nameOf(entry: string, separator: string): string {
    const index = entry.indexOf(separator);
    return index < 0 ? entry : entry.substring(0, index);
  }

  /** Everything after the first separator, so a value may contain it too. */
  private static valueOf(entry: string, separator: string): string {
    const index = entry.indexOf(separator);
    return index < 0 ? '' : entry.substring(index + separator.length);
  }
}

/**
 * Editable list preference, matching the Android `UniqueList` preference
 * widget: a summary line plus a sheet to add and remove entries.
 */
@Component
export struct UniqueListPreference {
  @Prop title: ResourceStr = '';
  @Prop summary: ResourceStr = '';
  @Prop itemLabel: ResourceStr = '';
  @Prop items: string[] = [];
  onItemsChange: (items: string[]) => void = () => {};

  @State private showSheet: boolean = false;
  @State private draft: string = '';

  build() {
    HdsListItemCard({
      textItem: {
        primaryText: { text: this.title },
        secondaryText: this.summary !== '' ? { text: this.summary } : undefined
      },
      suffixItem: new SuffixArrow({ color: Theme.OUTLINE }),
      cardBackgroundColor: Theme.SURFACE,
      onClick: () => {
        this.draft = '';
        this.showSheet = true;
      }
    })
    .bindSheet($$this.showSheet, this.buildEditor(), {
      height: SheetSize.LARGE,
      showClose: true,
      title: { title: this.title }
    })
  }

  @Builder
  buildEditor() {
    Column({ space: 12 }) {
      Row({ space: 8 }) {
        TextInput({
          placeholder: this.itemLabel !== '' ? this.itemLabel : this.title,
          text: this.draft
        })
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((next: string) => {
            this.draft = next;
          })

        Button($r('app.string.i18n_settings_preference_new_item'))
          .fontSize(14)
          .backgroundColor(Theme.PRIMARY)
          .onClick(() => {
            const value = this.draft.trim();
            if (value.length === 0) {
              return;
            }
            const next = this.items.slice();
            next.push(value);
            this.onItemsChange(next);
            this.draft = '';
          })
      }
      .width('100%')

      List({ space: 4 }) {
        ForEach(this.items, (item: string, index: number) => {
          ListItem() {
            Row() {
              Text(item)
                .fontSize(15)
                .fontColor(Theme.ON_SURFACE)
                .layoutWeight(1)
              SymbolGlyph($r('sys.symbol.trash'))
                .fontSize(20)
                .fontColor([Theme.ERROR])
                .width(44)
                .height(44)
                .accessibilityText($r('app.string.i18n_settings_preference_delete'))
                .onClick(() => {
                  const next = this.items.slice();
                  next.splice(index, 1);
                  this.onItemsChange(next);
                })
            }
            .width('100%')
            .padding(12)
            .backgroundColor(Theme.SURFACE_CONTAINER)
            .borderRadius(Theme.RADIUM_SMALL)
          }
        })
      }
      .width('100%')
      .layoutWeight(1)
    }
    .width('100%')
    .height('100%')
    .padding(16)
  }
}
