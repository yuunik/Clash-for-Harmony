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

  private isActive(profile: ClashProfile): boolean {
    return profile.id === this.activeId;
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
    const stamp = formatTimestamp(profile.attributes.updatedAt);
    const remote = (profile.attributes.remoteURL ?? '').length > 0;
    return remote
      ? I18n.format($r('app.string.i18n_profiles_updated_at_remote'), [stamp])
      : I18n.format($r('app.string.i18n_profiles_updated_at_local'), [stamp]);
  }

  private userInfoLabel(profile: ClashProfile): string {
    const info = profile.userInfo!;
    const used = info.upload + info.download;
    return `${Math.round(used / 1024 / 1024)} / ${Math.round(info.total / 1024 / 1024)} MB`;
  }

  @Builder
  ProfileCard(profile: ClashProfile) {
    Row() {
      Column({ space: 4 }) {
        Text(this.updatedLabel(profile))
          .fontSize(11)
          .fontColor(this.isActive(profile) ? Theme.ON_SECONDARY_CONTAINER : Theme.ON_SURFACE_VARIANT)
        Text(profile.attributes.name)
          .fontSize(16)
          .fontWeight(FontWeight.Medium)
          .fontColor(this.isActive(profile) ? Theme.ON_SECONDARY_CONTAINER : Theme.ON_SURFACE)
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
        if (profile.userInfo !== undefined && profile.userInfo !== null) {
          Text(this.userInfoLabel(profile))
            .fontSize(11)
            .fontColor(this.isActive(profile) ? Theme.ON_SECONDARY_CONTAINER : Theme.ON_SURFACE_VARIANT)
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Image($r('app.media.ic_more'))
        .width(20)
        .height(20)
        .fillColor(this.isActive(profile) ? Theme.ON_SECONDARY_CONTAINER : Theme.ON_SURFACE_VARIANT)
        .padding(6)
        .onClick(() => {
          this.selected = profile;
          this.showOptions = true;
        })
    }
    .width('100%')
    .padding(12)
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(this.isActive(profile) ? Theme.SECONDARY_CONTAINER : Theme.SURFACE)
    .border(this.isActive(profile)
      ? { width: 0 }
      : { width: 1, color: Theme.PRIMARY_CONTAINER })
    .onClick(() => {
      this.selectProfile(profile);
    })
  }

  @Builder
  NewProfileCard() {
    Row({ space: 8 }) {
      Image($r('app.media.ic_add'))
        .width(28)
        .height(28)
        .fillColor(Theme.SECONDARY)
      Text($r('app.string.i18n_profiles_new_profile'))
        .fontSize(16)
        .fontColor(Theme.ON_SURFACE)
    }
    .width('100%')
    .padding({ left: 20, right: 20, top: 15, bottom: 15 })
    .borderRadius(Theme.RADIUM_MEDIUM)
    .border({ width: 1, color: Theme.SECONDARY })
    .backgroundColor(Theme.SURFACE)
    .onClick(() => {
      this.showCreator = true;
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
      }
    })
  }

  @Builder
  EditorSheet() {
    ProfileEditor({
      sessionId: this.editingSessionId,
      onClosed: () => {
        this.showEditor = false;
      },
      onStored: () => {
        this.showEditor = false;
        this.reload();
      }
    })
  }

  private openEditor(sessionId: string): void {
    this.editingSessionId = sessionId;
    this.showEditor = true;
  }

  /**
   * Opens the editor for an existing profile.
   *
   * The core keeps every edit in a scratch session; the reference client
   * creates one with the `Edit` type and the id of the edited profile.
   */
  private async editProfile(profile: ClashProfile): Promise<void> {
    this.showOptions = false;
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
      this.getUIContext().getPromptAction().showToast({
        message: I18n.format($r('app.string.i18n_profiles_status_errors_select'), [err.message]),
        duration: 3000
      });
    }
  }

  build() {
    Scroll() {
      Grid() {
        GridItem() {
          this.NewProfileCard()
        }

        ForEach(this.profiles, (profile: ClashProfile) => {
          GridItem() {
            this.ProfileCard(profile)
          }
        })
      }
      .columnsTemplate('1fr 1fr')
      .columnsGap(10)
      .rowsGap(10)
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 24 })
    }
    .width('100%')
    .height('100%')
    .scrollBar(BarState.Off)
    .backgroundColor(Theme.SURFACE)
    .bindSheet($$this.showOptions, this.OptionsDialog(), {
      height: '46%',
      showClose: false,
      title: { title: $r('app.string.i18n_profiles_options_title') }
    })
    .bindSheet($$this.showCreator, this.CreatorSheet(), {
      height: '52%',
      showClose: true,
      title: { title: $r('app.string.i18n_profiles_create_profile_title') }
    })
    .bindSheet($$this.showEditor, this.EditorSheet(), {
      height: '90%',
      showClose: true,
      title: { title: $r('app.string.i18n_profiles_edit_profile_title') }
    })
  }
}
