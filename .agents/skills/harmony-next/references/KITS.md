# HarmonyOS Kit Navigation（Kit 识别与检索入口）

目的：先识别你要找的 Kit，再决定查哪份 bundled 指南，或去哪核对 API 签名。本文件不提供“准确 API 签名”——签名以本地 SDK `.d.ts` / NDK 头文件和华为在线文档为准。

## 如何用（渐进式披露）

1. 先看下面“常用 Kit 快速入口”，拿到关键词或模块前缀。
2. 概念/工作流问题：用 `rg` 在 `references/INDEX.md` 命中 bundled 指南或模板路径。
3. API 签名、入参、返回值、起始版本：查本地 DevEco SDK 声明（`ets/api` 下 `.d.ts`、`native` 下头文件），必要时再查华为在线文档。

## 常用 Kit 快速入口（优先看这里）

### AbilityKit（应用/能力/上下文）
- 关键词：`UIAbility` `AbilityStage` `Context` `Want` `ExtensionAbility`
- 模块前缀：`@ohos.app.ability.` `@ohos.ability.`
- 概念指南：`appBasics/应用模型与并发.md`、`appBasics/应用基础与包结构.md`
- API 核对：SDK 声明中的 `@ohos.app.ability.*` / `@ohos.ability.*`

### ArkUI（声明式 UI / 组件 / 节点）
- 关键词：`@Entry` `@Component` `build()` `FrameNode` `UIContext` `LazyForEach`
- 模块前缀：`@ohos.arkui.`
- 概念指南：`performanceAndStandards/应用体验与性能规范.md`、`multiDevice/一次开发多端部署指南.md`
- API 核对：SDK 声明中的 `@ohos.arkui.*`；本项目的 ArkUI 写法约束另见 `harmonyos-arkui` 技能

### ArkTS（语言特性/并发/容器）
- 关键词：`TaskPool` `Worker` `sendable` `collections`
- 概念指南：`appBasics/应用模型与并发.md`
- API 核对：SDK 声明中的 `@arkts.*` / 并发模块

### ArkData（数据/RDB/分布式/偏好）
- 关键词：`rdb` `distributed` `Preferences` `Udmf`
- 模块前缀：`@ohos.data.`
- API 核对：SDK 声明中的 `@ohos.data.*`

### MediaKit（音视频/相机/图像）
- 关键词：`Audio` `Video` `Camera` `Image`
- 模块前缀：`@ohos.multimedia.`
- API 核对：SDK 声明中的 `@ohos.multimedia.*`

### ConnectivityKit（网络/蓝牙/NFC/Wi-Fi）
- 关键词：`http` `socket` `bluetooth` `wifi` `nfc`
- 模块前缀：`@ohos.net.` `@ohos.bluetooth.` `@ohos.nfc.` `@ohos.wifi.`
- API 核对：SDK 声明中的 `@ohos.net.*` 等

### Security 相关（权限/密钥/认证）
- 关键词：`permission` `abilityAccessCtrl` `huks` `UserAuthentication`
- 模块前缀：`@ohos.abilityAccessCtrl` `@ohos.security.`
- API 核对：SDK 声明中的 `@ohos.abilityAccessCtrl` / `@ohos.security.*`

### NDK（C API / 头文件）
- 关键词：`NDK` `Node-API` `napi` `ArkUI Native` `ContentSlot` `NodeContent` `Rust` `FFI` `CMake`
- 主入口：`ndkGuides/NDK开发与Node-API指南.md`
- Rust 叠加模板：`templates/ndk-rust-ui/`
- UI 挂载入口：`native_node_napi.h`、`native_interface.h`、`ArkUI_NativeNodeAPI_1`
- API 核对：SDK `native` 目录下的 NDK 头文件

## Kit 全名单（仅用于识别名称）

- AREngine
- AVSessionKit
- AbilityKit
- AccessibilityKit
- AccountKit
- AdsKit
- AgentFrameworkKit
- AppGalleryKit
- AppLinkingKit
- ArkData
- ArkGraphics2D
- ArkGraphics3D
- ArkTS
- ArkUI
- ArkWeb
- AssetStoreKit
- AudioKit
- BackgroundTasksKit
- BasicServicesKit
- CANNKit
- CalendarKit
- CallServiceKit
- CameraKit
- CarKit
- CloudFoundationKit
- Common/Misc
- ConnectivityKit
- ContactsKit
- CoreFileKit
- CoreSpeechKit
- CoreVisionKit
- CryptoArchitectureKit
- DataAugmentationKit
- DataProtectionKit
- DeskTopExtensionKit
- DeviceCertificateKit
- DeviceSecurityKit
- DistributedServiceKit
- DriverDevelopmentKit
- DrmKit
- EnterpriseDataGuardKit
- EnterpriseSpaceKit
- FileManagerServiceKit
- FormKit
- FusionConnectivity
- GameServiceKit
- GraphicsAccelerateKit
- HealthServiceKit
- IAPKit
- IMEKit
- IPCKit
- ImageKit
- InputKit
- IntentsKit
- LiveViewKit
- LocalizationKit
- LocationKit
- MDMKit
- MapKit
- MechanicKit
- MediaKit
- MediaLibraryKit
- MultiDeviceKit
- MultimodalAwarenessKit
- MultimodalVocalAwarenessKit
- NearbyServiceKit
- NetworkKit
- NotificationKit
- OCRKit
- OneHopKit
- OpenLinkKit
- PacketTransmissionKit
- PaymentKit
- PushKit
- RecognitionKit
- ReaderKit
- RemoteCommunicationKit
- RingtoneKit
- ScanKit
- ScenarioFusionKit
- ScreenTimeGuardKit
- SensorServiceKit
- ServiceCollaborationKit
- ShareKit
- SpatialReconKit
- SpeechKit
- TelephonyKit
- TestKit
- UIDesignKit
- UniversalKeystoreKit
- UserAuthenticationKit
- VisionKit
- WalletKit
- WearEngine
- WeatherServiceKit
