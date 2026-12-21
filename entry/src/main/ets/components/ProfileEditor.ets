import { common } from '@kit.AbilityKit';
import { CoreService } from '../service/CoreService';
import { I18n } from '../common/I18n';
import { Feedback } from '../common/Feedback';
import { Theme } from '../common/Theme';
import { ProfileFiles } from '../common/ProfileFiles';
import {
  ClashSessionAttributes, ClashSessionProviderDescriptor, ClashSessionProviderAll,
  ClashSessionProviderVehicleType, ClashSessionStoreStatus
} from '../model/ClashModels';

/** Auto update expression modes, mirroring the Android `AutoUpdateExpr.Mode`. */
export class AutoUpdateMode {
  static readonly DISABLED: string = 'Disabled';
  static readonly FIXED_INTERVAL: string = 'FixedInterval';
  static readonly DAILY: string = 'Daily';
  static readonly WEEKLY: string = 'Weekly';
  static readonly CRON: string = 'CronExpr';
}

/** Sub pages of the profile editor, mirroring the Android `Page` enum. */
export class EditorPage {
  static readonly BASIC: string = 'basic';
  static readonly AUTO_UPDATE: string = 'autoUpdate';
  static readonly PROVIDERS: string = 'providers';
}

/**
 * Profile editor, mirroring the Android `ProfileEditor`.
 *
 * Three sub pages are available:
 *   - Basic:      name, remote link and the main actions of the profile.
 *   - AutoUpdate: the update expression of the profile.
 *   - Providers:  the proxy / rule providers referenced by the configuration.
 */
@Component
export struct ProfileEditor {
  /** The session that is being edited. */
  @Prop @Watch('onSessionChanged') sessionId: string = '';
  /** Invoked when the editor is closed. */
  onClosed: () => void = () => {};
  /** Invoked after the profile has been stored successfully. */
  onStored: () => void = () => {};

  @State private page: string = EditorPage.BASIC;
  @State private name: string = '';
  @State private remoteUrl: string = '';
  @State private updateExpr: string = '';
  @State private autoUpdateMode: string = AutoUpdateMode.DISABLED;
  @State private autoUpdateInner: string = '';
  @State private providers: ClashSessionProviderDescriptor[] = [];
  @State private configText: string = '';
  @State private showConfig: boolean = false;
  @State private configEditable: boolean = false;
  @State private script: string = '';
  @State private editingScript: boolean = false;
  @State private busy: boolean = false;
  @State private progressText: string = '';

  private core: CoreService = CoreService.get();

  aboutToAppear(): void {
    this.load();
  }

  /** Reloads the editor when a different session is opened. */
  private onSessionChanged(): void {
    this.load();
  }

  private async load(): Promise<void> {
    try {
      const attributes: ClashSessionAttributes =
        await this.core.store.getSessionAttributes(this.sessionId);
      this.name = attributes.name;
      this.remoteUrl = attributes.remoteURL;
      this.updateExpr = attributes.updateExpr;
      this.applyAutoUpdateExpr(attributes.updateExpr);
    } catch (error) {
      // The editor keeps its defaults when the session cannot be read.
    }
    try {
      this.script = await this.core.store.getSessionScript(this.sessionId);
    } catch (error) {
      this.script = '';
    }
    await this.loadProviders();
  }

  private async loadProviders(): Promise<void> {
    try {
      const all: ClashSessionProviderAll = await this.core.store.getSessionProviders(this.sessionId);
      this.providers = all.providers ?? [];
    } catch (error) {
      this.providers = [];
    }
  }

  // ---- Auto update expression -------------------------------------------

  private applyAutoUpdateExpr(expr: string): void {
    const value = expr.trim();
    if (value.length === 0) {
      this.autoUpdateMode = AutoUpdateMode.DISABLED;
      this.autoUpdateInner = '';
      return;
    }
    if (value.startsWith('@every')) {
      this.autoUpdateMode = AutoUpdateMode.FIXED_INTERVAL;
      this.autoUpdateInner = value.substring('@every'.length).trim();
      return;
    }
    if (value === '@daily') {
      this.autoUpdateMode = AutoUpdateMode.DAILY;
      this.autoUpdateInner = '';
      return;
    }
    if (value === '@weekly') {
      this.autoUpdateMode = AutoUpdateMode.WEEKLY;
      this.autoUpdateInner = '';
      return;
    }
    this.autoUpdateMode = AutoUpdateMode.CRON;
    this.autoUpdateInner = value;
  }

  private composeAutoUpdateExpr(): string {
    switch (this.autoUpdateMode) {
      case AutoUpdateMode.FIXED_INTERVAL:
        return `@every ${this.autoUpdateInner.trim()}`;
      case AutoUpdateMode.DAILY:
        return '@daily';
      case AutoUpdateMode.WEEKLY:
        return '@weekly';
      case AutoUpdateMode.CRON:
        return this.autoUpdateInner.trim();
      default:
        return '';
    }
  }

  /** Validates the interval expression, matching `(\d+[smh])+`. */
  private intervalValid(): boolean {
    const expr = this.autoUpdateInner.trim();
    if (expr.length === 0) {
      return false;
    }
    return /(\d+[smh])+/.test(expr) && expr.replace(/(\d+[smh])/g, '').length === 0;
  }

  /** Validates the cron expression, matching the Android `CronExpr` pattern. */
  private cronValid(): boolean {
    const expr = this.autoUpdateInner.trim();
    if (expr.length === 0) {
      return false;
    }
    if (expr.startsWith('@')) {
      return /^@(annually|yearly|monthly|weekly|daily|hourly)$/.test(expr) ||
        /^@every (\d+(ns|us|µs|ms|s|m|h))+$/.test(expr);
    }
    const parts = expr.split(/\s+/).length;
    return parts >= 5 && parts <= 7;
  }

  private autoUpdateValid(): boolean {
    if (this.autoUpdateMode === AutoUpdateMode.FIXED_INTERVAL) {
      return this.intervalValid();
    }
    if (this.autoUpdateMode === AutoUpdateMode.CRON) {
      return this.cronValid();
    }
    return true;
  }

  // ---- Providers ---------------------------------------------------------

  private providerRequiresUpload(provider: ClashSessionProviderDescriptor): boolean {
    return provider.vehicleType === ClashSessionProviderVehicleType.FILE &&
      provider.length === 0;
  }

  private providerUploaded(provider: ClashSessionProviderDescriptor): boolean {
    return provider.vehicleType === ClashSessionProviderVehicleType.FILE &&
      provider.length > 0;
  }

  private providerWritable(provider: ClashSessionProviderDescriptor): boolean {
    return provider.vehicleType === ClashSessionProviderVehicleType.FILE;
  }

  private providerSummary(): ResourceStr {
    const pending = this.pendingUploadCount();
    if (pending === 0) {
      if (this.providers.length === 0) {
        return $r('app.string.i18n_profiles_edit_profile_providers_requires_upload_none');
      }
      return $r('app.string.i18n_profiles_edit_profile_providers_requires_upload_zero');
    }
    if (pending === 1) {
      return $r('app.string.i18n_profiles_edit_profile_providers_requires_upload_one');
    }
    return I18n.format(
      $r('app.string.i18n_profiles_edit_profile_providers_requires_upload_n'), [pending]);
  }

  private pendingUploadCount(): number {
    let count = 0;
    for (const provider of this.providers) {
      if (this.providerRequiresUpload(provider)) {
        count++;
      }
    }
    return count;
  }

  private providerDescription(provider: ClashSessionProviderDescriptor): ResourceStr {
    const isRule = provider.type === 'Rule';
    if (this.providerRequiresUpload(provider)) {
      return isRule
        ? $r('app.string.i18n_profiles_edit_profile_providers_description_rule_required')
        : $r('app.string.i18n_profiles_edit_profile_providers_description_proxy_required');
    }
    if (this.providerUploaded(provider)) {
      return isRule
        ? $r('app.string.i18n_profiles_edit_profile_providers_description_rule_uploaded')
        : $r('app.string.i18n_profiles_edit_profile_providers_description_proxy_uploaded');
    }
    return isRule
      ? $r('app.string.i18n_profiles_edit_profile_providers_description_rule_no_requires')
      : $r('app.string.i18n_profiles_edit_profile_providers_description_proxy_no_requires');
  }

  private async openProvider(provider: ClashSessionProviderDescriptor): Promise<void> {
    try {
      const content = await this.core.store.getSessionProvider(
        this.sessionId, provider.type, provider.name);
      this.configText = content;
      this.configEditable = this.providerWritable(provider);
      this.showConfig = true;
    } catch (error) {
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_upload_file'),
        ProfileFiles.describe(error));
    }
  }

  private async uploadProvider(provider: ClashSessionProviderDescriptor): Promise<void> {
    try {
      const context = this.getUIContext().getHostContext();
      if (context === undefined) {
        return;
      }
      const uri = await ProfileFiles.pickDocument(context as common.Context, []);
      if (uri.length === 0) {
        return;
      }
      this.busy = true;
      this.progressText = I18n.text(
        $r('app.string.i18n_profiles_edit_profile_status_uploading_resource'));
      const content = await ProfileFiles.readText(uri);
      await this.core.store.putSessionProvider(this.sessionId, provider.type, provider.name, content);
      this.busy = false;
      this.progressText = '';
      await this.loadProviders();
    } catch (error) {
      this.busy = false;
      this.progressText = '';
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_upload_file'),
        ProfileFiles.describe(error));
    }
  }

  // ---- Configuration -----------------------------------------------------

  private async openConfig(editable: boolean): Promise<void> {
    try {
      const content = await this.core.store.getSessionConfig(this.sessionId);
      this.configText = content;
      this.configEditable = editable;
      this.showConfig = true;
    } catch (error) {
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_update_config'),
        ProfileFiles.describe(error));
    }
  }

  private async uploadConfig(): Promise<void> {
    try {
      const context = this.getUIContext().getHostContext();
      if (context === undefined) {
        return;
      }
      const uri = await ProfileFiles.pickDocument(context as common.Context, []);
      if (uri.length === 0) {
        return;
      }
      this.busy = true;
      this.progressText = I18n.text(
        $r('app.string.i18n_profiles_edit_profile_status_uploading_resource'));
      const content = await ProfileFiles.readText(uri);
      await this.core.store.putSessionConfig(this.sessionId, content);
      this.busy = false;
      this.progressText = '';
    } catch (error) {
      this.busy = false;
      this.progressText = '';
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_upload_file'),
        ProfileFiles.describe(error));
    }
  }

  private async saveConfig(): Promise<void> {
    if (this.editingScript) {
      await this.saveScript();
      return;
    }
    try {
      this.busy = true;
      this.progressText = I18n.text(
        $r('app.string.i18n_profiles_edit_profile_status_uploading_resource'));
      await this.core.store.putSessionConfig(this.sessionId, this.configText);
      this.busy = false;
      this.progressText = '';
      this.showConfig = false;
    } catch (error) {
      this.busy = false;
      this.progressText = '';
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_upload_file'),
        ProfileFiles.describe(error));
    }
  }

  private async updateConfig(): Promise<void> {
    try {
      this.busy = true;
      this.progressText = I18n.text(
        $r('app.string.i18n_profiles_edit_profile_status_updating_configuration'));
      await this.core.store.updateSessionConfig(this.sessionId);
      this.busy = false;
      this.progressText = '';
      await this.loadProviders();
    } catch (error) {
      this.busy = false;
      this.progressText = '';
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_update_config'),
        ProfileFiles.describe(error));
    }
  }

  // ---- Script -------------------------------------------------------------
  //
  // The script is a file of its own: a remote subscription rewrites the whole
  // configuration on every refresh, so a `script:` block typed into it would be
  // gone with the next update. The kernel reads `<id>.script.js` next to the
  // profile when `script:` is absent, which is what makes the Script mode usable
  // with a subscription.

  private async pickScript(): Promise<void> {
    try {
      const context = this.getUIContext().getHostContext();
      if (context === undefined) {
        return;
      }
      const uri = await ProfileFiles.pickDocument(context as common.Context, ['.js', '.txt']);
      if (uri.length === 0) {
        return;
      }
      const content = await ProfileFiles.readText(uri);
      if (content.trim().length === 0) {
        this.notifyError(
          $r('app.string.i18n_profiles_edit_profile_errors_upload_file'),
          I18n.text($r('app.string.i18n_profiles_edit_profile_script_empty')));
        return;
      }
      this.busy = true;
      this.progressText = I18n.text(
        $r('app.string.i18n_profiles_edit_profile_status_uploading_resource'));
      await this.core.store.putSessionScript(this.sessionId, content);
      this.script = content;
      this.busy = false;
      this.progressText = '';
    } catch (error) {
      this.busy = false;
      this.progressText = '';
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_upload_file'),
        ProfileFiles.describe(error));
    }
  }

  private openScript(): void {
    this.configText = this.script;
    this.configEditable = true;
    this.editingScript = true;
    this.showConfig = true;
  }

  private async saveScript(): Promise<void> {
    try {
      this.busy = true;
      this.progressText = I18n.text(
        $r('app.string.i18n_profiles_edit_profile_status_uploading_resource'));
      await this.core.store.putSessionScript(this.sessionId, this.configText);
      this.script = this.configText;
      this.busy = false;
      this.progressText = '';
      this.showConfig = false;
    } catch (error) {
      this.busy = false;
      this.progressText = '';
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_upload_file'),
        ProfileFiles.describe(error));
    }
  }

  private async removeScript(): Promise<void> {
    try {
      await this.core.store.deleteSessionScript(this.sessionId);
      this.script = '';
    } catch (error) {
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_upload_file'),
        ProfileFiles.describe(error));
    }
  }

  // ---- Store -------------------------------------------------------------

  private async store(): Promise<void> {
    try {
      this.busy = true;
      this.progressText = I18n.text(
        $r('app.string.i18n_profiles_edit_profile_status_verifying_configuration'));
      const attributes: ClashSessionAttributes = {
        name: this.name,
        updatedAt: '',
        remoteURL: this.remoteUrl.trim(),
        updateExpr: this.composeAutoUpdateExpr()
      };
      await this.core.store.putSessionAttributes(this.sessionId, attributes);
      this.progressText = I18n.text2(
        $r('app.string.i18n_profiles_edit_profile_status_fetching_providers'), 0, 0);
      await this.core.store.storeSession(this.sessionId, (status: ClashSessionStoreStatus) => {
        const progress = status.providerProgress;
        if (status.stage === 'Verifying') {
          this.progressText = I18n.text(
            $r('app.string.i18n_profiles_edit_profile_status_verifying_configuration'));
        } else if (progress !== undefined && progress !== null && progress.total > 0) {
          this.progressText = I18n.text2(
            $r('app.string.i18n_profiles_edit_profile_status_fetching_providers'),
            progress.completed, progress.total);
        } else {
          this.progressText = I18n.text(
            $r('app.string.i18n_profiles_edit_profile_status_uploading_resource'));
        }
      });
      this.busy = false;
      this.progressText = '';
      this.onStored();
    } catch (error) {
      this.busy = false;
      this.progressText = '';
      this.notifyError(
        $r('app.string.i18n_profiles_edit_profile_errors_store'),
        ProfileFiles.describe(error));
    }
  }

  private notifyError(prefix: Resource, detail: string): void {
    Feedback.error(this.getUIContext(), I18n.format(prefix, [detail]));
  }

  // ---- UI ----------------------------------------------------------------

  private remoteConfigured(): boolean {
    return this.remoteUrl.trim().length > 0;
  }

  @Builder
  SectionTitle(title: ResourceStr) {
    Text(title)
      .fontSize(14)
      .fontWeight(FontWeight.Medium)
      .fontColor(Theme.PRIMARY)
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 6 })
      .backgroundColor(Theme.SURFACE)
  }

  @Builder
  ActionRow(title: ResourceStr, description: ResourceStr, action: ResourceStr, enabled: boolean,
    onAction: () => void) {
    Row() {
      Column({ space: 2 }) {
        Text(title)
          .fontSize(16)
          .fontColor(Theme.ON_SURFACE)
        Text(description)
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Button(action)
        .fontSize(13)
        .backgroundColor(Theme.PRIMARY)
        .enabled(enabled)
        .onClick(() => {
          onAction();
        })
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .backgroundColor(Theme.SURFACE)
  }

  @Builder
  BasicPage() {
    Column({ space: 2 }) {
      Column({ space: 4 }) {
        Text(I18n.text($r('app.string.i18n_profiles_edit_profile_name')))
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .width('100%')
        TextInput({ text: this.name })
          .width('100%')
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((value: string) => {
            this.name = value;
          })
      }
      .width('100%')
      .padding(16)
      .backgroundColor(Theme.SURFACE)

      Column({ space: 4 }) {
        Text(I18n.text($r('app.string.i18n_profiles_edit_profile_remote_url')))
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .width('100%')
        TextInput({ text: this.remoteUrl })
          .width('100%')
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((value: string) => {
            this.remoteUrl = value;
          })
      }
      .width('100%')
      .padding(16)
      .backgroundColor(Theme.SURFACE)

      this.ActionRow(
        $r('app.string.i18n_profiles_edit_profile_open_configuration_view_title'),
        $r('app.string.i18n_profiles_edit_profile_open_configuration_view_description'),
        $r('app.string.i18n_profiles_edit_profile_open'),
        true,
        () => {
          this.openConfig(false);
        }
      )

      this.ActionRow(
        $r('app.string.i18n_profiles_edit_profile_open_configuration_edit_title'),
        $r('app.string.i18n_profiles_edit_profile_open_configuration_edit_description'),
        $r('app.string.i18n_profiles_edit_profile_open'),
        true,
        () => {
          this.openConfig(true);
        }
      )

      this.ActionRow(
        $r('app.string.i18n_profiles_edit_profile_update_config_title'),
        $r('app.string.i18n_profiles_edit_profile_update_config_description'),
        $r('app.string.i18n_profiles_options_update'),
        this.remoteConfigured(),
        () => {
          this.updateConfig();
        }
      )

      this.ActionRow(
        $r('app.string.i18n_profiles_edit_profile_upload_config_title'),
        $r('app.string.i18n_profiles_edit_profile_upload_config_description'),
        $r('app.string.i18n_profiles_edit_profile_upload'),
        true,
        () => {
          this.uploadConfig();
        }
      )

      // A builder takes its arguments by value, so a row that survives the state
      // change would keep the text it was built with. Each script state therefore
      // gets its own branch, and flipping it swaps the whole subtree.
      if (this.script.length === 0) {
        this.ActionRow(
          $r('app.string.i18n_profiles_edit_profile_script_title'),
          $r('app.string.i18n_profiles_edit_profile_script_description'),
          $r('app.string.i18n_profiles_edit_profile_script_choose'),
          true,
          () => {
            this.pickScript();
          }
        )
      } else {
        this.ActionRow(
          $r('app.string.i18n_profiles_edit_profile_script_attached_title'),
          I18n.format(
            $r('app.string.i18n_profiles_edit_profile_script_attached'), [this.script.length]),
          $r('app.string.i18n_profiles_edit_profile_script_choose'),
          true,
          () => {
            this.pickScript();
          }
        )

        this.ActionRow(
          $r('app.string.i18n_profiles_edit_profile_script_edit_title'),
          $r('app.string.i18n_profiles_edit_profile_script_edit_description'),
          $r('app.string.i18n_profiles_edit_profile_open'),
          true,
          () => {
            this.openScript();
          }
        )

        this.ActionRow(
          $r('app.string.i18n_profiles_edit_profile_script_remove_title'),
          $r('app.string.i18n_profiles_edit_profile_script_remove_description'),
          $r('app.string.i18n_profiles_edit_profile_script_remove'),
          true,
          () => {
            this.removeScript();
          }
        )
      }

      Row() {
        Column({ space: 2 }) {
          Text(I18n.text($r('app.string.i18n_profiles_edit_profile_auto_update_title')))
            .fontSize(16)
            .fontColor(Theme.ON_SURFACE)
          Text(this.updateExpr)
            .fontSize(12)
            .fontColor(Theme.ON_SURFACE_VARIANT)
        }
        .alignItems(HorizontalAlign.Start)
        .layoutWeight(1)

        SymbolGlyph($r('sys.symbol.chevron_right'))
          .fontSize(16)
          .fontColor([Theme.OUTLINE])
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 12 })
      .backgroundColor(Theme.SURFACE)
      .onClick(() => {
        this.page = EditorPage.AUTO_UPDATE;
      })

      Row() {
        Column({ space: 2 }) {
          Text(I18n.text($r('app.string.i18n_profiles_edit_profile_providers_title')))
            .fontSize(16)
            .fontColor(Theme.ON_SURFACE)
          Text(this.providerSummary())
            .fontSize(12)
            .fontColor(Theme.ON_SURFACE_VARIANT)
        }
        .alignItems(HorizontalAlign.Start)
        .layoutWeight(1)

        SymbolGlyph($r('sys.symbol.chevron_right'))
          .fontSize(16)
          .fontColor([Theme.OUTLINE])
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 12, bottom: 12 })
      .backgroundColor(Theme.SURFACE)
      .onClick(() => {
        this.page = EditorPage.PROVIDERS;
      })
    }
    .width('100%')
  }

  @Builder
  AutoUpdateModeItem(mode: string, title: ResourceStr, note: ResourceStr) {
    Row({ space: 12 }) {
      Column({ space: 2 }) {
        Text(title)
          .fontSize(15)
          .fontColor(Theme.ON_SURFACE)
        if (note !== '') {
          Text(note)
            .fontSize(11)
            .fontColor(Theme.ON_SURFACE_VARIANT)
        }
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      if (this.autoUpdateMode === mode) {
        SymbolGlyph($r('sys.symbol.checkmark'))
          .fontSize(20)
          .fontColor([Theme.PRIMARY])
      }
    }
    .width('100%')
    .padding(16)
    .backgroundColor(this.autoUpdateMode === mode ? Theme.PRIMARY_CONTAINER : Theme.SURFACE)
    .onClick(() => {
      this.autoUpdateMode = mode;
      this.autoUpdateInner = '';
    })
  }

  @Builder
  AutoUpdatePage() {
    Column({ space: 2 }) {
      this.AutoUpdateModeItem(
        AutoUpdateMode.DISABLED,
        $r('app.string.i18n_profiles_edit_profile_auto_update_disabled'),
        ''
      )
      this.AutoUpdateModeItem(
        AutoUpdateMode.FIXED_INTERVAL,
        $r('app.string.i18n_profiles_edit_profile_auto_update_fixed_interval'),
        $r('app.string.i18n_profiles_edit_profile_auto_update_fixed_interval_note')
      )
      this.AutoUpdateModeItem(
        AutoUpdateMode.DAILY,
        $r('app.string.i18n_profiles_edit_profile_auto_update_daily'),
        ''
      )
      this.AutoUpdateModeItem(
        AutoUpdateMode.WEEKLY,
        $r('app.string.i18n_profiles_edit_profile_auto_update_weekly'),
        ''
      )
      this.AutoUpdateModeItem(
        AutoUpdateMode.CRON,
        $r('app.string.i18n_profiles_edit_profile_auto_update_cron_expr'),
        $r('app.string.i18n_profiles_edit_profile_auto_update_cron_expr_note')
      )

      if (this.autoUpdateMode === AutoUpdateMode.FIXED_INTERVAL ||
        this.autoUpdateMode === AutoUpdateMode.CRON) {
        TextInput({
          placeholder: I18n.text(
            $r('app.string.i18n_profiles_edit_profile_auto_update_expression')),
          text: this.autoUpdateInner
        })
          .width('100%')
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((value: string) => {
            this.autoUpdateInner = value;
          })
      }

      Row({ space: 12 }) {
        Button(I18n.text($r('app.string.i18n_profiles_edit_profile_cancel')))
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .fontColor(Theme.ON_SURFACE)
          .onClick(() => {
            this.page = EditorPage.BASIC;
          })

        Button(I18n.text($r('app.string.i18n_profiles_edit_profile_commit')))
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.PRIMARY)
          .enabled(this.autoUpdateValid())
          .onClick(() => {
            this.updateExpr = this.composeAutoUpdateExpr();
            this.page = EditorPage.BASIC;
          })
      }
      .width('100%')
      .padding(16)
      .backgroundColor(Theme.SURFACE)
    }
    .width('100%')
  }

  @Builder
  ProviderItem(provider: ClashSessionProviderDescriptor) {
    Row({ space: 12 }) {
      Column({ space: 2 }) {
        Text(provider.name)
          .fontSize(15)
          .fontColor(Theme.ON_SURFACE)
          .maxLines(2)
          .textOverflow({ overflow: TextOverflow.Ellipsis })
        Text(this.providerDescription(provider))
          .fontSize(12)
          .fontColor(Theme.ON_SURFACE_VARIANT)
      }
      .alignItems(HorizontalAlign.Start)
      .layoutWeight(1)

      Button(I18n.text($r('app.string.i18n_profiles_edit_profile_open')))
        .fontSize(12)
        .backgroundColor(Theme.PRIMARY)
        .onClick(() => {
          this.openProvider(provider);
        })

      if (this.providerWritable(provider)) {
        Button(I18n.text($r('app.string.i18n_profiles_edit_profile_upload')))
          .fontSize(12)
          .backgroundColor(Theme.SECONDARY)
          .onClick(() => {
            this.uploadProvider(provider);
          })
      }
    }
    .width('100%')
    .padding({ left: 16, right: 16, top: 12, bottom: 12 })
    .backgroundColor(Theme.SURFACE)
  }

  @Builder
  ProvidersPage() {
    Column({ space: 2 }) {
      if (this.providers.length === 0) {
        Text(I18n.text($r('app.string.i18n_profiles_edit_profile_providers_requires_upload_none')))
          .fontSize(13)
          .fontColor(Theme.ON_SURFACE_VARIANT)
          .width('100%')
          .padding(16)
          .backgroundColor(Theme.SURFACE)
      } else {
        ForEach(this.providers, (provider: ClashSessionProviderDescriptor) => {
          this.ProviderItem(provider)
        })
      }

      Button(I18n.text($r('app.string.i18n_profiles_edit_profile_cancel')))
        .width('100%')
        .fontSize(15)
        .backgroundColor(Theme.SURFACE_CONTAINER)
        .fontColor(Theme.ON_SURFACE)
        .onClick(() => {
          this.page = EditorPage.BASIC;
        })
    }
    .width('100%')
  }

  @Builder
  ConfigSheet() {
    Column({ space: 12 }) {
      if (this.configEditable) {
        TextArea({ text: this.configText })
          .width('100%')
          .layoutWeight(1)
          .fontSize(13)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .borderRadius(Theme.RADIUM_SMALL)
          .onChange((value: string) => {
            this.configText = value;
          })
      } else {
        Text(this.configText)
          .width('100%')
          .layoutWeight(1)
          .fontSize(13)
          .fontColor(Theme.ON_SURFACE)
      }

      Row({ space: 12 }) {
        Button(I18n.text($r('app.string.i18n_components_popups_cancel')))
          .layoutWeight(1)
          .fontSize(15)
          .backgroundColor(Theme.SURFACE_CONTAINER)
          .fontColor(Theme.ON_SURFACE)
          .onClick(() => {
            this.showConfig = false;
            this.editingScript = false;
          })

        if (this.configEditable) {
          Button(I18n.text($r('app.string.i18n_components_file_editor_commit')))
            .layoutWeight(1)
            .fontSize(15)
            .backgroundColor(Theme.PRIMARY)
            .onClick(() => {
              this.saveConfig();
            })
        }
      }
      .width('100%')
    }
    .width('100%')
    .height('100%')
    .padding(16)
  }

  @Builder
  PageContent() {
    if (this.page === EditorPage.AUTO_UPDATE) {
      this.AutoUpdatePage()
    } else if (this.page === EditorPage.PROVIDERS) {
      this.ProvidersPage()
    } else {
      this.BasicPage()
    }
  }

  build() {
    Column() {
      Row() {
        Text(this.page === EditorPage.BASIC
          ? I18n.text($r('app.string.i18n_profiles_edit_profile_title'))
          : (this.page === EditorPage.AUTO_UPDATE
            ? I18n.text($r('app.string.i18n_profiles_edit_profile_auto_update_expression'))
            : I18n.text($r('app.string.i18n_profiles_edit_profile_providers_title'))))
          .fontSize(20)
          .fontWeight(FontWeight.Bold)
          .fontColor(Theme.ON_SURFACE)
          .layoutWeight(1)
        Blank()
        if (this.page === EditorPage.BASIC) {
          Button(I18n.text($r('app.string.i18n_profiles_edit_profile_save')))
            .fontSize(14)
            .backgroundColor(Theme.PRIMARY)
            .enabled(!this.busy)
            .onClick(() => {
              this.store();
            })
        }
      }
      .width('100%')
      .padding({ left: 16, right: 16, top: 16, bottom: 8 })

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
        .padding({ left: 16, right: 16, bottom: 8 })
      }

      Scroll() {
        this.PageContent()
      }
      .width('100%')
      .layoutWeight(1)
      .scrollBar(BarState.Off)
    }
    .width('100%')
    .height('100%')
    .backgroundColor(Theme.SURFACE)
    .bindSheet($$this.showConfig, this.ConfigSheet(), {
      height: '80%',
      showClose: true,
      title: {
        title: this.editingScript
          ? $r('app.string.i18n_profiles_edit_profile_script_title')
          : $r('app.string.i18n_components_file_editor_view_file')
      }
    })
  }
}
