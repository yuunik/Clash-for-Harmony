import { CoreService } from '../service/CoreService';
import { ClashProfile } from '../model/ClashModels';
import { Theme } from '../common/Theme';
import { Feedback } from '../common/Feedback';
import { Clipboard } from '../service/Clipboard';
import { CoreErrors } from '../service/CoreErrors';
import { formatTimestamp } from '../common/Format';
import { I18n } from '../common/I18n';
import { Preferences, PreferenceKeys } from '../common/Preferences';
import { ProfileCreator } from '../components/ProfileCreator';
import { ProfileEditor } from '../components/ProfileEditor';

/**
 * Profiles page, mirroring the Android `ProfilesBody`: a list of profile cards
 * with a "New Profile" card, per-profile options, and the create flow.
 *
 * Phones get a single column so a card can be swiped away to delete it, which
 * is the gesture the reference client offers; wide windows keep the two-column
 * grid, where a horizontal swipe has no meaning.
 */
@Component
export struct Profiles {
  @State private profiles: ClashProfile[] = [];
  @State private activeId: string = '';
  @State private selected: ClashProfile | null = null;
  @State private showCreator: boolean = false;
  @State private showOptions: boolean = false;
  @State private showEditor: boolean = false;
  @State private editingSessionId: string = '';
  /**
   * Which of the three bottom sheets is open. A single `bindSheet` is attached
   * to the page root; ArkUI registers only one sheet per component, so the
   * content switches by this kind instead of chaining three `bindSheet` calls.
   */
  @State private sheetKind: string = '';
  /** Two-way bound visibility for the single attached `bindSheet`. */
  @State private sheetVisible: boolean = false;

  @State private loadError: string = '';
  /** Grid template; wide windows show two cards per row. */
  @State private columns: string = '1fr';
  /** Wide windows keep the two-column grid; phones get a list with swipe. */
  @State private wide: boolean = false;
  private core: CoreService = CoreService.get();

  aboutToAppear(): void {
    this.reload();
  }

  /** Two columns from the 600vp breakpoint the reference client uses. */
  private applyWidth(width: number): void {
    const next = width >= 600 ? '1fr 1fr' : '1fr';
    this.wide = width >= 600;
    if (next !== this.columns) {
      this.columns = next;
    }
  }

  private async reload(): Promise<void> {
    try {
      this.profiles = await this.core.getProfiles();
      this.loadError = '';
      // The selection survives restarts in preferences; the kernel only knows
      // the profile it loaded, which is empty while the tunnel is down.
      const stored = await Preferences.get().getString(PreferenceKeys.ACTIVE_PROFILE, '');
      const loaded = this.core.snapshot.status.profileId ?? '';
      this.activeId = stored.length > 0 ? stored : loaded;
    } catch (error) {
      const err = error as Error;
      this.profiles = [];
      this.loadError = CoreErrors.describe(err);
    }
  }

  private async selectProfile(profile: ClashProfile): Promise<void> {
    try {
      await this.core.store.selectProfile(profile.id);
      this.activeId = profile.id;
    } catch (error) {
      const err = error as Error;
      Feedback.error(this.getUIContext(), I18n.format(
        $r('app.string.i18n_profiles_status_errors_select'), [CoreErrors.describe(err)]));
    }
  }

  private async updateProfile(profile: ClashProfile): Promise<void> {
    try {
      await this.core.store.updateProfile(profile.id);
      await this.reload();
    } catch (error) {
      const err = error as Error;
      Feedback.error(this.getUIContext(), I18n.format(
        $r('app.string.i18n_profiles_status_errors_update'),
        [profile.attributes.name, CoreErrors.describe(err)]));
    }
  }

  private async deleteProfile(profile: ClashProfile): Promise<void> {
    try {
      await this.core.store.deleteProfile(profile.id);
      this.selected = null;
      this.closeSheet();
      await this.reload();
    } catch (error) {
      const err = error as Error;
      Feedback.error(this.getUIContext(), I18n.format(
        $r('app.string.i18n_profiles_status_errors_delete'), [CoreErrors.describe(err)]));
    }
  }

  private updatedLabel(profile: ClashProfile): string {
    const stamp = this.updatedDate(profile);
    const remote = (profile.attributes.remoteURL ?? '').length > 0;
    return remote
      ? I18n.format($r('app.string.i18n_profiles_updated_at_remote'), [stamp])
      : I18n.format($r('app.string.i18n_profiles_updated_at_local'), [stamp]);
  }

  /**
   * Formats the update time of a profile the way the reference client does:
   * `12/16/26`. The ISO-like output of `formatTimestamp` is rewritten into the
   * short date layout, and clock times (profiles updated during the current
   * day) fall back to the very same date.
   */
  private updatedDate(profile: ClashProfile): string {
    const stamp = formatTimestamp(profile.attributes.updatedAt);
    const parts = stamp.split('-');
    if (parts.length === 3) {
      return `${parseInt(parts[1], 10)}/${parseInt(parts[2], 10)}/${parts[0].substring(2)}`;
    }
    const date = new Date(profile.attributes.updatedAt);
    if (isNaN(date.getTime())) {
      return stamp;
    }
    return `${date.getMonth() + 1}/${date.getDate()}/${date.getFullYear() % 100}`;
  }

  @Builder
  ProfileCard(profile: ClashProfile, inUse: boolean) {
    Row() {
      Column({ space: 2 }) {
        Text(this.updatedLabel(profile))
          .fontSize(13)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
        Row({ space: 8 }) {
          Text(profile.attributes.name)
            .fontSize(20)
            .fontColor(Theme.ON_SURFACE)
            .maxLines(2)
            .textOverflow({ overflow: TextOverflow.Ellipsis })
            .layoutWeight(1)
          if (inUse) {
            Text($r('app.string.i18n_profiles_in_use'))
              .fontSize(12)
              .fontColor(Theme.ON_PRIMARY)
              .padding({ left: 8, right: 8, top: 2, bottom: 2 })
              .borderRadius(Theme.RADIUM_SMALL)
              .backgroundColor(Theme.PRIMARY)
              .margin({ right: 10 })
          }
        }
        .width('100%')
        .alignItems(VerticalAlign.Center)
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      SymbolGlyph($r('sys.symbol.more'))
        .fontSize(20)
        .fontColor([Theme.ON_SURFACE_VARIANT])
        .width(44)
        .height(44)
        .margin({ top: 10 })
        .accessibilityText($r('app.string.i18n_profiles_more'))
        .onClick(() => {
          this.selected = profile;
          this.showCreator = false;
          this.showEditor = false;
          this.sheetKind = 'options';
          this.showOptions = true;
          this.sheetVisible = true;
        })
    }
    .width('100%')
    .alignItems(VerticalAlign.Top)
    .padding(16)
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(Theme.SURFACE)
    .border({ width: inUse ? 2 : 1, color: inUse ? Theme.PRIMARY : Theme.OUTLINE_VARIANT })
    .onClick(() => {
      this.selectProfile(profile);
    })
  }

  /**
   * The swipe-to-delete affordance of a profile row.
   *
   * `HdsListItem`'s own swipe does not engage around a custom card builder
   * (verified on device: the row never moves), so the row uses the list's
   * `swipeAction` with the same delete look.
   */
  @Builder
  DeleteAction(profile: ClashProfile) {
    // The block is inset from the card edge: flush against it, its square
    // corner and the card's rounded corner read as one broken shape.
    Row() {
      // A Stack centres the glyph itself. Inside a fixed 44vp box the glyph
      // keeps its font baseline, so it reads a couple of vp high and left; the
      // block below is 64vp wide, which already exceeds the 44vp target.
      Stack() {
        SymbolGlyph($r('sys.symbol.trash'))
          .fontSize(22)
          .fontColor([Theme.ON_PRIMARY])
          .accessibilityText($r('app.string.i18n_profiles_options_delete'))
      }
      .width(64)
      .height('100%')
      .backgroundColor(Theme.ERROR)
      .borderRadius(Theme.RADIUM_MEDIUM)
      .onClick(() => {
        this.deleteProfile(profile);
      })
    }
    .height('100%')
    .padding({ left: 10, right: 2 })
  }

  @Builder
  NewProfileCard() {
    Column({ space: 12 }) {
      SymbolGlyph($r('sys.symbol.plus'))
        .fontSize(32)
        .fontColor([Theme.SECONDARY])
        .accessibilityLevel('no')
      Text($r('app.string.i18n_profiles_new_profile'))
        .fontSize(18)
        .fontColor(Theme.ON_SURFACE)
        .textAlign(TextAlign.Center)
    }
    .width('100%')
    .height(120)
    .justifyContent(FlexAlign.Center)
    .alignItems(HorizontalAlign.Center)
    .padding({ bottom: 16 })
    .borderRadius(Theme.RADIUM_MEDIUM)
    .border({ width: 1, color: Theme.OUTLINE_VARIANT })
    .backgroundColor(Theme.SURFACE)
    .onClick(() => {
      this.showOptions = false;
      this.showEditor = false;
      this.sheetKind = 'creator';
      this.showCreator = true;
      this.sheetVisible = true;
    })
  }

  @Builder
  OptionsDialog() {
    Column({ space: 8 }) {
      Button($r('app.string.i18n_profiles_options_edit'))
        .width('100%')
        .fontSize(15)
        .backgroundColor(Theme.PRIMARY)
        .onClick(() => {
          if (this.selected !== null) {
            this.editProfile(this.selected!);
          }
        })

      Button($r('app.string.i18n_profiles_options_update'))
        .width('100%')
        .fontSize(15)
        .backgroundColor(Theme.SECONDARY)
        .onClick(() => {
          if (this.selected !== null) {
            this.updateProfile(this.selected!);
          }
        })

      Button($r('app.string.i18n_profiles_options_copy_url'))
        .width('100%')
        .fontSize(15)
        .backgroundColor(Theme.SURFACE_CONTAINER)
        .fontColor(Theme.ON_SURFACE)
        .onClick(() => {
          this.copySelectedLink();
        })

      Button($r('app.string.i18n_profiles_options_delete'))
        .width('100%')
        .fontSize(15)
        .backgroundColor(Theme.ERROR)
        .onClick(() => {
          if (this.selected !== null) {
            this.deleteProfile(this.selected!);
          }
        })

      Button($r('app.string.i18n_components_popups_cancel'))
        .width('100%')
        .fontSize(15)
        .backgroundColor(Theme.SURFACE_CONTAINER)
        .fontColor(Theme.ON_SURFACE)
        .onClick(() => {
          this.closeSheet();
        })
    }
    .width('100%')
    .padding(16)
  }

  @Builder
  CreatorSheet() {
    ProfileCreator({
      onCreated: (sessionId: string) => {
        this.showCreator = false;
        this.openEditor(sessionId);
      },
      onCancelled: () => {
        this.closeSheet();
      }
    })
  }

  @Builder
  EditorSheet() {
    ProfileEditor({
      sessionId: this.editingSessionId,
      onClosed: () => {
        // Only the visibility changes here: the flags are cleared once the sheet
        // has actually gone, otherwise its content unmounts while it is still on
        // screen and the sheet is left blank.
        this.sheetVisible = false;
      },
      onStored: () => {
        this.sheetVisible = false;
        this.reload();
      }
    })
  }

  /**
   * Single sheet content: the active dialog is selected by the open flag.
   * Rendering order matches the open priority so a stale flag can't steal the
   * current dialog.
   */
  @Builder
  ActiveSheet() {
    if (this.showOptions) {
      this.OptionsDialog()
    } else if (this.showCreator) {
      this.CreatorSheet()
    } else if (this.showEditor) {
      this.EditorSheet()
    }
  }

  private sheetHeight(): string {
    if (this.sheetKind === 'creator') {
      return '52%';
    }
    if (this.sheetKind === 'editor') {
      return '90%';
    }
    return '46%';
  }

  private sheetShowClose(): boolean {
    return this.sheetKind !== 'options';
  }

  private sheetTitle(): ResourceStr {
    switch (this.sheetKind) {
      case 'creator':
        return $r('app.string.i18n_profiles_create_profile_title');
      case 'editor':
        return $r('app.string.i18n_profiles_edit_profile_title');
      default:
        return $r('app.string.i18n_profiles_options_title');
    }
  }

  /**
   * Hides the sheet without touching the open flags.
   *
   * Clearing a flag here unmounts the sheet content while the sheet is still
   * animating out, and the leftover frame stays on screen as an empty panel.
   * `onDisappear` resets the flags once the sheet is really gone.
   */
  private closeSheet(): void {
    this.sheetVisible = false;
  }

  private resetSheetFlags(): void {
    this.showOptions = false;
    this.showCreator = false;
    this.showEditor = false;
    this.sheetKind = '';
  }

  private openEditor(sessionId: string): void {
    this.editingSessionId = sessionId;
    this.showOptions = false;
    this.showCreator = false;
    this.sheetKind = 'editor';
    this.showEditor = true;
    this.sheetVisible = true;
  }

  /**
   * Puts the selected profile's subscription link on the clipboard.
   *
   * A local profile has no link, so its name is copied instead of nothing: the
   * user is usually trying to quote the profile somewhere.
   */
  private async copySelectedLink(): Promise<void> {
    const profile = this.selected;
    this.closeSheet();
    if (profile === null) {
      return;
    }
    const url: string = profile.attributes.remoteURL ?? '';
    const text: string = url.length > 0 ? url : profile.attributes.name;
    const copied: boolean = await Clipboard.copy(text);
    if (copied) {
      Feedback.info(this.getUIContext(), I18n.text($r('app.string.i18n_components_clipboard_copied')));
      return;
    }
    Feedback.error(this.getUIContext(), I18n.text($r('app.string.i18n_components_clipboard_failed')));
  }

  /**
   * Opens the editor for an existing profile.   *
   * The core keeps every edit in a scratch session; the reference client
   * creates one with the `Edit` type and the id of the edited profile.
   */
  private async editProfile(profile: ClashProfile): Promise<void> {
    this.showOptions = false;
    this.sheetVisible = false;
    try {
      const session = await this.core.store.createSession({
        type: 'Edit',
        url: null,
        profileId: profile.id,
        fileName: null,
        fileContent: null
      });
      this.openEditor(session.sessionId);
    } catch (error) {
      const err = error as Error;
      this.sheetVisible = false;
      this.resetSheetFlags();
      Feedback.error(this.getUIContext(), I18n.format(
        $r('app.string.i18n_profiles_status_errors_select'), [CoreErrors.describe(err)]));
    }
  }

  @Builder
  ErrorSection() {
    Column({ space: 10 }) {
      Text($r('app.string.i18n_components_popups_error'))
        .fontSize(15)
        .fontColor(Theme.ERROR)
      Text(this.loadError)
        .fontSize(13)
        .fontColor(Theme.ON_SURFACE_VARIANT)
        .maxLines(3)
        .textOverflow({ overflow: TextOverflow.Ellipsis })
      Button($r('app.string.i18n_components_popups_retry'))
        .fontSize(14)
        .backgroundColor(Theme.PRIMARY)
        .onClick(() => {
          this.loadError = '';
          this.reload();
        })
    }
    .width('100%')
    .alignItems(HorizontalAlign.Start)
    .padding(16)
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(Theme.SURFACE)
    .border({ width: 1, color: Theme.ERROR })
  }

  build() {
    Column({ space: 10 }) {
      if (this.loadError.length > 0) {
        this.ErrorSection()
      }

      if (this.wide) {
        Grid() {
          ForEach(this.profiles, (profile: ClashProfile) => {
            GridItem() {
              this.ProfileCard(profile, profile.id === this.activeId)
            }
          }, (profile: ClashProfile) => `${profile.id}-${profile.attributes.updatedAt}-${profile.id === this.activeId}`)

          GridItem() {
            this.NewProfileCard()
          }
        }
        .columnsTemplate(this.columns)
        .columnsGap(10)
        .rowsGap(10)
        .width('100%')
        .layoutWeight(1)
        .padding({ left: 16, right: 16, top: 12, bottom: 96 })
        .onAreaChange((oldValue: Area, newValue: Area) => {
          this.applyWidth(Number(newValue.width));
        })
      } else {
        // A single column on a phone is what makes swipe-to-delete possible;
        // the two-column grid above keeps the wide layout intact.
        List({ space: 10 }) {
          ForEach(this.profiles, (profile: ClashProfile) => {
            ListItem() {
              this.ProfileCard(profile, profile.id === this.activeId)
            }
            .swipeAction({ end: this.DeleteAction(profile) })
          }, (profile: ClashProfile) => `${profile.id}-${profile.attributes.updatedAt}-${profile.id === this.activeId}`)

          ListItem() {
            this.NewProfileCard()
          }
        }
        .width('100%')
        .layoutWeight(1)
        .padding({ left: 16, right: 16, top: 12, bottom: 96 })
        .scrollBar(BarState.Off)
        .onAreaChange((oldValue: Area, newValue: Area) => {
          this.applyWidth(Number(newValue.width));
        })
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor(Theme.SURFACE)
    .bindSheet($$this.sheetVisible, this.ActiveSheet(), {
      height: this.sheetHeight(),
      showClose: this.sheetShowClose(),
      title: { title: this.sheetTitle() },
      onDisappear: () => {
        this.resetSheetFlags();
      }
    })
  }
}
