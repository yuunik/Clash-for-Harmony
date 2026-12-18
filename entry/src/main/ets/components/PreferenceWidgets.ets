import { Theme } from '../common/Theme';

export interface SelectorOption {
  label: ResourceStr;
  summary: ResourceStr;
}

/**
 * Switch preference row, matching the Android `Switch` preference widget.
 */
@Component
export struct SwitchPreference {
  @Prop title: ResourceStr = '';
  @Prop summary: ResourceStr = '';
  @Prop isEnabled: boolean = true;
  @Prop value: boolean = false;
  onValueChange: (value: boolean) => void = () => {};

  build() {
    Row() {
      Column({ space: 2 }) {
        Text(this.title)
          .fontSize(16)
          .fontColor(this.isEnabled ? Theme.ON_SURFACE : Theme.OUTLINE)
        if (this.summary !== '') {
          Text(this.summary)
            .fontSize(12)
            .fontColor(Theme.ON_SURFACE_VARIANT)
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Toggle({ type: ToggleType.Switch, isOn: this.value })
        .enabled(this.isEnabled)
        .selectedColor(Theme.PRIMARY)
        .onChange((next: boolean) => {
          this.onValueChange(next);
        })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .backgroundColor(Theme.SURFACE)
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

  build() {
    Row() {
      Column({ space: 2 }) {
        Text(this.title)
          .fontSize(16)
          .fontColor(this.isEnabled ? Theme.ON_SURFACE : Theme.OUTLINE)
        if (this.summary !== '') {
          Text(this.summary)
            .fontSize(12)
            .fontColor(Theme.ON_SURFACE_VARIANT)
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Text(this.selectedIndex >= 0 && this.selectedIndex < this.options.length
        ? this.options[this.selectedIndex].label : '')
        .fontSize(14)
        .fontColor(Theme.PRIMARY)

      Image($r('app.media.ic_arrow_right'))
        .width(16)
        .height(16)
        .fillColor(Theme.OUTLINE)
        .margin({ left: 4 })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .backgroundColor(Theme.SURFACE)
    .onClick(() => {
      if (this.isEnabled) {
        this.showSheet = true;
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
              Image($r('app.media.ic_check'))
                .width(20)
                .height(20)
                .fillColor(Theme.PRIMARY)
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
    Row() {
      Column({ space: 2 }) {
        Text(this.title)
          .fontSize(16)
          .fontColor(Theme.PRIMARY)
        if (this.summary !== '') {
          Text(this.summary)
            .fontSize(12)
            .fontColor(Theme.ON_SURFACE_VARIANT)
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Image($r('app.media.ic_arrow_right'))
        .width(16)
        .height(16)
        .fillColor(Theme.OUTLINE)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .backgroundColor(Theme.SURFACE)
    .onClick(() => {
      this.onTap();
    })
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
    Row() {
      Column({ space: 2 }) {
        Text(this.title)
          .fontSize(16)
          .fontColor(Theme.ON_SURFACE)
        if (this.summary !== '') {
          Text(this.summary)
            .fontSize(12)
            .fontColor(Theme.ON_SURFACE_VARIANT)
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Image($r('app.media.ic_arrow_right'))
        .width(16)
        .height(16)
        .fillColor(Theme.OUTLINE)
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .backgroundColor(Theme.SURFACE)
    .onClick(() => {
      this.draft = '';
      this.showSheet = true;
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

        Button('Add')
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
              Image($r('app.media.ic_delete'))
                .width(20)
                .height(20)
                .fillColor(Theme.ERROR)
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
