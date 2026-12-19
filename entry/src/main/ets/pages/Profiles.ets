import { CoreService } from '../service/CoreService';
import { ClashProfile } from '../model/ClashModels';
import { Theme } from '../common/Theme';
import { formatTimestamp } from '../common/Format';
import { I18n } from '../common/I18n';
import { ProfileCreator } from '../components/ProfileCreator';
import { ProfileEditor } from '../components/ProfileEditor';

/**
 * Profiles page, mirroring the Android `ProfilesBody`: a responsive card grid
 * with a "New Profile" card, per-profile options, and the create flow.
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

  private core: CoreService = CoreService.get();

  aboutToAppear(): void {
    this.reload();
  }

  private async reload(): Promise<void> {
    try {
      this.profiles = await this.core.getProfiles();
      const status = this.core.snapshot.status;
      this.activeId = status.profileId ?? '';
      if (this.activeId.length === 0 && this.profiles.length > 0) {
        this.activeId = this.profiles[0].id;
      }
    } catch (error) {
      this.profiles = [];
    }
  }

  private async selectProfile(profile: ClashProfile): Promise<void> {
    try {
      await this.core.api.selectProfile(profile.id);
      this.activeId = profile.id;
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({
        message: I18n.format($r('app.string.i18n_profiles_status_errors_select'), [err.message]),
        duration: 3000
      });
    }
  }

  private async updateProfile(profile: ClashProfile): Promise<void> {
    try {
      await this.core.api.updateProfile(profile.id);
      await this.reload();
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({
        message: I18n.format($r('app.string.i18n_profiles_status_errors_update'),
          [profile.attributes.name, err.message]),
        duration: 3000
      });
    }
  }

  private async deleteProfile(profile: ClashProfile): Promise<void> {
    try {
      await this.core.api.deleteProfile(profile.id);
      this.selected = null;
      this.showOptions = false;
      this.sheetVisible = false;
      await this.reload();
    } catch (error) {
      const err = error as Error;
      this.getUIContext().getPromptAction().showToast({
        message: I18n.format($r('app.string.i18n_profiles_status_errors_delete'), [err.message]),
        duration: 3000
      });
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
  ProfileCard(profile: ClashProfile) {
    Row() {
      Column({ space: 2 }) {
        Text(this.updatedLabel(profile))
          .fontSize(13)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .maxLines(1)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
        Text(profile.attributes.name)
          .fontSize(20)
          .fontColor(Theme.ON_SURFACE)
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      SymbolGlyph($r('sys.symbol.more'))
        .fontSize(20)
        .fontColor([Theme.ON_SURFACE_VARIANT])
        .margin({ top: 22 })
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
    .border({ width: 1, color: Theme.OUTLINE_VARIANT })
    .onClick(() => {
      this.selectProfile(profile);
    })
  }

  @Builder
  NewProfileCard() {
    Column({ space: 12 }) {
      SymbolGlyph($r('sys.symbol.plus'))
        .fontSize(32)
        .fontColor([Theme.SECONDARY])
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
          this.showOptions = false;
          this.sheetVisible = false;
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
        this.showCreator = false;
        this.sheetVisible = false;
      }
    })
  }

  @Builder
  EditorSheet() {
    ProfileEditor({
      sessionId: this.editingSessionId,
      onClosed: () => {
        this.showEditor = false;
        this.sheetVisible = false;
      },
      onStored: () => {
        this.showEditor = false;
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
   * Opens the editor for an existing profile.
   *
   * The core keeps every edit in a scratch session; the reference client
   * creates one with the `Edit` type and the id of the edited profile.
   */
  private async editProfile(profile: ClashProfile): Promise<void> {
    this.showOptions = false;
    this.sheetVisible = false;
    try {
      const session = await this.core.api.createSession({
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
      this.getUIContext().getPromptAction().showToast({
        message: I18n.format($r('app.string.i18n_profiles_status_errors_select'), [err.message]),
        duration: 3000
      });
    }
  }

  build() {
    Scroll() {
      Column({ space: 10 }) {
        ForEach(this.profiles, (profile: ClashProfile) => {
          this.ProfileCard(profile)
        })

        this.NewProfileCard()
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 24 })
    }
    .width('100%')
    .height('100%')
    .scrollBar(BarState.Off)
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
