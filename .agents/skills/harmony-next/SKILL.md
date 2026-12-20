---
name: harmony-next
description: HarmonyOS NEXT reference layer for AI coding assistants in this repository. Use when looking up ArkTS/ArkUI/NDK concepts, app model and packaging, Stage-model lifecycle, signing/CLI setup, emulator and hdc/uitest diagnostics, multi-device adaptation, continuation, performance/profiler, publishing, or Hypium testing. Rounds requests through the bundled guides and templates before consulting model memory.
metadata:
  project: clash-for-harmony
  version: "1.0.0"
  vendored-from: linhay/harmony-next.skills v1.3.47 (MIT code; Huawei documentation content remains third-party)
  note: Trimmed project-local copy. The offline JsEtsAPIReference snapshot is not bundled here; resolve API signatures against the local DevEco SDK declarations and Huawei online docs.
---

# HarmonyOS NEXT Reference Guide

Use this skill to route HarmonyOS NEXT questions to the bundled guides, templates
and examples, keeping context small: classify the request first, then open only the
specific Markdown file needed for the answer or action.

This is the **generic HarmonyOS reference layer**. Repo-specific rules — ArkTS
syntax traps, resource/i18n conventions, semantic UI contract, this project's layers
and build gate — live in the sibling skill `harmonyos-arkui`. Load that one before
editing any `.ets` file; do not keep two competing sets of project rules.

## Skill directory

Paths like `references/...` and `scripts/...` are relative to the directory that
contains this `SKILL.md`. Resolve it once as `HARMONY_NEXT_SKILL_DIR`; do not assume
`harmony-next/` exists at the current repository root.

```bash
HARMONY_NEXT_SKILL_DIR="<skill-dir>"
```

## What is bundled here

- `references/` — offline-ready guides: app basics and package structure, app model
  and concurrency, multi-device adaptation, continuation, NDK/Node-API, performance
  and standards, publishing, quick-start pages, Hypium testing, and IDE/emulator
  playbooks.
- `references/templates/` — copyable fixtures: an Empty Ability smoke app and a
  Node-API/Rust UI bridge.
- `scripts/` — reference Python wrappers around DevEco/HVD, hdc evidence, UI action,
  UxTestService audit and profiler trace analysis. They are environment wrappers, not
  this project's build gate.

## What is NOT bundled

The upstream offline `JsEtsAPIReference/` API snapshot (thousands of `.d.ts.md`
pages) is **excluded** to keep this repository lean. For an API signature, parameter,
return type, or since-version:

1. Check the local DevEco SDK selected for this project — its `.d.ts` declarations
   under the SDK `ets/api` (or JS API) tree, and NDK headers under the SDK `native`
   tree. Confirm the SDK home via `DEVECO_SDK_HOME`, `local.properties`, or the
   entry module `build-profile.json5`.
2. Otherwise verify against Huawei online docs
   (`https://developer.huawei.com/consumer/cn/doc/`) for the matching Kit and API
   level. Do not complete signatures from memory when precision matters.

This project builds against API 26 (`compileSdkVersion 26.0.1`, compatible/target
`26.0.0`). See `references/harmonyos-releases/api-26-release.md` for the API 26
versioning notes.

## Routing

1. **Classify the request**
   - ArkTS/ArkUI API, component, error, or code example: check the local SDK `.d.ts`
     and online docs first; consult the bundled `appBasics/`, `multiDevice/` and
     `performanceAndStandards/` guides for concepts. Do not read the IDE/emulator
     playbooks for a plain API lookup.
   - ArkUI Native UI, ContentSlot/NodeContent, Node-API, CMake, or Rust FFI: read
     `references/ndkGuides/NDK开发与Node-API指南.md`; for a copyable Rust bridge,
     also use `references/templates/ndk-rust-ui/`.
   - Minimal project fixture, Empty Ability scaffold, or copyable HarmonyOS test
     project: use `references/quickStart/ets/minimal-project-scaffold.md` and
     `references/templates/empty-ability-app/`.
   - DevEco Studio IDE, signing, plugins, local services, CodeGenie, MCP,
     `devecostudio://`, Inspector, Previewer, Profiler, Doctor, or UxTestService:
     read the matching playbook under `references/ideGuides/`.
   - HarmonyOS Command Line Tools, archive install, PATH setup, or `codelinter`
     validation: read `references/ideGuides/独立命令行工具配置手册.md` and
     `references/ideGuides/命令行工具指南.md`.
   - Emulator, HVD, hdc, uitest, aa, bm, hilog, or hidumper automation: read
     `references/ideGuides/DevEco模拟器私有接口与AI自动化.md`.
   - ArkWeb/WebView DevTools forwarding or CDP field-arrival proof: read
     `references/ideGuides/ArkWeb WebView CDP调试与字段到达证明.md`.
   - Unknown domain: start with `references/TASK_MAP.md`, then refine through
     `references/INDEX.md`.

2. **Choose the smallest index**
   - Kit navigation: `references/KITS.md`
   - Task-driven: `references/TASK_MAP.md`

3. **Find the bundled guide or template**
   - Full path list of bundled files: `references/INDEX.md`

4. **Open only the target reference**
   Open one to three specific Markdown files; do not read the whole `references/`
   tree for a single question.

## Lookup commands

After resolving `HARMONY_NEXT_SKILL_DIR`:

- Find a bundled guide by keyword:
  `rg -n "UIAbility|Stage|Node-API|Preferences" "$HARMONY_NEXT_SKILL_DIR/references/INDEX.md" | head`
- Look up an API in the local SDK `.d.ts` (path per the SDK home above):
  `rg -n "UIAbility|AbilityStage|Want" "<sdk-home>/ets/api" | head`
- NDK/C API and ArkUI Native: search the SDK `native` headers, then the bundled
  `ndkGuides/` for the shared threading and lifecycle rules.

## Reference wrappers (scripts/)

These are small wrappers around unstable local DevEco/HVD tooling. They return
structured status (`issues`, `recommendations`, `missingConfig`, `blocked`) when the
environment is missing, rather than pretending the action succeeded. They are
**not** part of this project's build verification — the build gate is the `hvigorw`
command recorded in `AGENTS.md`, which must end with `BUILD SUCCESSFUL`.

| User intent | Script | First command |
| --- | --- | --- |
| Download, install, configure, or validate HarmonyOS Command Line Tools | `commandline_tools_manager.py` | `python3 "$HARMONY_NEXT_SKILL_DIR/scripts/commandline_tools_manager.py" doctor --tools-root <dir> --json` |
| List, clone, diagnose, or launch local DevEco HVD instances | `hvd_manager.py` | `python3 "$HARMONY_NEXT_SKILL_DIR/scripts/hvd_manager.py" doctor --json` |
| Collect bounded HDC device evidence or diagnose WebView DevTools forwarding | `device_evidence_bundle.py` | `python3 "$HARMONY_NEXT_SKILL_DIR/scripts/device_evidence_bundle.py" doctor --deveco-app <DevEco-Studio.app> --json` |
| Perform one bounded UI action with before/after evidence | `device_ui_action.py` | `python3 "$HARMONY_NEXT_SKILL_DIR/scripts/device_ui_action.py" tap --deveco-app <DevEco-Studio.app> --target <target> --artifact-dir <dir> --text "<visible-text>" --json` |
| Capture a running page and run an offline UI/UX audit report | `ux_audit_pipeline.py` | `python3 "$HARMONY_NEXT_SKILL_DIR/scripts/ux_audit_pipeline.py" doctor --deveco-app <DevEco-Studio.app> --python <python-with-ux-deps> --json` |
| Convert offline DevEco Profiler trace files into SQLite evidence summaries | `profiler_trace_audit.py` | `python3 "$HARMONY_NEXT_SKILL_DIR/scripts/profiler_trace_audit.py" doctor --deveco-app <DevEco-Studio.app> --json` |

Boundaries:

- These wrappers target an installed DevEco Studio / HVD environment. On a machine
  without that install, treat the `blocked` / `missingConfig` result as the answer;
  do not invent equivalent paths or flags.
- Evidence capture does not install, uninstall, start, stop, or mutate apps.
- If a wrapper is blocked or missing a useful workflow, fall back to official CLI
  evidence: `hdc list targets -v`, `hdc -t <target> shell uitest dumpLayout`,
  `screenCap`, `file recv`, `bm dump`, `aa dump`, and bounded `hilog`.
- The scripts carry upstream provenance metadata (`linhay/harmony-next.skills`);
  feedback fields are not wired to this project's workflow.

## Minimal Empty Ability scaffold

Use when a copyable HarmonyOS NEXT smoke fixture is needed without opening DevEco
Studio:

- Scaffold guide: `references/quickStart/ets/minimal-project-scaffold.md`
- Copyable template: `references/templates/empty-ability-app/`
- Validation entrypoints: `ohpm install`, `hvigorw --mode module -p module=entry@default
  assembleHap`, HDC install/start, `uitest dumpLayout`, and `uitest screenCap`.

## Answering constraints

- **Do not read the whole corpus.** Route through `KITS.md` / `TASK_MAP.md` /
  `INDEX.md` to the one bundled file that matches; the API snapshot is not local, so
  check the SDK `.d.ts` and online docs instead.
- **When unsure, check the source of truth.** API signatures, parameters, return
  values and since-versions come from the local SDK declarations and online docs,
  not from recalled experience.
- **Prefer declarative ArkUI.** Examples use `@Entry` / `@Component` / `build()`
  unless the document is explicitly about NDK or a system service.
- **Match the project's own rules.** Before writing `.ets`, apply the ArkTS
  restrictions, resource/i18n and semantic UI contract from `harmonyos-arkui`.
