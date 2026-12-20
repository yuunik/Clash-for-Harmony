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
  static readonly ON_SECONDARY: ResourceColor = $r('app.color.on_secondary');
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
  static readonly WARNING: ResourceColor = $r('app.color.warning');
  /** Scrim that fades scrolling content out behind the floating tab bar. */
  static readonly TAB_MASK: ResourceColor = $r('app.color.tab_mask');
  /**
   * Neutral backing for brand marks. Several favicons are black on
   * transparency (GitHub, ChatGPT, TikTok), so they are drawn on a light plate
   * in both colour modes instead of disappearing into the dark surface.
   */
  static readonly ICON_PLATE: ResourceColor = $r('app.color.icon_plate');
  /** Dimming layer behind a panel that covers the page it belongs to. */
  static readonly SCRIM: ResourceColor = $r('app.color.scrim');

  static readonly RADIUM_SMALL: number = 8;
  static readonly RADIUM_MEDIUM: number = 12;
  static readonly RADIUM_LARGE: number = 16;

  /** Standard horizontal page padding, matching the Android preference padding. */
  static readonly PAGE_PADDING: number = 16;

  /**
   * Colours sampled from the Android reference build.
   *
   * The reference client renders the overview page on a very light lavender
   * surface, uses a pale blue container for the status / mode / listener
   * cards, a deep blue for the selected mode and the primary actions, and a
   * slate grey for the notice bar and the proxy empty state.
   */
  static readonly NOTICE_BAR: ResourceColor = $r('app.color.secondary');
  static readonly CHIP_BACKGROUND: ResourceColor = $r('app.color.secondary');
  static readonly TRAFFIC_LABEL: ResourceColor = $r('app.color.primary');
  static readonly STATISTICS_CARD: ResourceColor = $r('app.color.surface_container');
}
