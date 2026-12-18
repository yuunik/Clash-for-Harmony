import { common } from '@kit.AbilityKit';
import { ConfigurationConstant } from '@kit.AbilityKit';
import { BusinessError } from '@kit.BasicServicesKit';
import { Preferences, PreferenceKeys } from './Preferences';

/**
 * Application wide colour mode handling.
 *
 * The reference client offers three modes: follow the system, always light
 * and always dark. The mode is persisted and applied on the application
 * context, so the resource qualifiers resolve to the light or the dark
 * palette of the app.
 */
export class ThemeManager {
  private static instance: ThemeManager = new ThemeManager();

  private context: common.UIAbilityContext | null = null;
  private prefs: Preferences = Preferences.get();

  static get(): ThemeManager {
    return ThemeManager.instance;
  }

  /** Binds the application context used to change the colour mode. */
  bind(context: common.UIAbilityContext): void {
    this.context = context;
  }

  /**
   * Reads the persisted colour mode and applies it.
   */
  async applyStoredMode(): Promise<void> {
    let mode = 'auto';
    try {
      mode = await this.prefs.getString(PreferenceKeys.COLOR_MODE, 'auto');
    } catch (error) {
      mode = 'auto';
    }
    this.apply(mode);
  }

  /**
   * Applies the given mode: `auto`, `light` or `dark`.
   */
  apply(mode: string): void {
    const context = this.context;
    if (context === null) {
      return;
    }
    try {
      if (mode === 'light') {
        context.setColorMode(ConfigurationConstant.ColorMode.COLOR_MODE_LIGHT);
      } else if (mode === 'dark') {
        context.setColorMode(ConfigurationConstant.ColorMode.COLOR_MODE_DARK);
      } else {
        context.setColorMode(ConfigurationConstant.ColorMode.COLOR_MODE_NOT_SET);
      }
    } catch (error) {
      const err = error as BusinessError;
      console.error(`Failed to apply the colour mode: ${err.code} ${err.message}`);
    }
  }
}
