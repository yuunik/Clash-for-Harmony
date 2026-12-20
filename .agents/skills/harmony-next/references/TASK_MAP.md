# Task-Driven Index

任务先映射到推荐 Kit 与 bundled 目录；API 签名以本地 SDK `.d.ts` / NDK 头文件和在线文档为准。

## UI & Layout
- 推荐 Kit: ArkUI
- 关键词: ArkUI, List, Grid, Tabs, Navigation, Component
- bundled 目录: `multiDevice/`（自适应/响应式）、`performanceAndStandards/应用体验与性能规范.md`
- API 核对: SDK 声明 `@ohos.arkui.*`

## App LifeCycle
- 推荐 Kit: AbilityKit
- 关键词: UIAbility, AbilityStage, Context, Want, ExtensionAbility
- bundled 目录: `appBasics/应用模型与并发.md`、`appBasics/应用基础与包结构.md`
- API 核对: SDK 声明 `@ohos.app.ability.*`

## Network
- 推荐 Kit: NetworkKit, ArkWeb
- 关键词: rcp, http, socket, Web
- API 核对: SDK 声明 `@ohos.net.*` / `@ohos.web.*`；WebView CDP 证据见 `ideGuides/ArkWeb WebView CDP调试与字段到达证明.md`

## Media
- 推荐 Kit: MediaKit, CameraKit, ImageKit
- 关键词: Audio, Video, Camera, Image
- API 核对: SDK 声明 `@ohos.multimedia.*`

## Data Management
- 推荐 Kit: ArkData
- 关键词: rdb, Preferences, DataObject, distributedData
- API 核对: SDK 声明 `@ohos.data.*`

## IDE & Development
- 推荐目录: `ideGuides/`
- 私有未公开接口入口：`ideGuides/DevEco模拟器私有接口与AI自动化.md`
- IDE 私有未公开接口入口：`ideGuides/DevEco Studio IDE私有接口与AI自动化.md`
- 关键词: 签名, Signing, 证书, Profile
- 关键词: 模拟器, Emulator, Simulator, 真机, 运行
- 关键词: 调试, Debug, 断点, LLDB
- 关键词: 日志, Log, HiLog, 故障分析, FaultLog
- 关键词: 命令行, CLI, hdc, ohpm, hvigor, 自动化
- 关键词: DevEco Studio, HarmonyOS Emulator, uitest, aa, bm, hidumper, 私有接口, 免 IDE 启动, HVD
- 关键词: DevEco Studio IDE, CodeGenie, MCP, LanceDB, devecostudio://, ArkUI Inspector, Previewer, Profiler, Doctor, Diagnostic, FaultLog, UxTestService
- 关键词: 独立工具包, Standalone CLI, OHOS_BASE_SDK_HOME, 环境变量, CI/CD配置
- 命中方式: 在 `INDEX.md` 中按 `ideGuides/` 前缀过滤

## Performance & Optimization
- 推荐目录: `performanceAndStandards/`
- 关键词: Profiler, 性能, 调优, 卡顿, 丢帧, Jank, FPS
- 关键词: CPU分析, Call Tree, 热点函数
- 关键词: 内存泄漏, Snapshot, GC, 耗电量
- 关键词: 延迟, 启动优化, AppStartup, LazyForEach
- 命中方式: 在 `INDEX.md` 中按 `performanceAndStandards/` 前缀过滤

## App Basics & Architecture
- 推荐目录: `appBasics/`, `multiDevice/`, `continuation/`
- 关键词: HAP, HAR, HSP, 包结构, 共享包
- 关键词: Stage模型, FA模型, UIAbility, ExtensionAbility
- 关键词: 并发模型, TaskPool, Worker, Event Loop
- 关键词: 一次开发多端部署, 一多, 自适应布局, 响应式布局, 断点, 栅格
- 关键词: 自由流转, 跨端迁移, 多端协同, Continuation
- 命中方式: 在 `INDEX.md` 中按上述目录前缀过滤

## NDK & Native
- 推荐目录: `ndkGuides/`
- 可复制 Rust 入口: `templates/ndk-rust-ui/`
- 关键词: NDK, ArkUI Native, Node-API, napi, ContentSlot, NodeContent, C++, Rust, FFI, CMake, 跨语言互调
- API 核对: SDK `native` 目录 NDK 头文件

## Publishing
- 推荐目录: `publishing/`
- 关键词: 上架, 发布, AGC, AppGallery Connect, 审核, Profile
- 命中方式: 在 `INDEX.md` 中按 `publishing/` 前缀过滤

## Testing
- 推荐目录: `testing/`
- 关键词: 测试, Hypium, 单元测试, UI测试
- 关键词: 自动化测试, 断言, Mock, By定位
- 关键词: AI辅助编程, CodeGenie, 代码生成
- 命中方式: 在 `INDEX.md` 中按 `testing/` 前缀过滤
