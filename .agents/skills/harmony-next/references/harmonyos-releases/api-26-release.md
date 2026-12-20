# HarmonyOS SDK 26.0.0（API 26）发布追踪

更新时间：2026-09-15

## 当前结论

华为开发者文档中心列出的 **HarmonyOS SDK 26.0.0 Release** 于 2026-08-29 发布，底座为 OpenHarmony SDK `Ohos_sdk_public 26.0.0.105`，对应 API Version `26.0.0 Release`。本项目 `compileSdkVersion 26.0.1`、compatible/target `26.0.0`，落在该基线之上。

本目录不打包离线 API 快照；涉及 API 26 新增、变更或废弃接口时，先查华为在线 API Change List，再到本地 DevEco SDK 的 `.d.ts` / NDK 头文件核对签名。

## 版本号注意事项

从 API 26.0.0 开始，HarmonyOS API 版本号统一采用 SemVer（`X.Y.Z`）格式，取代此前以括号标识 API level 的版本写法。文档、构建配置和问题反馈中应保留完整的 `26.0.0`，不要把它简写成无法区分 Release/Beta 的 `26`。

## 适配入口

- 官方发布总览：[HarmonyOS SDK 26.0.0 Release](https://developer.huawei.com/consumer/cn/doc/doccenter-release-notes/overview-2600)
- 版本号规则：[API 版本号说明](https://developer.huawei.com/consumer/cn/doc/doccenter-release-notes/version-number-26)
- 升级指南：[Upgrading to 26.0.0](https://developer.huawei.com/consumer/en/doc/harmonyos-releases/upgrade-adaptation)
- API 差异：在华为文档中按 Kit 查看“APIs Introduced in 26.0.0 Release”列表，并以本地 SDK 声明文件核对具体模块与签名。
