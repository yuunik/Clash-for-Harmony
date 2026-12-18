import { UIAbility, AbilityConstant, Want, common } from '@kit.AbilityKit';
import { window } from '@kit.ArkUI';
import { Preferences } from '../common/Preferences';
import { I18n } from '../common/I18n';
import { ThemeManager } from '../common/ThemeManager';
import { CoreService } from '../service/CoreService';

export default class EntryAbility extends UIAbility {
  onCreate(want: Want, launchParam: AbilityConstant.LaunchParam): void {
    console.info('EntryAbility onCreate');
  }

  onDestroy() {
    console.info('EntryAbility onDestroy');
    // Keep the VPN tunnel alive while the UI is gone: the extension ability
    // owns the core process, so only the UI side is torn down here.
  }

  async onWindowStageCreate(windowStage: window.WindowStage): Promise<void> {
    console.info('EntryAbility onWindowStageCreate');

    await Preferences.get().init(this.context);
    I18n.init(this.context);
    ThemeManager.get().bind(this.context);
    await ThemeManager.get().applyStoredMode();

    windowStage.loadContent('pages/Index', (err, data) => {
      if (err.code) {
        console.error(`Failed to load the content. Cause: ${JSON.stringify(err)}`);
        return;
      }
      console.info(`Succeeded in loading the content. Data: ${JSON.stringify(data)}`);
    });
  }

  onWindowStageDestroy() {
    console.info('EntryAbility onWindowStageDestroy');
  }

  onForeground() {
    console.info('EntryAbility onForeground');
    // Re-sync the core state when returning to the foreground.
    CoreService.get().refresh().catch((error: Error) => {
      console.warn(`Refresh on foreground failed: ${error.message}`);
    });
  }

  onBackground() {
    console.info('EntryAbility onBackground');
  }
}
