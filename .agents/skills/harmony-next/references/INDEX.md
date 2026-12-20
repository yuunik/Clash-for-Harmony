# Bundled Reference Index

This index lists the guides, templates and scripts bundled in this trimmed
`harmony-next` skill. The upstream offline `JsEtsAPIReference/` API snapshot is
**not** included: for an API signature, parameter, return type, or since-version,
check the local DevEco SDK `.d.ts` / NDK headers and Huawei online docs (see
`../SKILL.md` → "What is NOT bundled").

Paths below are relative to this `references/` directory.

## Navigation

- `KITS.md` — Kit identification: keywords and module prefixes.
- `TASK_MAP.md` — task-driven map to the recommended Kit and bundled directory.

## App basics and architecture

- `appBasics/应用基础与包结构.md` — HAP/HAR/HSP package structure and module layout.
- `appBasics/应用模型与并发.md` — Stage model, UIAbility/ExtensionAbility, concurrency, TaskPool/Worker.
- `continuation/自由流转与跨端协同指南.md` — continuation, cross-device migration and multi-device collaboration.
- `multiDevice/一次开发多端部署指南.md` — adaptive/responsive layout, breakpoints and grid.

## Releases

- `harmonyos-releases/api-26-release.md` — API 26.0.0 release notes and SemVer versioning notes.

## IDE, signing and diagnostics

- `ideGuides/应用签名指南.md` — signing, certificates and profiles.
- `ideGuides/运行与环境配置指南.md` — environment and run configuration.
- `ideGuides/命令行工具指南.md` — command line tools and build CLI overview.
- `ideGuides/独立命令行工具配置手册.md` — standalone CLI download, install and PATH setup.
- `ideGuides/调试与日志分析.md` — debugging, HiLog and fault analysis.
- `ideGuides/AI辅助编程指南.md` — AI-assisted programming workflow.
- `ideGuides/ArkWeb WebView CDP调试与字段到达证明.md` — WebView DevTools forwarding and CDP field-arrival evidence.
- `ideGuides/DevEco Studio IDE私有接口与AI自动化.md` — DevEco Studio private interfaces and automation.
- `ideGuides/DevEco模拟器私有接口与AI自动化.md` — Emulator/HVD, hdc, uitest, aa, bm, hilog, hidumper automation.

## NDK and native

- `ndkGuides/NDK开发与Node-API指南.md` — Node-API, ArkUI Native UI, threading rules, CMake linking.
- `templates/ndk-rust-ui/` — copyable Node-API/Rust bridge fixture (entry ArkUI page, C++/FFI, Rust crate).

## Performance and standards

- `performanceAndStandards/性能调优与Profiler指南.md` — Profiler, CPU/memory/frame/startup analysis.
- `performanceAndStandards/应用体验与性能规范.md` — application experience and performance standards.

## Publishing

- `publishing/应用上架与发布指南.md` — AGC configuration, release and review flow.

## Quick start

- `quickStart/ets/概述.md` — quick-start overview.
- `quickStart/ets/创建一个新工程.md` — create a new project.
- `quickStart/ets/编写第一个页面.md` — first page.
- `quickStart/ets/编写第二个页面.md` — second page and routing.
- `quickStart/ets/实现页面跳转.md` — page navigation.
- `quickStart/ets/使用真机运行应用.md` — run on a real device.
- `quickStart/ets/恭喜您.md` — quick-start completion.
- `quickStart/ets/minimal-project-scaffold.md` — minimal fixture description.
- `quickStart/ets/public_sys-resources/` and `quickStart/ets/zh-cn_image_*.webp` — guide images referenced by the pages above.

## Templates

- `templates/empty-ability-app/` — Empty Ability smoke fixture (EntryAbility, Index page, SmokeCounter, resources).
- `templates/ndk-rust-ui/` — NDK/Rust UI bridge fixture.

## Testing

- `testing/应用测试与Hypium指南.md` — Hypium unit and UI testing, assertions and By locators.

## Scripts

Reference wrappers live in `../scripts/`; their purpose and first command are listed
in `../SKILL.md` → "Reference wrappers (scripts/)".
