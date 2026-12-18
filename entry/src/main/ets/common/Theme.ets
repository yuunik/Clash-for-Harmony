/**
 * Material 3 colour tokens and shape constants used across the app.
 *
 * The colours are resource references so the system can resolve them against
 * the active colour mode; the dark counterparts live in the `dark` resource
 * directory. This mirrors the Android client's primary / secondary / surface
 * palette.
 */
export class Theme {
  static readonly PRIMARY: ResourceColor = $r('app.color.primary');
  static readonly ON_PRIMARY: ResourceColor = $r('app.color.on_primary');
  static readonly PRIMARY_CONTAINER: ResourceColor = $r('app.color.primary_container');
  static readonly ON_PRIMARY_CONTAINER: ResourceColor = $r('app.color.on_primary_container');
  static readonly SECONDARY: ResourceColor = $r('app.color.secondary');
  static readonly SECONDARY_CONTAINER: ResourceColor = $r('app.color.secondary_container');
  static readonly ON_SECONDARY_CONTAINER: ResourceColor = $r('app.color.on_secondary_container');
  static readonly SURFACE: ResourceColor = $r('app.color.surface');
  static readonly SURFACE_CONTAINER: ResourceColor = $r('app.color.surface_container');
  static readonly ON_SURFACE: ResourceColor = $r('app.color.on_surface');
  static readonly ON_SURFACE_VARIANT: ResourceColor = $r('app.color.on_surface_variant');
  static readonly OUTLINE: ResourceColor = $r('app.color.outline');
  static readonly OUTLINE_VARIANT: ResourceColor = $r('app.color.outline_variant');
  static readonly ERROR: ResourceColor = $r('app.color.error');
  static readonly SUCCESS: ResourceColor = $r('app.color.success');

  static readonly RADIUM_SMALL: number = 8;
  static readonly RADIUM_MEDIUM: number = 12;
  static readonly RADIUM_LARGE: number = 16;

  /** Standard horizontal page padding, matching the Android preference padding. */
  static readonly PAGE_PADDING: number = 16;
}
