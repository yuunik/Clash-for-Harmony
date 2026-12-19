# Semantic page structure

Reference for any screen in `pages/` or `components/`. "Semantic" here means the
structure names what each region *is*, and assistive technology can describe
every control — not that the markup uses a particular container.

## The contract

1. **One screen = named regions.** A screen reads as a list of roles: header,
   status, primary action, list, footer. Each role is a `@Builder` or a child
   `@Component` named after it (`HeaderSection`, `StatusSection`, `ListSection`).
2. **Order is reading order.** The sequence of children in `build()` is the order
   a screen reader and a human traverse. Layout that reorders visually (negative
   margins, absolute offsets, `zIndex` shuffles) is a defect.
3. **Depth is bounded.** Four container levels is the ceiling. Deeper means a
   missing component or builder boundary, not a styling problem.
4. **Every control has a name.** Buttons with only an icon set
   `accessibilityText` from a string resource; decorative images set
   `accessibilityLevel('no')`; touch targets stay at least 44vp square.
5. **State is explicit.** Loading, empty, error and ready each have a named
   builder. No region is allowed to render as an unexplained blank.
6. **Tokens, not literals.** Spacing, corner radius and colour come from `Theme`
   constants (`Theme.SURFACE`, `Theme.ON_SURFACE`, `Theme.PRIMARY`) or
   `$r('app.color.*')`. A raw `'#RRGGBB'` or `12` in a view means a token is
   missing from `element/color.json`.
7. **Text is resolved at the call site.** `I18n.text($r('app.string.key'))`, or
   `I18n.format($r('app.string.key_with_arg'), [value])` for placeholders. Never
   branch on the returned string.

## Skeleton

```ts
@Component
export struct ProfilesScreen {
  @State state: LoadState = LoadState.Loading;
  @State profiles: ProfileSummary[] = [];   // plain data, replaced immutably

  @Builder
  HeaderSection() {
    Row() {
      Text(I18n.text($r('app.string.profiles_title')))
        .fontSize(22)
        .fontColor(Theme.ON_SURFACE)
      Blank()
      Text(Format.count(this.profiles.length))
        .fontColor(Theme.ON_SURFACE_VARIANT)
    }
    .width('100%')
    .height(56)
    .padding({ left: 20, right: 20 })
  }

  @Builder
  EmptySection() {
    Column() {
      Image($r('app.media.ic_profiles'))
        .accessibilityLevel('no')
        .width(72)
        .height(72)
      Text(I18n.text($r('app.string.profiles_empty')))
        .fontColor(Theme.ON_SURFACE_VARIANT)
    }
    .justifyContent(FlexAlign.Center)
    .layoutWeight(1)
  }

  @Builder
  ListSection() {
    List({ space: 10 }) {
      LazyForEach(this.profileSource, (item: ProfileSummary) => {
        ListItem() { ProfileCard({ profile: item }) }
      }, (item: ProfileSummary) => item.id)
    }
    .layoutWeight(1)
    .cachedCount(4)
    .scrollBar(BarState.Off)
  }

  build() {
    Column() {
      this.HeaderSection()
      if (this.state === LoadState.Empty) {
        this.EmptySection()
      } else {
        this.ListSection()
      }
    }
    .width('100%')
    .height('100%')
    .backgroundColor(Theme.SURFACE)
  }
}
```

## Accessibility details

| Element | Attribute |
| --- | --- |
| Icon-only button | `.accessibilityText(I18n.text($r('app.string.action_refresh')))` |
| Toggle with a state | `.accessibilityDescription(label)`, updated on flip |
| Decorative background/image | `.accessibilityLevel('no')` |
| Dense row that acts as one control | `.accessibilityGroup(true)` on the row |
| Dialog or sheet | Title `Text` first in the tree, so the announcement starts with it |

## Naming

- Components and builders: `PascalCase` with the role suffix `Section`, `Card`,
  `Row`, `Sheet`, `Dialog`.
- Handlers: verb first — `handleSelect`, `applyProfile`, `toggleService`.
- State fields: noun, no Hungarian prefix; booleans take `is` / `has` / `can`.
- Resource keys: `<area>_<element>` in snake case, matching the existing
  `string.json` naming so the four language files stay parallel.

## Review checklist

- [ ] Every region of the screen is a named builder or component.
- [ ] Reading order in code equals visual order on screen.
- [ ] Container nesting ≤ 4 levels.
- [ ] Every icon-only control has `accessibilityText`; decorative art has
      `accessibilityLevel('no')`.
- [ ] Loading / empty / error / ready are all handled by named builders.
- [ ] No literal colour, radius or spacing that duplicates a `Theme` token.
- [ ] Every string comes from a resource present in `base`, `zh_CN`, `ja_JP`
      and `ko_KR`; no concatenated sentence fragments that cannot be translated.
- [ ] Layout still holds at 320vp width, in dark mode, and in German-length
      style expansion (long values do not clip).
