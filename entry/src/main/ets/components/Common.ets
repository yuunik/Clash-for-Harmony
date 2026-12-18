import { Theme } from '../common/Theme';

/**
 * Rounded surface block used for every card in the app, matching the
 * Android client's `FilledBlock` / `OutlineBlock` composables.
 */
@Component
export struct BlockCard {
  @Prop title: ResourceStr = '';
  @Prop filled: boolean = false;
  @Prop spacing: number = 12;
  @BuilderParam content: () => void;

  build() {
    Column({ space: this.spacing }) {
      if (this.title !== '') {
        Text(this.title)
          .fontSize(16)
          .fontWeight(FontWeight.Medium)
          .fontColor(this.filled ? Theme.ON_PRIMARY_CONTAINER : Theme.PRIMARY)
          .width('100%')
      }
      Column({ space: this.spacing }) {
        this.content()
      }
      .width('100%')
    }
    .width('100%')
    .padding(16)
    .borderRadius(Theme.RADIUM_LARGE)
    .backgroundColor(this.filled ? Theme.PRIMARY_CONTAINER : Theme.SURFACE)
    .border(this.filled ? { width: 0 } : { width: 1, color: Theme.OUTLINE_VARIANT })
  }
}

/** Label/value row used inside blocks, matching `StatusScope.item`. */
@Component
export struct LabelValueRow {
  @Prop label: ResourceStr = '';
  @Prop value: ResourceStr = '';
  @Prop valueColor: ResourceColor = Theme.ON_SURFACE;

  build() {
    Row() {
      Text(this.label)
        .fontSize(14)
        .fontColor(Theme.ON_SURFACE_VARIANT)
      Blank()
      Text(this.value)
        .fontSize(14)
        .fontColor(this.valueColor)
    }
    .width('100%')
  }
}

/** Centred empty-state message, matching the Android `Warning` composable. */
@Component
export struct EmptyState {
  @Prop message: ResourceStr = '';

  build() {
    Column({ space: 8 }) {
      Text(this.message)
        .fontSize(15)
        .fontColor(Theme.ON_SURFACE_VARIANT)
        .textAlign(TextAlign.Center)
    }
    .width('100%')
    .padding(32)
    .justifyContent(FlexAlign.Center)
    .alignItems(HorizontalAlign.Center)
  }
}

/** Section heading used by the settings pages, matching `Category` headers. */
@Component
export struct SectionHeader {
  @Prop title: ResourceStr = '';

  build() {
    Text(this.title)
      .fontSize(14)
      .fontWeight(FontWeight.Medium)
      .fontColor(Theme.PRIMARY)
      .width('100%')
      .padding({ left: Theme.PAGE_PADDING, top: 16, bottom: 8 })
  }
}
