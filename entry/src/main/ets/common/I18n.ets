import { common } from '@kit.AbilityKit';
import { resourceManager } from '@kit.LocalizationKit';

/**
 * Formatted string access.
 *
 * ArkUI resources are `Resource` objects, so they cannot be embedded into
 * template strings directly. This helper resolves a resource (plus optional
 * format arguments) into a plain `string` through the resource manager, which
 * supports the `%1$s` / `%1$d` positional placeholders used by the Android
 * client's string resources.
 */
export class I18n {
  private static manager: resourceManager.ResourceManager | null = null;

  /** Binds the resource manager of the current ability. */
  static init(context: common.Context): void {
    I18n.manager = context.resourceManager;
  }

  /** Resolves a string resource without arguments. */
  static text(resource: Resource): string {
    return I18n.format(resource, []);
  }

  /** Resolves a string resource, substituting the given arguments. */
  static format(resource: Resource, args: (string | number)[]): string {
    const manager = I18n.manager;
    if (manager === null) {
      return '';
    }
    return I18n.resolve(manager, resource, args);
  }

  /** Resolves a string resource with up to two numeric arguments. */
  static text2(resource: Resource, first: number, second: number): string {
    return I18n.format(resource, [first, second]);
  }

  private static resolve(manager: resourceManager.ResourceManager,
    resource: Resource, args: (string | number)[]): string {
    if (args.length === 0) {
      try {
        return manager.getStringSync(resource.id);
      } catch (error) {
        return '';
      }
    }
    try {
      // Preferred path: resolve by resource id, which keeps the module and
      // bundle scope of the original `$r()` reference.
      return manager.getStringSync(resource.id, ...args);
    } catch (error) {
      try {
        // Fallback for cores that cannot resolve the id on their own.
        return manager.getStringSync(resource, ...args);
      } catch (fallbackError) {
        return '';
      }
    }
  }
}
