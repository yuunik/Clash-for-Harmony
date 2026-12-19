---
name: harmonyos-arkui
description: HarmonyOS NEXT (API 26) app development for the Clash for Harmony project with ArkTS, ArkUI, Stage model and a VPN extension. Use when creating or editing .ets pages, components, state, resources, abilities, window code, colour tokens, string resources or the native/Go bridge in this repository.
metadata:
  project: clash-for-harmony
  version: "1.0.0"
  adapted-from: harmonyos-app (majiayu000/claude-arsenal, MIT), harmony-arkts (Mindrally/skills, Apache-2.0), Huawei ArkTS restricted-syntax list
---

# HarmonyOS development in this repository

Load this skill before touching any `.ets` file, anything under
`entry/src/main/resources/`, `AppScope/`, or the native/Go bridge. It encodes the
parts of HarmonyOS NEXT development this project already paid for once: the
syntax traps, the resource rules and the UI structure we agree to keep.

## Read order

1. `AGENTS.md` — repository contract, build command, commit rules.
2. This file — workflow, hard rules, verification.
3. `references/arkts-restrictions.md` — the syntax ArkTS rejects plus the
   state-decorator selection table. Read before writing a new component.
4. `references/semantic-ui.md` — section structure, accessibility and token
   rules. Read before writing or restructuring a screen.

## Workflow

1. **Locate the layer.** Screens in `pages/`, reusable UI in `components/`,
   shared primitives in `common/`, external access in `service/`, config parsing
   in `model/`, abilities in `entryability/` and `vpnability/`. UI never speaks a
   protocol directly — it goes through `service/`.
2. **Sketch the semantic structure first.** Name the regions of the screen in
   user terms (header, status, actions, list, footer) before writing widgets.
   Each becomes a `@Builder` or a child `@Component` with that role name.
3. **Implement with typed state.** Declare state, then lifecycle hooks, then
   `build()` last. Derived values live in getters or a sync method, never inside
   `build()`.
4. **Wire text and colour through resources.** Strings via `I18n.text` /
   `I18n.format` with `$r('app.string.*')`; colour via `Theme.*` tokens, which
   resolve `$r('app.color.*')`.
5. **Add the resource to every qualifier.** Strings: `base`, `zh_CN`, `ja_JP`,
   `ko_KR`. Colours: `base` and `dark`.
6. **Verify.** Run the `hvigorw` command from `AGENTS.md`. It must end with
   `BUILD SUCCESSFUL`; report any new warning instead of ignoring it.
7. **Report** the user-visible effect and what the build verified.

## Hard rules

Violating any of these blocks the change, not just the review.

| Rule | Why it matters here |
| --- | --- |
| No `any`, no `unknown` + assertion, no dynamic property access | ArkTS rejects them; `Record<string, T>` is the supported escape hatch |
| No `var`, no `with`, no `for...in`, no destructuring, no function expressions, no generator functions, no `#private`, no CommonJS, no `globalThis`, no `import type`, no `import * as` | Compile errors; these are habits carried over from TypeScript |
| Function types must be arrow-function aliases; class fields declared in the class body, not the constructor | ArkTS parser limitations |
| `throw` only `Error` or a subclass; re-throw a caught `BusinessError` with `throw error as Error` | Type checker rejects other values |
| Import paths must match the file's letter case exactly | `strictMode.caseSensitiveCheck` is on |
| Update `@State` immutably (`this.x = { ...this.x, ... }`, `[...arr, item]`) | Direct nested mutation does not re-render |
| Extract anything longer than a screenful into a `@Component` or `@Builder` | Keeps `build()` declarative and diffable |
| Lists use `List` + `LazyForEach` with a stable key generator; `cachedCount` set | Avoids full rebuilds and frame drops |
| No I/O, no network, no synchronous heavy work inside `build()` or a getter | Runs on the UI thread every frame |
| System modules come from `@kit.*` (`@kit.ArkUI`, `@kit.AbilityKit`, `@kit.BasicServicesKit`, `@kit.NetworkKit`) | API 26 baseline; `@ohos.*` is deprecated |
| Colour or string resolved before `I18n.init` / theme bootstrap returns an empty value | Bootstrap order matters during startup |
| Never compare a resolved string to make a decision, and never shadow the `I18n` identifier with a local | Resources change per locale; shadowing silently breaks every call in scope |
| Window, status bar and immersive behaviour belong to the ability, not a view | One owner for system chrome |

## Semantic UI contract

A screen is semantic when a reader can name every region without reading its
styles, and assistive tech can describe every control. In practice:

- Regions are `Row`/`Column` containers named by role: `HeaderSection`,
  `StatusSection`, `ActionSection`, `ListSection`, `FooterSection`. Nesting stays
  under four levels; deeper nesting means a missing component boundary.
- Order in `build()` is the reading order. No negative margins or absolute
  offsets to fake layout.
- Icon-only controls carry `accessibilityText` from a string resource and stay at
  least 44vp square. Decorative images use `accessibilityLevel('no')`.
- Text comes from `I18n`, numbers are formatted through `Format` so units follow
  the locale.
- Spacing, radius and colour come from `Theme` / `$r('app.color.*')`; a literal
  hex or magic number in a view is a smell that a token is missing.
- States are explicit: loading, empty, error and ready each have a named
  sub-builder, so the screen never renders a blank region.

Details, examples and the review checklist: `references/semantic-ui.md`.

## Verification checklist

- [ ] `assembleHap` ends with `BUILD SUCCESSFUL` in this working tree.
- [ ] No new ArkTS warning; the strict-mode settings stay on.
- [ ] Every new string exists for `base`, `zh_CN`, `ja_JP`, `ko_KR`.
- [ ] Every new colour exists in `base` and `dark`.
- [ ] Light and dark both render; colour mode still follows the system setting.
- [ ] No `any`, no raw hex in views, no string comparison for state.
- [ ] Native/Go changes were rebuilt and the library is actually refreshed.
