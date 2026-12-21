# 真机检测清单（2026-12-22 变更后）

本轮改动只落在 ArkTS 与四语言资源：概览的启动状态卡、BugReport 的加密/不加密两条出口、
通知的「显示 App」动作、设置页的分组标题与 RunAs/Shizuku 置灰行，以及删掉 92 条未接线文案。
**内核 Go 与 NAPI 没有改动**，不需要重建 `libclash_core.a`，也不需要删 `libclash.so`。

手机充电期间无法操作真机，以下每一项都按「步骤 → 预期」写死，逐条执行即可；
每项后面留了记录位，验收结果写回本文件（或 `STATUS.md`）后提交。

## 0. 准备

```powershell
Set-Location 'F:\Code\front-end\Clash-for-Harmony'

# 构建
& 'F:\Program Files\Huawei\DevEco Studio\tools\node\node.exe' `
  'F:\Program Files\Huawei\DevEco Studio\tools\hvigor\bin\hvigorw.js' `
  --mode module -p module=entry@default -p product=default `
  -p requiredDeviceType=phone assembleHap --no-daemon

# 装机（目标应是 2LQ0224529006482）
& 'F:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\toolchains\hdc.exe' list targets
& 'F:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\toolchains\hdc.exe' install -r entry\build\default\outputs\default\entry-default-signed.hap
& 'F:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\toolchains\hdc.exe' shell aa force-stop com.github.kr328.clash.harmony
& 'F:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\toolchains\hdc.exe' shell aa start -a EntryAbility -b com.github.kr328.clash.harmony
```

截图（每次要留证的步骤都跑一遍）：

```powershell
$hdc = 'F:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\toolchains\hdc.exe'
& $hdc shell "snapshot_display -f /data/local/tmp/x.jpeg"
& $hdc file recv /data/local/tmp/x.jpeg "$env:TEMP\x.jpeg"
```

构建口径：`BUILD SUCCESSFUL`，ArkTS 告警仍是 12 条 syscap 基线（`CoreSecret.ets` 2 + `BugReportCrypto.ets` 10），
不允许出现新告警。当前这次构建已通过（`total=407 unused=0`）。

## 1. 概览：启动状态三态（NAV-4）

### 1.1 初始化态
1. 概览页，确认已有一个可用配置为「使用中」。
2. 点状态卡右侧「连接」。
3. 预期：连接过程中状态卡标题变成「Clash 正在初始化」，右侧是转圈而不是按钮；
   隧道起来后变成「运行中」，右侧变「断开」。

记录：

### 1.2 启动失败态
1. 制造一次内核拒绝启动：配置页 → 新建本地配置 → 文件名 `broken.yaml`，内容写
   `port: not-a-port` 这类非法值 → 保存 → 在配置卡菜单里设为使用中。
2. 回到概览点「连接」。
3. 预期：状态卡下方出现浅色卡片，第一行「Clash 启动失败」+ 右侧「连接」按钮，
   下面是「消息: …」（内核给出的解析错误），最下面「打开 BugReport」。
   同时出现一条错误 snackbar。
4. 点卡片里的「连接」：卡片消失，重新进入 1.1 的初始化态（换回正常配置后应能连上）。
5. 恢复：把正常的远程配置重新设为使用中。

记录：

### 1.3 内核死亡 / 错误态（ErrorCard 增加重试）
1. 隧道运行时执行：

   ```powershell
   & $hdc shell "ps -ef | grep com.github.kr328.clash.harmony"
   & $hdc shell "kill -9 <上面查到的 VPN 扩展进程 pid>"
   ```

2. 预期：概览状态卡进入「错误」，下面 ErrorCard 显示原因，并排两个按钮
   「连接」「打开 BugReport」（此前只有 BugReport 一个）。
3. 点「连接」应能重建隧道，通知恢复刷新。

记录：

## 2. BugReport 两种导出（HP-2）

1. 设置 → 帮助 → 点 BugReport 行。
2. 预期：底部弹出一个小面板，标题 BugReport，两行选项：
   「创建 BugReport」「创建 BugReport (不加密)」。
3. 选「创建 BugReport」→ 系统保存框 → 文件名 `clash-bugreport.bin` → 保存后 snackbar「BugReport 已保存」。
4. 再进一次，选「创建 BugReport (不加密)」→ 文件名 `clash-bugreport.txt` → 保存。
   用文件管理器打开这个 txt，确认：
   - 首行是 `=== Clash for Harmony BugReport ===`；
   - 能看到 core status / general config / listeners / profiles / traffic 五段；
   - **不包含** external controller 的 secret。
5. 取消保存框 → snackbar「已取消保存 BugReport」。

记录：

## 3. 通知动作（SY-2）

1. 连上隧道，下拉通知栏。
2. 预期：通知卡片「隧道运行中」下有**两个**按钮：「显示 App」「断开连接」。
3. 点「显示 App」→ 应用回到前台（概览页）。点通知本体也是同样效果。
4. 点「断开连接」→ 隧道停止，通知消失，概览回到「空闲」。
5. 已知不实现：参考端的「隐藏 App」「退出 App」两项没有做——常驻隧道通知不允许隐藏，
   UI 进程也可能随时被系统回收，没有「退出 App」这个动作对象。

记录：

## 4. 设置页层级（AP-3 / LN-1）

1. 设置 → 启动模式：
   - 基础模式的特性列表是 4 行，**不应**再出现 `\n-` 这样的字面反斜杠；
   - 下面两张灰卡：「特权模式 / 在 RunAs 中运行。 / 不支持」和
     「特权模式 / 在 Shizuku 中运行。 / 不支持」；
   - 点这两张灰卡没有任何反应，也不弹 toast。
2. 设置 → App：
   - 顶部有「App」小标题，下面是「自动启动」（仍为禁用态）；
   - 再下面是「UI」小标题，下面是「UI 模式 / 跟随系统」；
   - 点 UI 模式切成深色，标题与正文颜色正常。

记录：

## 5. 宽屏布局（NAV-2 / PX-6）——需要平板或折叠屏

代码侧已按 600vp 断点实现，手机上看不到，必须用宽屏设备（或 DevEco 的多设备预览/投屏到平板）确认：

1. ≥600vp 时底部浮岛变成左侧竖排导航（概览/配置/代理/设置），内容不遮挡。
2. 代理页每个组内一行 **两列**节点（`detectColumns()` 返回 2），组头吸顶仍正常。
3. 配置页卡片是双列网格，新建卡仍在首位。

记录：

## 6. 多语言（ja / ko / en）

系统语言切到日本語、한국어，各看一遍以下位置（本轮新增/改动的文案）：

- 启动模式：`不支持` 对应 `未対応` / `지원 안 됨`；
- 启动失败卡：标题、`消息: %1$s`；
- App 分组标题：`アプリ` / `앱`（UI 三种语言都是 `UI`）；
- 通知按钮：`显示 App` 的日/韩译法；
- BugReport 两个选项：加密与不加密两行都能正常换行、不截断。

记录：

## 7. 深色与纯黑

深色模式下重点看本轮新增的三块：启动失败卡（浅色底 + 次要文字）、ErrorCard 的双按钮、
BugReport 底部面板。要求文字与底色对比正常，无「白底白字」。

记录：

## 8. 回归项（本轮改动波及，必须再看一遍）

1. 连接 → 断开 → 再连接，状态卡与通知都跟着变（`toggleConnection` 加了启动失败记录）。
2. 概览状态卡在未连接时仍是「空闲 / 没有激活的配置文件」两种之一，不出现「启动失败」残留。
3. 帮助 → 复制诊断 仍可用（snackbar「已复制」）。
4. 诊断日志开关仍能影响下一次连接（关：`core.log` 无 `[probe]`；开：有 4 行 `[probe]`）。
5. 通知权限被拒时：连接仍成功，只是没有通知（不应反复弹权限框）。
6. 设置页其它分类（入站/配置/网络/帮助）没有因为资源裁剪而出现空文案
   （已校验 407 键全部被代码引用，`unused=0`，但真机上仍要看一遍）。

记录：

## 结果回填

| 项 | 结果 | 备注 |
| --- | --- | --- |
| 1.1 初始化态 | 待测 | |
| 1.2 启动失败态 | 待测 | |
| 1.3 内核错误态双按钮 | 待测 | |
| 2 BugReport 两种导出 | 待测 | |
| 3 通知双按钮 | 待测 | |
| 4 设置层级 | 待测 | |
| 5 宽屏两列/侧栏 | 待测（需平板） | |
| 6 三语言 | 待测 | |
| 7 深色/纯黑 | 待测 | |
| 8 回归项 | 待测 | |
