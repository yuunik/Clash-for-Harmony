# AGENTS.md

Rules for AI coding agents working in this repository: **Clash for Harmony**, a
native HarmonyOS NEXT client (ArkTS + ArkUI, Stage model) in the style of
Clash for Android. Human contributors follow the same commit rules; the sections
above them describe how this project is built and what it will reject.

## Repository at a glance

- One hvigor module, `entry` (`build-profile.json5` lists nothing else), plus a
  `ClashVpnAbility` of type `vpn` declared in `entry/src/main/module.json5`.
- Build targets API 26 (`compileSdkVersion 26.0.1`, compatible/target `26.0.0`),
  so `@kit.*` imports are expected and `@ohos.*` is deprecated.
- `strictMode` is on: `caseSensitiveCheck` and `useNormalizedOHMUrl`. An import
  path whose letter case differs from the file on disk fails the build.
- `entry/src/main/cpp` builds the native bridge through CMake. `core_go/` holds
  the Go core (`core_go/build.sh`); `cat_vpn/` is the upstream Android/Gradle
  source kept for reference. Neither `core_go/` nor `cat_vpn/` is an hvigor
  module — do not add them to `build-profile.json5`.
- No unit-test target, no configured linter, no CI. The build is the gate.
- **Known issue:** `build-profile.json5` currently carries the debug signing
  config, including `keyPassword` and `storePassword`, in version control. Do not
  add further secrets anywhere, never copy those values into docs, issues, logs
  or commit messages, and move them to a local (ignored) config when you next
  touch signing.

## Before you change code

Load the project skill; it encodes conventions this repository already paid for:

- [`.agents/skills/harmonyos-arkui/SKILL.md`](.agents/skills/harmonyos-arkui/SKILL.md)
  — workflow, hard rules, verification.
- `references/arkts-restrictions.md` — syntax ArkTS rejects, state-decorator
  selection.
- `references/semantic-ui.md` — page structure, accessibility, token rules.

For generic HarmonyOS NEXT concepts, API lookup, NDK, IDE/emulator diagnostics,
testing, publishing or templates, use the reference skill:

- [`.agents/skills/harmony-next/SKILL.md`](.agents/skills/harmony-next/SKILL.md)
  — progressive-disclosure guide/template index and answer constraints. It does
  not bundle the offline API snapshot; verify signatures against the local SDK
  declarations and Huawei online docs.

The `harmonyos-arkui` skill is adapted from the `harmonyos-app` skill
(majiayu000/claude-arsenal, MIT) and `harmony-arkts` (Mindrally/skills,
Apache-2.0), plus Huawei's ArkTS restricted-syntax list. The `harmony-next`
reference layer is vendored from `linhay/harmony-next.skills` (v1.3.47, trimmed).
Keep future edits project-specific rather than growing a second copy of the
platform manual.

## Where things live

Only the non-obvious parts; do not duplicate this into a file tree.

- `pages/` — one file per screen (`Index`, `Overview`, `Profiles`, `Proxies`,
  `Settings`). `pages/Index.ets` owns the tab container and the page stack.
- `components/` — reusable UI (`Common`, `PreferenceWidgets`, profile editor and
  creator, package picker).
- `common/` — `I18n`, `Theme` (semantic colour tokens), `ThemeManager` (colour
  mode), `Preferences`, `ProfileFiles`, `SecureStore`, `Format`, `Constants`.
- `service/` — the only place that talks to the outside world: `CoreService` and
  `LocalCore` (process lifecycle), `CoreApi` and `ClashApi` (Clash REST and
  control socket), `ProfileStorage`, `VpnPlan`, `BugReporter`. UI must not call
  these protocols directly.
- `model/` — Clash configuration models and the parser.
- `vpnability/ClashVpnAbility.ets` — the VPN extension process; `entryability/`
  — the UI ability, window and language/theme bootstrap.
- Resources: `entry/src/main/resources/{base,dark,zh_CN,ja_JP,ko_KR}`.

## Build and verify

From the repository root:

```powershell
& 'F:\Program Files\Huawei\DevEco Studio\tools\node\node.exe' `
  'F:\Program Files\Huawei\DevEco Studio\tools\hvigor\bin\hvigorw.js' `
  --mode module -p module=entry@default -p product=default `
  -p requiredDeviceType=phone assembleHap `
  --analyze=normal --parallel --incremental --daemon
```

`.\hvigorw.bat` exists but calls `node.exe` from `PATH`; without DevEco's node on
`PATH` it exits 0 while printing nothing, which looks like a successful build.
Use the command above unless you have verified the wrapper actually runs.

- Success means `BUILD SUCCESSFUL` in this working tree; anything else is a
  failure to report, not a detail to omit.
- There is no accepted-warning baseline. Report any warning a change introduces
  instead of assuming it is pre-existing.
- There is nothing else that verifies behaviour: with no test target, state what
  was checked by building and what still needs a device.
- Core or native changes: rebuild through `core_go/build.sh` (Go) or the CMake
  step respectively, and say whether the resulting library was refreshed.

### Native lint

`.clang-tidy` and `.clangd` carry the clang-tidy profile for the native bridge:
the NAPI checks Huawei ships (`misc-napi-module-name`, `capi-version-validation`,
…) plus a few upstream ones. It is not wired into the build, so run it by hand
with DevEco's own clang-tidy:

```powershell
& 'F:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\native\llvm\bin\clang-tidy.exe' `
  entry\src\main\cpp\clash_napi.cpp -- -x c++ -std=c++17 --target=aarch64-linux-ohos `
  '-IF:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\native\sysroot\usr\include' `
  '-IF:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\native\sysroot\usr\include\arm64-v8a' `
  -Ientry\src\main\cpp -Ientry\src\main\cpp\include -Ientry\libs\arm64-v8a
```

`entry/libs/arm64-v8a/libclash_core.h` is generated, so build the kernel first or
the run stops on a missing header. The baseline is zero warnings in user code;
silence an unused NAPI callback parameter by commenting its name out
(`napi_callback_info /*info*/`) rather than by dropping the check.

## README and docs

- `README.md` is the public description: feature list, page/settings map, directory
  layout, build steps, operation guide, and references.
- After finishing a change, check whether the README is still accurate. Update it in
  the same change whenever the work alters:
  - user-visible behavior, pages, tabs, settings categories or controls;
  - the resource, icon, i18n or color-mode layout;
  - build requirements, commands, outputs, or native/core wiring;
  - dependencies, bundle identity, or setup/operation steps.
- Skip the README for internal refactors, tests, formatting, or fixes that leave
  the public surface unchanged.
- Keep the README truthful: describe only controls and states that are actually
  wired, and record known limitations instead of implying a feature exists.

## UI must be semantic

Applies to every new or restructured screen:

- Regions are named builders or components by role — `HeaderSection`,
  `StatusSection`, `ListSection`, `EmptySection`, `FooterSection` — not anonymous
  nesting.
- Code order equals reading order; no absolute offsets or negative margins to
  fake layout; container nesting stays at or under four levels.
- Icon-only controls carry `accessibilityText` from a string resource and stay at
  least 44vp square; decorative art sets `accessibilityLevel('no')`.
- Loading, empty, error and ready states each have a named builder, so no region
  ever renders as an unexplained blank.
- Spacing, radius and colour come from `Theme` constants or `$r('app.color.*')`;
  a literal hex in a view means a token is missing from `element/color.json`.
- Lists use `List` + `LazyForEach` with a stable key generator.

`references/semantic-ui.md` holds the skeleton and the review checklist.

## Text, colour and modals

- Strings are resources: `I18n.text($r('app.string.key'))` and
  `I18n.format($r('app.string.key'), [args])` for `%1$s` / `%1$d` placeholders.
  Every new key must be added to `base`, `zh_CN`, `ja_JP` and `ko_KR`.
- `I18n.init(context)` binds the resource manager; it runs in the ability during
  startup. Anything resolved before that returns an empty string.
- Never branch on a resolved string; use an enum or numeric state.
- Colours only through `Theme.*`, which maps to `$r('app.color.*')`, with the
  dark variant in `resources/dark/element/color.json`. Colour mode is applied by
  `ThemeManager.get().apply(mode)`; check both light and dark, and pure-black if
  the setting exists before you change theme code.
- Window, status bar and immersive behaviour belong to the ability, not to a
  view.

## Commit messages

Follow [Conventional Commits 1.0.0](https://www.conventionalcommits.org/).

```text
<type>(<scope>)!: <subject>

<body>

<footer>
```

- **Language: English only.** No Chinese, Japanese or Korean anywhere in the
  message, including the body, bullet points and footers.
- **Subject line**: imperative mood, lowercase first letter, no trailing period,
  at most 72 characters, no emoji. Describe the effect ("drop the splash blur"),
  not the activity ("worked on splash").
- **One logical change per commit.** If the subject needs the word "and" to stay
  honest, split the commit.
- **Body**: optional but preferred for anything non-obvious. Wrap at 72 columns.
  Use `-` bullets when listing several changes. Explain *why*, not *how* — the
  diff already shows the how.
- **Footer**: reference issues with `Refs: #123` / `Closes: #123`; mark
  incompatible changes with `BREAKING CHANGE: <what breaks and how to migrate>`.
- **No attribution trailers.** Do not add `Co-authored-by`, `Generated-by`,
  `Signed-off-by` or "written by an AI" notes.

### Types

| Type       | Use for                                                                 |
| ---------- | ----------------------------------------------------------------------- |
| `feat`     | A user-visible capability that did not exist before                      |
| `fix`      | A defect fix in behaviour, not in tooling output                        |
| `style`    | Formatting, whitespace, colour tokens, icon or visual polish — no logic |
| `refactor` | Restructuring that keeps behaviour identical                            |
| `perf`     | Measurably faster or lighter rendering, startup or I/O                  |
| `build`    | hvigor, CMake, Go build, dependency or packaging changes                |
| `ci`       | Automation and workflow changes                                         |
| `docs`     | Documentation only                                                      |
| `test`     | Tests only                                                              |
| `chore`    | Maintenance that fits nowhere else (version bumps, ignore rules)        |
| `revert`   | Reverting a previous commit, quoting the reverted hash in the body      |

Use `!` after the type or scope only for real incompatibilities, and always pair
it with a `BREAKING CHANGE:` footer.

### Scopes

Keep scopes short, lowercase and stable:

`app` (abilities, window, bootstrap) · `ui` (pages and components) · `theme`
(colour tokens and colour mode) · `i18n` (string resources and `I18n`) · `vpn`
(VPN extension and plan) · `core` (Go core and native bridge) · `service` (API,
storage, reporting) · `model` (config models and parser) · `build` · `deps` ·
`docs` · `agents` (this file and the skill).

Omit the scope when a change genuinely spans the whole project.

### Examples

```text
fix(vpn): keep the tunnel alive when the UI process is reclaimed

Bind the VPN extension to its own service instance and re-read the active
profile from storage instead of holding it in the UI process, so a system kill
no longer drops an established tunnel.

style(theme): align the card radius with the 26vp baseline
```

## Staging and committing

- Commit **only** what the task touched. Review `git status` and
  `git diff --cached` before committing; never `git add -A`, `git add .` or
  `git commit -a` to sweep up unrelated edits.
- Never commit build output, `oh_modules/`, `.hvigor/`, `build/`, generated
  `.so` libraries, keystores, signing profiles or credentials. `.gitignore`
  covers most of these; `build-profile.json5` is the known exception described
  above — do not extend it.
- Do not stage or commit files that belong to the user's unfinished work, and do
  not reformat untouched files inside a feature commit.
- A commit message must describe what is actually inside it. If the staged set
  turns out broader or narrower than intended, adjust the staging or the message
  before committing — never claim work the commit does not contain.
- Keep the working tree clean afterwards; if anything is left over, say so
  explicitly instead of committing it silently.

## History and remotes

- Amend or squash only unpublished commits, or when the user explicitly asks.
- Force-push (`--force-with-lease`, never bare `--force`) only on request, and
  only to `master` of `origin` in this repository.
- Never rewrite history that already exists on the remote without being asked,
  and never push to a branch other than the one the user is working on.

## Pull requests and reviews

- Subject of the PR matches the dominant commit type.
- Body states the user-visible change, the verification performed, and any
  follow-up left open.
- One reviewable topic per PR; unrelated clean-ups go to their own branch.
