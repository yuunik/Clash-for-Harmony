import { bundleManager } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';
import { Theme } from '../common/Theme';
import { I18n } from '../common/I18n';
import { BUNDLE_NAME } from '../common/Constants';

/**
 * Access control package editor, mirroring the Android `AllPackagesPage`.
 *
 * HarmonyOS does not allow a normal application to enumerate every installed
 * bundle, so the packages are entered by hand and validated against the
 * bundle manager. The packages that are already configured are kept even when
 * the application is not installed any more, so the configuration is never
 * silently dropped.
 */
@Component
export struct PackagePicker {
  /** The packages that are currently selected. */
  @Prop selected: string[] = [];
  /** Invoked with the new selection when the picker is closed. */
  onConfirm: (packages: string[]) => void = () => {};
  /** Invoked when the picker is dismissed. */
  onCancel: () => void = () => {};

  @State private picked: string[] = [];
  @State private draft: string = '';
  @State private error: string = '';

  aboutToAppear(): void {
    this.picked = this.selected.slice();
  }

  /**
   * Validates the entered bundle name and adds it to the selection.
   */
  private async addPackage(): Promise<void> {
    const bundleName = this.draft.trim();
    if (bundleName.length === 0) {
      return;
    }
    if (bundleName === BUNDLE_NAME) {
      this.error = I18n.text(
        $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_self'));
      return;
    }
    if (this.picked.indexOf(bundleName) >= 0) {
      this.error = I18n.text(
        $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_duplicated'));
      return;
    }
    try {
      await bundleManager.getBundleInfo(bundleName, bundleManager.BundleFlag.GET_BUNDLE_INFO_DEFAULT);
      this.error = '';
      this.picked = this.picked.concat([bundleName]);
      this.draft = '';
    } catch (error) {
      const err = error as BusinessError;
      console.warn(`Failed to look up ${bundleName}: ${err.code} ${err.message}`);
      this.error = I18n.format(
        $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_not_found'),
        [bundleName]);
    }
  }

  private removePackage(bundleName: string): void {
    this.picked = this.picked.filter((name: string) => name !== bundleName);
  }

  @Builder
  PackageRow(bundleName: string) {
    Row({ space: 12 }) {
      Text(bundleName)
        .fontSize(15)
        .fontColor(Theme.ON_SURFACE)
        .layoutWeight(1)
        .maxLines(1)
        .textOverflow({ overflow: TextOverflow.Ellipsis })

      SymbolGlyph($r('sys.symbol.trash'))
        .fontSize(20)
        .fontColor([Theme.ERROR])
        .width(44)
        .height(44)
        .accessibilityText($r('app.string.i18n_settings_preference_delete'))
        .onClick(() => {
          this.removePackage(bundleName);
        })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 10, bottom: 10 })
    .backgroundColor(Theme.SURFACE)
  }

  @Builder
  Content() {
    Column({ space: 8 }) {
      Row({ space: 8 }) {
        TextInput({
          placeholder: $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_hint'),
          text: this.draft
        })
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((value: string) => {
            this.draft = value;
          })
          .onSubmit(() => {
            this.addPackage();
          })

        Button(I18n.text($r('app.string.i18n_components_popups_ok')))
          .fontSize(14)
          .backgroundColor(Theme.PRIMARY)
          .onClick(() => {
            this.addPackage();
          })
      }
      .width('100%')

      if (this.error.length > 0) {
        Text(this.error)
          .fontSize(12)
          .fontColor(Theme.ERROR)
          .width('100%')
      }

      Text(I18n.text(
        $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_self')))
        .fontSize(11)
        .fontColor(Theme.ON_SURFACE_VARIANT)
        .width('100%')

      if (this.picked.length === 0) {
        Text(I18n.text(
          $r('app.string.i18n_settings_inbounds_vpn_access_control_packages_picker_empty')))
          .fontSize(13)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .width('100%')
          .padding(16)
      } else {
        List() {
          ForEach(this.picked, (bundleName: string) => {
            ListItem() {
              this.PackageRow(bundleName)
            }
          })
        }
        .width('100%')
        .layoutWeight(1)
        .scrollBar(BarState.Off)
      }

      Row({ space: 12 }) {
        Button(I18n.text($r('app.string.i18n_components_popups_cancel')))
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .fontColor(Theme.ON_SURFACE)
          .onClick(() => {
            this.onCancel();
          })

        Button(I18n.text($r('app.string.i18n_components_popups_ok')))
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.PRIMARY)
          .onClick(() => {
            this.onConfirm(this.picked);
          })
      }
      .width('100%')
    }
    .width('100%')
    .height('100%')
    .padding(16)
  }

  build() {
    this.Content()
  }
}
