import { common } from '@kit.AbilityKit';
import { CoreService } from '../service/CoreService';
import { I18n } from '../common/I18n';
import { Feedback } from '../common/Feedback';
import { Theme } from '../common/Theme';
import { ProfileFiles } from '../common/ProfileFiles';
import { ClashSessionSpec } from '../model/ClashModels';

/** Creation type, mirroring the Android `CreateSpec` variants. */
export class ProfileCreateType {
  static readonly REMOTE: string = 'remote';
  static readonly LOCAL: string = 'local';
}

/**
 * Create-profile panel, mirroring the Android `CreatePage`.
 *
 * Two creation types are supported, matching the reference client:
 *   - Remote: the core downloads the configuration from the given link.
 *   - Local:  the picked file is gzip-compressed and uploaded to the core.
 */
@Component
export struct ProfileCreator {
  /** Invoked with the created session id so the caller can open the editor. */
  onCreated: (sessionId: string) => void = () => {};
  /** Invoked when the user dismisses the panel. */
  onCancelled: () => void = () => {};

  @State private createType: string = ProfileCreateType.REMOTE;
  @State private remoteUrl: string = '';
  @State private localUri: string = '';
  @State private busy: boolean = false;
  @State private progressText: string = '';

  private core: CoreService = CoreService.get();

  private urlValid(): boolean {
    const url = this.remoteUrl.trim();
    if (url.length === 0) {
      return false;
    }
    return url.indexOf('://') > 0;
  }

  private submittable(): boolean {
    if (this.busy) {
      return false;
    }
    if (this.createType === ProfileCreateType.REMOTE) {
      return this.urlValid();
    }
    return this.localUri.length > 0;
  }

  private async pickLocalFile(): Promise<void> {
    try {
      const context = this.getUIContext().getHostContext();
      if (context === undefined) {
        return;
      }
      const uri = await ProfileFiles.pickDocument(context as common.Context, []);
      if (uri.length > 0) {
        this.localUri = uri;
      }
    } catch (error) {
      Feedback.error(this.getUIContext(), I18n.format(
        $r('app.string.i18n_profiles_edit_profile_errors_download_resource'),
        [ProfileFiles.describe(error)]));
    }
  }

  private async submit(): Promise<void> {
    if (!this.submittable()) {
      return;
    }
    this.busy = true;
    this.progressText = I18n.text($r('app.string.i18n_profiles_edit_profile_status_download_resource'));
    try {
      const spec = await this.buildSpec();
      const session = await this.core.store.createSession(spec);
      this.busy = false;
      this.progressText = '';
      this.onCreated(session.sessionId);
    } catch (error) {
      this.busy = false;
      this.progressText = '';
      Feedback.error(this.getUIContext(), I18n.format(
        $r('app.string.i18n_profiles_edit_profile_errors_download_resource'),
        [ProfileFiles.describe(error)]));
    }
  }

  private async buildSpec(): Promise<ClashSessionSpec> {
    if (this.createType === ProfileCreateType.REMOTE) {
      this.progressText = I18n.text(
        $r('app.string.i18n_profiles_edit_profile_status_downloading_resource'));
      return {
        type: 'NewURL',
        url: this.remoteUrl.trim(),
        profileId: null,
        fileName: null,
        fileContent: null
      };
    }
    this.progressText = I18n.text($r('app.string.i18n_profiles_edit_profile_status_upload_resource'));
    const bytes = await ProfileFiles.readBytes(this.localUri);
    const content = await ProfileFiles.encodeUpload(bytes);
    return {
      type: 'NewFile',
      url: null,
      profileId: null,
      fileName: ProfileFiles.displayName(this.localUri),
      fileContent: content
    };
  }

  @Builder
  TypeOption(type: string, title: ResourceStr, note: ResourceStr) {
    Row({ space: 12 }) {
      Column({ space: 4 }) {
        Text(title)
          .fontSize(16)
          .fontWeight(FontWeight.Medium)
          .fontColor(Theme.ON_SURFACE)
        Text(note)
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      if (this.createType === type) {
        SymbolGlyph($r('sys.symbol.checkmark'))
          .fontSize(20)
          .fontColor([Theme.PRIMARY])
      }
    }
    .width('100%')
    .padding(16)
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(this.createType === type ? Theme.PRIMARY_CONTAINER : Theme.SURFACE)
    .border({ width: 1, color: this.createType === type ? Theme.PRIMARY : Theme.OUTLINE_VARIANT })
    .onClick(() => {
      this.createType = type;
    })
  }

  @Builder
  LocalPicker() {
    Row({ space: 12 }) {
      Column({ space: 4 }) {
        Text(this.localUri.length > 0
          ? ProfileFiles.displayName(this.localUri)
          : I18n.text($r('app.string.i18n_profiles_create_profile_open')))
          .fontSize(15)
          .fontColor(Theme.ON_SURFACE)
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
        Text(I18n.text($r('app.string.i18n_profiles_create_profile_type_local_note')))
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Button(I18n.text($r('app.string.i18n_profiles_create_profile_pick')))
        .fontSize(13)
        .backgroundColor(Theme.PRIMARY)
        .onClick(() => {
          this.pickLocalFile();
        })
    }
    .width('100%')
    .padding(16)
    .borderRadius(Theme.RADIUM_MEDIUM)
    .backgroundColor(Theme.SURFACE_CONTAINER)
  }

  build() {
    Column({ space: 12 }) {
      Text(I18n.text($r('app.string.i18n_profiles_create_profile_select_profile_type')))
        .fontSize(13)
        .fontColor(Theme.ON_SURFACE_VARIANT)
        .width('100%')

      this.TypeOption(
        ProfileCreateType.REMOTE,
        $r('app.string.i18n_profiles_create_profile_type_remote'),
        $r('app.string.i18n_profiles_create_profile_type_remote_note')
      )

      // Both types are offered; drawing only the remote one made the local file
      // path unreachable, because nothing could switch `createType` to it.
      this.TypeOption(
        ProfileCreateType.LOCAL,
        $r('app.string.i18n_profiles_create_profile_type_local'),
        $r('app.string.i18n_profiles_create_profile_type_local_note')
      )

      if (this.createType === ProfileCreateType.REMOTE) {
        TextInput({
          placeholder: $r('app.string.i18n_profiles_create_profile_link'),
          text: this.remoteUrl
        })
          .width('100%')
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((value: string) => {
            this.remoteUrl = value;
          })
      } else {
        this.LocalPicker()
      }

      if (this.busy) {
        Row({ space: 8 }) {
          LoadingProgress()
            .width(18)
            .height(18)
            .color(Theme.PRIMARY)
          Text(this.progressText)
            .fontSize(12)
            .fontColor(Theme.ON_SURFACE_VARIANT)
        }
        .width('100%')
      }

      Row({ space: 12 }) {
        Button(I18n.text($r('app.string.i18n_profiles_create_profile_cancel')))
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .fontColor(Theme.ON_SURFACE)
          .onClick(() => {
            this.onCancelled();
          })

        Button(I18n.text($r('app.string.i18n_profiles_create_profile_submit')))
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.PRIMARY)
          .enabled(this.submittable())
          .onClick(() => {
            this.submit();
          })
      }
      .width('100%')
    }
    .width('100%')
    .padding(16)
  }
}
