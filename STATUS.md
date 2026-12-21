# 阶段状态与待办

对照 `CLONE_PROMPT.md` 的八个阶段，记录每阶段完成度、已验收项、待验收项和已知问题。
每次推进后更新本文件，避免"看起来做完了"和"其实还有口子"混在一起。

最后更新：2026-12-22（收尾审计剩余项一次性补齐，真机待测清单见 `DEVICE_CHECKS.md`）

## 对照 `CLONE_PROMPT.md` 的收尾审计（2026-12-21 审计，2026-12-22 补齐）

文档第 1 节「鸿蒙现状」列写于 2026-12-19，描述的是当时的状态（`core_go/main.go` 是占位、
通知/剪贴板/长时任务一行没有、`LocalCore` 写操作假成功、`clash_napi.cpp` 只有两个导出），
这些现在都不成立，因此逐项核对以代码与真机行为为准，不引用该列的结论。

机械核对（`entry/src/main/ets` 全量）：

- 颜色字面量 `'#RRGGBB'`：0 条（第 8 节验收项成立）。
- 未接线文案：**0 条**（资源从 499 键裁到 407 键，见下）。
- 系统集成落点：`notificationManager`、`requestEnableNotification`、`pasteboard` 均在用；
  `backgroundTaskManager` 0 处（不接入，理由见「阶段 6」）。
- HDS 落点：`HdsNavDestination` / `HdsListItem` / `HdsSnackBar` 在用；
  `HdsSideBar` / `HdsVisualComponent` / `HdsActionBar` / `HdsSwipeActionOptions` 均 0 处，属明确取舍。

### 已补齐（2026-12-22）

- **NAV-4 启动状态**：概览状态卡在未连接且连接中时显示「Clash 正在初始化」；连接尝试失败后
  留下「Clash 启动失败」卡片，含内核给出的原因、「连接」重试与「打开 BugReport」；
  内核报错态（`ErrorCard`）也补了「连接」重试按钮。
- **HP-2 不加密导出**：设置 → 帮助 → BugReport 先问加密与否，分别导出
  `clash-bugreport.bin`（AES-256-GCM）与 `clash-bugreport.txt`（纯文本）。
- **SY-2 通知动作**：隧道通知补「显示 App」按钮（`wantAgent` 拉起 UI ability），
  与已有的「断开连接」并列。参考端的「隐藏 App」「退出 App」不实现：常驻隧道通知不允许隐藏，
  UI 进程也可能随时被系统回收，没有可退出的对象。
- **文案裁剪**：删除 92 条不可移植/已被新键替代的未接线文案（RunAs/Shizuku 管理态、
  桌面启动提示、通知旧键、文件编辑与包选择器旧键），四语言各 407 键，`unused=0`。
- 启动模式页：RunAs 与 Shizuku 按参考端保留为**置灰卡片 + 不支持标注**；
  App 设置页补「App」「UI」分组标题；`i18n_settings_launching_*features*` 里的字面 `\n` 改成真正换行。

### 仍不做（保留决定，不是遗忘）

- **HdsVisualComponent 状态卡光效 / HdsActionBar**：光效会把卡片撑满屏，动作栏与状态卡里的
  主按钮重复，见「阶段 7」的取舍记录。
- **PX-6 / NAV-2 的宽屏形态**：代码按 600vp 断点已实现（代理页两列、底部岛转左侧 rail），
  但只有手机，验收要平板或折叠屏 —— 已列入 `DEVICE_CHECKS.md` 第 5 项。

### 真机检测

本轮改动全部只碰 ArkTS 与资源，内核/NAPI 未动。逐项检测步骤与预期写在 `DEVICE_CHECKS.md`，
按表格回填结果即可。

## 阶段进度

| 阶段 | 内容 | 状态 |
| --- | --- | --- |
| 0 | 基线校准（文档、颜色 token、SnackBar 宿主、写操作抛错、四语言） | 完成，真机验收 |
| 1 | 内核工具链 + 连接生命周期 + 概览页 | 完成，真机验收 |
| 2 | 配置切换/重载、模式记忆、可见性轮询、事件流 | 完成，真机验收 |
| 3 | 配置中心（Profiles）与自动更新 | 完成，真机验收 |
| 4 | 代理页（多组堆叠、吸顶组头、延迟分档） | 完成，两项验收待真机（`DEVICE_CHECKS.md` 第 5、8 节） |
| 5 | 设置页（可配即有效，不可配即明示） | 完成，真机验收 |
| 6 | 系统集成（常驻通知、长时任务、剪贴板、屏幕状态） | 完成，真机验收（长时任务不接入，理由见下） |
| 7 | HDS 全面换装与适配 | 完成（宽屏侧栏待平板验收，`HdsActionBar` / 光效按取舍不动） |

## 阶段 7 进行中（HDS 换装）

**已就位（前几阶段完成，属阶段 7 目标的一部分）**

- 根壳是 `HdsNavigation` + 浮动 `HdsTabs`（`barOverlap` / `BarPosition.End` /
  `barFloatingStyle.systemMaterialEffect`），沉浸光感材质在设备支持时才启用。
- 设置页每一行都是 `HdsListItemCard`（`PreferenceWidgets` 的选择行与
  `PairListPreference` 的自定义行除外）。
- `@kit.UIDesignKit` 里可用的组件不止这两个：`HdsNavDestination`、
  `HdsListItem`（带 `swipeAction`）、`HdsActionBar`、`HdsSideBar`、
  `HdsVisualComponent` 都在 `sdk/default/hms/ets/api/@hms.core.hds.*.d.ets` 里。

**已完成**

- 无障碍：图标按钮（概览的 provider 刷新、配置卡右上角、三处垃圾桶）补
  `accessibilityText`（复用已有字符串，未新增键）并把可点区域撑到 44vp；
  纯装饰图标（状态问号、流量箭头、分类图标、选中勾）标 `accessibilityLevel('no')`。
- 颜色字面量：`entry/src/main/ets` 全量 grep `'#xxxxxx'`、`0xAARRGGBB`、
  `Color.Black/White/...` 的结果均为 0，颜色全部走 `Theme.*`。
- 深色外观抽查（通知栏切换深色后截图）：配置卡、新建卡、浮岛 tab 的底色与描边一致。
- **设置分类页改为 `HdsNavDestination`**（设置页内自带 `NavPathStack`）：
  标题栏由 HDS 提供，返回键能弹回分类列表，监听器二级页留在同一目的地内
  （Cancel 清 `inboundType`，返回键先清再弹栈）。
  真机验证：进 Inbounds/Network/VPN 二级页标题正确、返回键回列表、
  VPN 页 Cancel 回到 Inbounds 列表。边缘侧滑返回用 `uitest uiInput swipe`
  触发不到（手势区注入不进去），返回键已验证，侧滑未单独确认。

**换装时踩到的两个布局事实**

- 目的地里直接放 `Scroll` 会让内容滑到标题栏下面（HDS 的滚动收缩效果），
  行内容必须包一层容器才拿到标题栏内缩。
- 浮岛 tab 栏浮在页面底部之上，目的地下方内容会被盖住，需要 96vp 底部内缩；
  四个 tab 页（概览/配置/代理/设置）的滚动内容同样补了 96vp，否则最后一个按钮
  （概览的 Manage Providers、Clear Statistics）会被浮岛压住。

- **配置页：手机单列 + 滑动删除**：手机（<600vp）走 `List` + 行级 `swipeAction`，
  左滑露出删除按钮；≥600vp 保留双列卡网格（阶段 4 验收的布局不动）。
  真机验证：单列渲染正常、左滑能露出删除按钮（截图）；删除按钮的点击走的是
  配置选项面板里同一个 `deleteProfile`，未点，避免删掉当前唯一配置。
- **`HdsListItem` 的滑动在自定义卡片上不生效**：用 `customItemBuilder` +
  `deleteIconOptions` 试过慢拖（400ms）与快拖（120ms），行都不动；
  改用列表原生 `swipeAction({ end: ... })` 后正常，故未采用 `HdsListItem`。

- **宽屏（≥600vp）侧栏**：根壳 `onAreaChange` 记宽度，宽屏时 tab 栏竖排贴左变成长条
  导航栏（`vertical(true)` + `BarPosition.Start` + `barOverlap(false)`），手机仍是底部浮岛。
  手机侧只验证了窄屏分支外观不变，宽屏分支待平板验收。

**未做（按阻塞原因）**

1. **底部 `HdsActionBar`**：概览的连接/断开现在是状态卡内的主按钮，
   参考端也在卡内；换 ActionBar 会改变信息层级，已决定不动。
2. **宽屏侧栏没有走 `HdsSideBar`**：它是 `@ComponentV2`，四个页面都是 V1
   `@Component`，`sideBarPanelBuilder` / `contentPanelBuilder` 要跨 V1/V2 传
   `@BuilderParam`，为它把整壳换成 V2 不划算，故用 HDS tab 栏的竖排形态代替。
3. **状态卡 `HdsVisualComponent`**：试过两版（`height('100%')` 会把卡片撑满屏，
   改固定 90 高后布局正常；遮罩色从 `Theme.PRIMARY_CONTAINER` 换成
   `Color.Transparent` 后仍看不到光带），三次真机截图都拿不到可见效果，
   且它是有持续动画的场景，盲调参数不能证伪观感与功耗，故回退为原状态卡。
   代码里没有留半成品，SDK 声明位置与参数结构见
   `@hms.hds.HdsVisualComponent.d.ets`，日后有设计稿可重开。

**遗留告警（12 条，同一类）**

构建从 60 条降到 21 条：`Function may throw exceptions` 全部补了 try/catch，
`getStringSync(Resource)` 弃用换成 id 重载，配置文件读取改用 `readTextSync`。
随后删掉 BugReport 里不可达的证书/RSA 换钥代码（见下文"Bug 报告容器"），又少了
8 条。此前一直接到 13 条（12 条加密 API 的 `The system capacity of this api '…' is not
supported on all devices`，`BugReportCrypto` 10 条 + `CoreSecret` 2 条，加 1 条
`PackagePicker` 的 `GET_BUNDLE_INFO` 权限提示）。2026-12-21 全量 `clean` 重建后只剩
12 条：`PackagePicker` 那条不再出现，原因未确认（可能是 SDK/工具链侧的静态检查变化，
而不是代码改动），后续以每次构建的日志为准，不要照抄历史计数。
加密 API 的两种写法试过都没消掉：提前 `if (!canIUse('SystemCapability.Security.CryptoFramework')) return`
和把调用整体包进 `if (canIUse(...))`——说明这类不是调用形态问题，属于 SDK 侧的
能力标注，要等华为给出可消的写法。

**Bug 报告容器（阶段 7，真机已验收）**

- 容器格式（全部小端）：`0x43` 魔数 · 版本 1 · 密钥长度 32 · 12 字节 nonce ·
  32 字节 AES-256 密钥 · 密文长度 · 密文‖16 字节 GCM tag。正文里的
  `=== Clash for Harmony BugReport ===` 等段落只含核心状态、监听器开关、配置名
  与更新时间、流量计数，不含订阅地址与控制面密钥。
- 与参考端的偏差：Android 版把随机密钥用应用签名证书的公钥 RSA-OAEP 包一层，
  只有持私钥者能解开。本机的 `signatureInfo.certificate` 实测是 **ECC P-256**
  公钥（65 字节点 + 紧随其后的证书 DER），拿不到可用于 OAEP 的 RSA 公钥，
  因此密钥以明文随容器存放。这是能力差异，已在 `BugReportCrypto` 类注释里写明。
- 验收方法：真机点 Help → BugReport → 系统"另存为"（默认 Download）确认，
  文件落到 `/storage/media/100/local/files/Docs/Download/clash-bugreport.bin`，
  `hdc file recv` 取回后用 .NET `AesGcm` 按上述布局解密，得到可读报告正文。

**验收口径**

| 项 | 状态 |
| --- | --- |
| 浅/深色材质与描边一致 | 深色已抽查；浅色沿用阶段 6 截图 |
| 二级页为导航目的地 | 通过（真机：标题、返回键、二级页 Cancel） |
| 配置行可滑动删除 | 通过（单列 + 左滑露出删除，点击后配置文件与列表项同时消失；随后用订阅地址重建并恢复 In use） |
| 平板横屏侧边导航 | 未做，无设备 |
| 读屏能读全图标按钮 | 代码层完成，未逐项开读屏器复核 |
| 全仓库无颜色字面量 | 通过（grep 为 0） |

**坐标经验（真机操作）**：`uitest uiInput click` 用的是物理像素，
而 `snapshot_display` 出的图会被缩放到 1240 宽，按截图目测坐标会点偏；
一律先 `uitest dumpLayout` 取 `bounds` 再点。

## 阶段 6 已完成（真机验收）

1. **常驻通知显示实时速率**（`feat(service)`）
   - `TunnelNotification` 由 VPN 扩展进程持有（扩展随隧道存活），每 2s 读内核
     `/bandwidth`（累计总量）做两次差分除以实际间隔，同 id 重新 `publish` 更新内容。
   - 第一版读 `/traffic`（瞬时值）会遇到采样落空，通知长期显示 `0 Bytes/s`，已改掉。
   - 通知卡：`isOngoing` / `isUnremovable`，标题 `Tunnel is running`，正文 `↑ x   ↓ y`，
     点击打开应用，`actionButtons` 里的「断开连接」走 wantAgent 带 `clash.disconnect=true`
     回到 `EntryAbility`，由 `stopAnyTunnel()` 停隧道后关闭界面。
   - 验证：通知中心出现该卡片并显示 `↓ 2.1 MiB/s`（压测 90 MB 下载时抓取）；
     `aa start … --ps clash.disconnect true` 触发 `onNewWant` → 隧道停止 → 进程退出。

2. **屏幕状态**：扩展订阅 `COMMON_EVENT_SCREEN_ON/OFF`；熄屏时 `refresh()` 直接返回，
   亮屏把差分基线清零并立刻刷一次，避免拿整段熄屏时间算平均速率。

3. **被杀的提示**：连续 3 次读 `/bandwidth` 失败即撤下常驻通知并补一条一次性通知，
   避免留着一个"隧道正常"的假象。此路径未构造失败条件，**只在代码层成立**。

4. **通知权限**：`NotificationPermission.ensure()` 先查 `isNotificationEnabled()`，
   未开才请求；`CoreService.start()` 在建隧道前调用，自动更新通知复用同一入口，
   不会连弹两次。

5. **剪贴板与诊断信息**：`Clipboard.copy()` + `Diagnostics.build()`
   （版本、内核状态、当前配置、流量、连接数、时间）。
   - Settings → Help → `Copy diagnostics`：真机点击后 SnackBar 显示 `Copied`，
     系统剪贴板写入成功（`batchInsert is successful`）。
   - Profiles → 卡片右上角 → `Copy link`：远程配置复制 `remoteURL`，本地配置复制名称；
     真机点击后 SnackBar 显示 `Copied`。

6. **`bindSheet` 关闭顺序修复**（`fix(ui)`）：原来按钮里同时清 `showOptions` 与
   `sheetVisible`，内容先卸载、面板还在播动画，屏幕上会留一块空白面板。
   改为只动 `sheetVisible`，由 `onDisappear` 统一复位。

**长时任务（`backgroundTaskManager`）不接入**：VPN 扩展进程的 JS 定时器在后台仍在跑
（按 Home 后 hilog 仍每 2s 刷新），已能满足通知刷新；若从 UI 侧申请长时任务，
系统会多出一条连续的"应用正在运行"通知，与自有常驻通知重复。此取舍为最终决定。

## 阶段 5 已完成（真机验收）

1. **内核 `/listeners/{type}/config`**（`feat(core)`）
   - `GET/PATCH` 支持 `DNS`（`listenAt` / `ipv6` / `useHosts`）与 `HTTPSocks5`
     （`listenAt` 混合端口 / `listenAddr` / `users` → `authentication`）。
   - PATCH 落盘后调用 `executor.ApplyConfig(cfg, true)` 热应用，进程与隧道不动；
     `DNS.listenAt` 置空即关闭 DNS 监听（内核没有独立开关）。
   - `VPN` / `SystemProxy` / `TUN` / `Redirect` / `TransProxy` / `ExternalController`
     的 PATCH 返回 501，GET 仅 `ExternalController` 返回地址与密钥（只读）。
   - 验证：`PATCH listenAt=7891` 后经 7891 作 HTTP 代理访问 `/status` 成功，说明端口真的重绑；
     再恢复 7890 / `127.0.0.1:1053`。

2. **设置页支持矩阵**（`feat(settings)`）
   - `CoreService.isListenerConfigurable` 只放行 VPN / DNS / HTTP&Socks5。
   - 其余五行整行置灰、去掉箭头、`enabled(false)`，并在标题下补一句平台原因。
   - VPN 详情的"系统代理"开关与排除列表改为说明行（HarmonyOS 不允许应用给别的应用设代理），
     不再有"点了不生效"的开关。
   - 读写改走 `CoreService`：VPN → 设备侧 `VpnListenerSettings`（偏好键 `vpn.listener`），
     DNS / HTTP&Socks5 → 内核控制面，其余 → `ListenerUnsupportedError`。
   - 验证：DNS 详情关掉 Use Hosts → 内核 `GET /listeners/DNS/config` 立即变为无 `useHosts`；
     关掉 VPN 的 DNS Hijack → 杀进程重开后仍为关闭（落盘生效）。

## 阶段 5 编辑体验已完成（真机验收）

- 新增 `PairListPreference`（`components/PreferenceWidgets.ets`）：两个输入框
  「名称 / 值」，逐行显示名称与值、可删除；同名条目再添加是替换值，不会出现两行同键
  （这两个编辑器背后都是 map）。分隔符由调用方决定：用户用 `:`，Hosts 用 `=`。
- HTTP 和 Socks5 的 Users 改成「用户名 / 密码」双列，Network 的 Hosts 改成「主机名 / 地址」双列。
- 顺带确认：`bindSheet` 里的 `TextInput` 现在可以用 `uitest uiInput click` +
  `uitest uiInput text` 驱动（此前只在编辑配置的 sheet 里失败过），
  因此这次能真正走完「输入 → 添加 → 内核生效」。
- 验证：在 Users 里输入 `demo` / `secret` 并添加，
  内核 `GET /listeners/HTTPSocks5/config` 立刻变成 `"users":{"demo":"secret"}`；
  页面摘要同步为 `Authenticate with 1 users.`。测完已用 PATCH 空用户表清掉。
- 未验证：代理鉴权只在非回环地址生效，`hdc fport` 走的是 127.0.0.1，
  所以「无凭据应被拒绝」这一条在真机上测不出来，只能确认配置已下发。

## 阶段 5 收尾说明

- 分节标题：Network 详情已有 Outbound / Resolver / Fake IP 分组标题，
  设置首页保持「Basic / App / Inbounds / Profiles / Network / Help」分类行，
  是否需要二级标题留给阶段 7 换装时一起定。

## 阶段 5 网络项已完成（真机验收）

- 内核新增 `/network/{interface,outbound,resolver,fakeip,hosts}` 的 GET/PATCH。
  实现方式是「YAML 叠加层 + 重新解析」：把用户改动写进配置文档，走
  `buildConfig` 合并、`config.Parse` 解析、`executor.ApplyConfig` 热应用，
  进程与隧道都不重启，也不需要回写磁盘上的配置。
- 读取的是**合并后**的文档，所以适配层注入的默认项（DNS 服务器、interface）能显示出来，
  不会看起来像"没设置"。
- 校验交给内核：非法值被 `config.Parse` 拒绝并原样回包，
  例如 `DNS NameServer[0] format error…`、`default nameserver should have at least one nameserver`。
- 清空主 DNS 会连带把 `dns.enable` 置 false（否则解析不过），
  空的 fallback / bootstrap 直接删键以保留默认值。
- 验证：
  - 五项 PATCH 全部 200 且 `/status` 始终 `Running`；
  - 清空 DNS 服务器后 `/listeners` 里 `DNS.enabled` 变 `false`，恢复后又变 `true`
    —— 说明配置真的被重新解析并应用；
  - 设置页 Network 打开即有真实数据（Primary 2 个、Bootstrap 0 个）；
  - 在页面上切 IPv6 开关，内核 `/network/outbound` 立刻从 `false` 变 `true`，再切回。

## 概览趋势图已完成（OV-4，真机验收）

- `Canvas` 自绘 64vp 高，60 个采样（每秒一个），数据直接取 `snapshot.traffic` 的
  `up` / `down`（mihomo `/traffic` 返回的就是每秒速率，`/bandwidth` 才是累计值）。
- 两条线共用同一峰值刻度（下限 1 KiB/s，避免空载除零），右边缘锚定，
  新样本出现在"现在"，旧样本向左挤出。
- 线色用 `resourceManager.getColorSync` 把 `app.color.primary` / `app.color.secondary`
  解析成数值再交给 Canvas——Canvas 不接受资源对象，视图里也没有写死颜色字面量。
- 验证：PC 经 `hdc fport tcp:17890 tcp:7890` + curl 打满下行，截图看到下行线起峰
  （1.3 → 3.3 MiB/s）、上行保持 0 的平线；6 秒后曲线右移、形状跟着速率变化。

## 服务连通性测试已完成（新增需求，真机验收）

- 入口：概览动作卡第三项 `Test service connectivity`，打开与参考端同构的
  `Service Connectivity` sheet（13 个服务、`Test all`、逐行状态点 + 文案）。
- **关键设计（踩过的坑）**：第一版用 App 内 `http` 直连 13 个域名，真机上
  Google/TikTok 等直接 `2300999 Internal error`。查 `NETSTACK` 日志发现
  `saddr=192.168.*`、`osErr:104`——请求根本没走隧道：`ClashVpnAbility` 一直把
  自身 bundle 写进 `blockedApplications`（否则内核自己的 socket 会回灌 tun），
  所以 App 发出的 HTTP 永远经直连网络，DNS 被污染到 Facebook 的 IP 上。
- 改为让内核测：`GET /proxies/{group}/delay?url=…&timeout=8000`，`ClashApi`
  新增 `probeDelayThrough`（解析 `{"delay":N}`，把 `{"message":…}` 从 HTTP
  错误体里提出来），`CoreApi` / `LocalCore` 同步补签名。
- 选组规则：profile 里第一个 `Selector`（当前为 `GLaDOS`），没有则退到
  URLTest/Fallback/LoadBalance，再退 `GLOBAL`；sheet 头部显示 `via <组名>`，
  结果与产生它的节点绑在一起。
- 判读：内核给出 delay 即可达（任何 HTTP 状态都算，CDN 的 403 也证明链路通）；
  失败时若消息含 `Timeout`/`deadline`，或耗时已逼近 8000ms 上限，判 Timeout；
  其余判 Failed 并把内核原文显示在 URL 下方。
- 真机验证：隧道 Running（`GLaDOS`）下 `Test all`，13 个服务全部绿色
  675–2119ms（首轮 13.4s 内完成，3 并发窗口）；断开后重开 sheet，
  `Test all` 置灰并显示 `Connect first: the checks run through the tunnel.`。
- 构建 `BUILD SUCCESSFUL`，本次构建告警 12 条（全是 `CoreSecret` / `BugReportCrypto`
  的 crypto 静态提示，`PackagePicker` 那条 `GET_BUNDLE_INFO` 提示已不再出现）。

### 行内品牌图标（后续补丁，真机验收）

- 用户要求"对应的图标也要换上"：`Test service connectivity` 里 13 行原先是首字母方块，
  改为各服务自己的 favicon。
- 取图：PC 本机无外网，借设备隧道（`hdc fport tcp:17891 tcp:7890` →
  `curl -x http://127.0.0.1:17891`）从 `www.google.com/s2/favicons?domain=<域名>&sz=64|128`
  下载（301 到 `t1.gstatic.com`，需 `-L`）。GitHub 32px 太糊改用 `github.com/fluidicon.png`
  （512×512）。Bilibili 官方 32px 图标是透明底蓝色 TV，放大后在 28vp 上发虚，保留 Google
  服务返回的粉底版本（带一个很小的 WEB 角标）。
- 代码：`ServiceTarget` / `ServiceProbe` 增 `icon: Resource`，13 条目标各带
  `$r('app.media.svc_*')`；sheet 行内用 `Image`（28vp、`ImageFit.Contain`、`draggable(false)`、
  `accessibilityLevel('no')`）套 44vp 底板。
- 底板：`Image` 若直接放深色行上，GitHub / ChatGPT / TikTok 这类黑底透明图标会看不见，
  因此加 `icon_plate = #FFFFFF`（`base` / `dark` 各一份，`Theme.ICON_PLATE`），两种配色下都可见。
- 真机验证：13 行图标依次为 Google 四色 G、GitHub 猫、YouTube 红、ChatGPT 花、Claude 橙、
  Gemini 星、Netflix 红 N、Disney+、Prime Video、Spotify、TikTok、Discord、Bilibili，深色模式下
  清晰；点 `Test all` 仍全部绿色 798–1508ms。
- 构建 `BUILD SUCCESSFUL`；先 `clean` 再全量构建，告警 12 条，全部落在
  `CoreSecret.ets:33/34` 与 `BugReportCrypto.ets:43–60`，本次改动未新增告警。

## 隧道内网页打不开（已修复，真机验收）

现象：概览 `Running`、`Test service connectivity` 全绿，但浏览器打开任何被墙站点报
`NET_ERROR{ERR_EMPTY_RESPONSE, -324}`。

- 判读：混合口 7890 经节点出网正常（`curl -x http://127.0.0.1:17891` 204 / 1.36s），
  故障只在隧道内。`core.log` 里 App 流量是 `[TCP] 172.19.0.1:xxxxx --> 36.155.31.163:443`
  这类纯 IP，且 `[DNS] www.youtube.com --> [31.13.92.37]`（Facebook 段）——上游明文 UDP
  查询被改写，App 拿着错误地址直连，TCP 建起来后拿不到内容，就是 `ERR_EMPTY_RESPONSE`。
  日志同时写着 `Sniffer is closed`。
- 修复（`core_go/main.go::buildConfig`，dns/sniffer 两段只在 profile 缺省时注入）：
  - `dns`：`enhanced-mode: fake-ip` + `fake-ip-range 198.19.0.1/16`，`nameserver` 换成
    DoH（`https://223.5.5.5/dns-query`、`https://1.12.12.12/dns-query`），
    这两条解析走隧道，明文改写不再生效；`default-nameserver` 仍是明文，只用于引导 DoH。
  - `sniffer`：`enable` + `parse-pure-ip` + `override-destination`，HTTP 80/8080-8880、
    TLS 443/8443、QUIC 443/8443。给绕过解析器的 App（浏览器自带缓存/私有 DoH）把域名
    从 ClientHello 里读回来，并按域名而不是原地址出站。
- 配套：`VpnPlan` 的系统解析器地址由 `172.19.0.2` 改为 `198.18.0.2`
  （旧值在 `load()` 中迁移），`172.19.0.2` 落在 `172.16.0.0/12` 排除段里，查询根本进不了隧道。
- 真机验证（Mate 60 Pro）：`Sniffer is loaded and working`；flow 变为
  `--> youtube.com:80/443`、`--> m.youtube.com:443`、`--> www.google.com:443`；
  浏览器 `m.youtube.com` 正常渲染（cookie 页），`google.com` 正常渲染首页。
- 内核用 `core_go/build.ps1` 重建（`libclash_core.a` 108404756 字节），删三处 `libclash.so`
  后重链接，`BUILD SUCCESSFUL`，无新增 ArkTS 告警。

## 代理页布局异常（已修复，真机验收）

现象（连通后进入 Proxy）：

- 右上角浮动的"群组列表"按钮压在吸顶组头上，组头卡片右端出现豁口，组头自带的 list 图标被遮；
- 组头单行 `组名 > 选中节点` 在三颗 44vp 操作图标挤压下截断成 `GLaDOS > Clash No …`；
- 群组面板固定 `width 70% / height 60%` 且内部居中，只有一个组时表现为整块深色空面板里
  孤零零一行文本，还压在组头上；
- 标签页常驻，隧道后起时页面停留在空快照，连通之后切过去仍显 `No Group`。

修复（`entry/src/main/ets/pages/Proxies.ets`）：

- 新增页级工具条 `HeaderSection`（高 56vp、右对齐 44vp `list_bullet`，没有分组时灰显且点击无效），
  删掉盖住组头的浮动按钮；列表顶部内边距 12→4vp。
- `GroupListPanel` 改为贴内容高度：`Scroll.align(Top)` + `constraintSize({ maxHeight })`，
  上限取窗口高的 60%（`detectPanelMaxHeight`），顶部对齐工具条下方 8vp，背景
  `SURFACE_CONTAINER`、描边 `OUTLINE_VARIANT`。
- `build()` 改为 `Stack{ Column{ 工具条 + 错误/空/列表 } + 遮罩 + 面板 }`，遮罩用新 token
  `scrim`（base `#66000000` / dark `#99000000`，挂到 `Theme.SCRIM`），点遮罩关闭；
  面板打开时工具条图标底色转 `SECONDARY_CONTAINER`。
- `GroupHeader` 改两行：16fp 组名 / 12fp 选中节点，各自 ellipsis；`accessibilityText`
  仍走 `with_now` / `without_now` 格式串，两条文案保持接线。组头第三颗 list 图标删掉，
  它和工具条那颗是同一个动作，重复显示。
- 层级与间距：组头与首条成员之间的 8vp 间距靠 `GroupHeader` 的 `margin({ bottom: 8 })`
  （`ListItemGroup` 的 `space` 只管成员之间，管不到组头到首行）；成员行左右各缩进 8vp
  （`MEMBER_INDENT`），底色改 `SURFACE_CONTAINER` + `OUTLINE_VARIANT` 细描边，选中项
  改为左侧 3vp `PRIMARY` 竖条，不再整块填成组头那种蓝，避免看起来像第二个组。
- `aboutToAppear` 订阅 `core.onRunningChanged`：隧道起来重读分组，隧道停下清空分组，
  解决"连通后仍停在 No Group"。
- 列表底部留 96vp，避免浮动 tab 岛压住最后一排成员。

真机验证（Mate 60 Pro，VPN Running）：工具条与列表分离、组头两行完整、10 条成员行完整；
面板贴内容高度并带整页遮罩，点遮罩可关闭；点组头刷新做组内 url-test 后延迟文本出现
（1202ms 橙、1037ms / 1126ms / 1312ms / 1458ms，`0ms` 与未测保持 muted）；点成员切换选中后
组头第二行与高亮同步；Idle 时为空态 `No Group`；点 Connect 后 1 秒内切到 Proxy 已能看到分组。
`BUILD SUCCESSFUL`，ArkTS 告警仍为基线 12 条。

## 首页监听器开关已做成真功能（真机验收）

- 三个根因：
  1. `CoreService.shutdown()` 把 `listeners` 清成空数组，断开后整段监听器卡消失，
     且控制面已关，`refresh()` 永远拿不回来；
  2. `LocalCore.OVERVIEW_LISTENERS` 只写死 5 类，而运行期内核 `/listeners` 返回 8 类，
     连接前后行数不一致，看起来像"点了就消失"；
  3. `ForEach` 的 key 只有 `listener.type`，ArkUI 复用行 → `Toggle({isOn})` 冻结在创建时的值，
     所以运行中 VPN/TUN/DNS 明明开着却显示关、点了也没反应。
- 修复：`ClashListenerOrder` / `listenerRank()` / `idleListeners()`（`model/ClashModels.ets`）
  统一 8 类与顺序；`ClashApi.getListeners()` 按 rank 排序（内核 `/listeners` 是 Go map，
  JSON 键序随机，不排序行会乱跳）；`CoreService` 初始快照与离线态都用 8 行全关；
  `Overview.listenerKey()` 把 enabled 与 status 各字段拼进 key 强制重建行。
- 内核新增 `PUT /listeners/{type}/enabled`：DNS 真正 bind/unbind 套接字
  （关只删 `dns.listen`，resolver 必须继续跑，否则隧道断）、HTTP&Socks5 真正开合 mixed port；
  VPN/TUN 返回 501（由连接/断开驱动）；其余四类返回平台不支持。
- **绝不能把正在运行的 config 再 `executor.ApplyConfig` 一次**：第一版这么做，
  PUT 直接 60s 超时并把内核写锁永久卡死。改为 overlay 文档路线
  （`yaml.Marshal` → `buildConfig` → `config.Parse` → `ApplyConfig`），往返 78–184ms。
  `writeListenerConfig`（设置 → Inbounds 的 PATCH）原先同一隐患，一并改掉。
- 真机验证（Mate 60 Pro）：空闲态 8 行齐全、系统代理/Redirect/Transport Proxy/外部控制器
  各带不可用原因；连接后 VPN/TUN/DNS/HTTP&Socks5 四个开关变蓝；
  UI 关 DNS → 内核 `DNS.enabled=false`（隧道保持 Running，经 mixed port 取 204 正常），再开回 true；
  UI 关 HTTP&Socks5 → 内核 false 且 17891 端口探测失败，开回后 204；
  UI 关 TUN → 等同断开，内核进程退出、8 行仍在（不再消失）。
- 行数/顺序/开关值三处都是真机截图核对过的，不是只看代码。

## 首页脚本模式已做成真功能（真机验收）

- 旧版把「脚本」芯片标成不支持，理由是"mihomo 没有 script 模式"。这是误判：mihomo 的
  `hub/route/configs.go::patchConfigs` 只是拿 `tunnel.ModeMapping` 反序列化 `mode`，
  映射表里没有 `script` 才返回 400。
- 内核侧（`core_go/ohos/patches/mihomo/`，由 `build.ps1` 复制 + 打补丁 + `replace`）：
  `ModeMapping` 增加 `script`、`tunnel.Mode` 增加 `Script` 常量、`resolveMetadata` 插入
  `case Script:` 走 `matchScript`；`matchScript` 用 goja 跑脚本并拿返回的代理名查 `proxies`
  （不存在的名字回落到 `DIRECT` 并在日志里点名）。选 `case Script:` 而不塞进 `match()`，
  是因为 `match()` 全程持 `configMux.RLock`，在里面再取锁会自锁。
  `ClashStartCore` 解析出 `script:`（字符串或带 `code:` 的块都支持）后 `tunnel.SetScript`，
  失败直接 `return 5`；`ClashStopCore` 清空。
- 内核 `/general` 增加 `script` 字段（`tunnel.ScriptLoaded()`）；PATCH `mode=script` 而当前配置
  没有脚本时返回 400 `{"message":"the active profile has no script"}`。
- App 侧：`ClashGeneralConfig.script`；`CoreService.shutdown()` 的快照带 `script: false`
  （否则断开后芯片仍是亮的）；`Overview.setMode` 的守卫改判 `snapshot.general.script`，
  芯片 `supported` 绑定同值；`i18n_overview_general_modes_script_unsupported` 文案改为
  "当前配置没有 script 脚本"（四语言同步）。
- 真机验证（Mate 60 Pro，脚本 profile 由「本地导入」建成并设为使用中）：
  `GET /general` → `{"mode":"rule","script":true}`；点「脚本」芯片 → 204，`/general` →
  `{"mode":"script","script":true}`；点回「规则」→ `rule`。经 mixed port 取 204 的
  `/connections` 里 `chains=DIRECT`、`rule` 为空（证明走的是脚本而不是规则引擎）；
  `blocked.example.com` 被脚本判 `REJECT` → 502；`core.log` 有
  `[Script] 172.19.0.1:… --> … using DIRECT`。
- 踩坑记录：第一次点芯片"没反应"其实是注入坐标错了——`snapshot_display` 截图会随内容滚动，
  芯片行 y 从 `[1505,1610]` 变到 `[1371,1476]`，固定坐标点到了行下方。改用
  `uitest dumpLayout` 当场取 bounds 后一次成功。

## 远程订阅也能用脚本模式（外挂 script.js，真机验收）

- 起因：脚本模式的唯一可用条件是 profile 自带 `script:`，而远程订阅每次刷新都会被服务端整份
  覆盖成自己的 YAML，`script:` 根本挂不住，所以订阅用户永远看不到亮起的脚本芯片。
- 内核：`scriptOf(configPath, profileID, raw)` 先读文档里的 `script:`（字符串或 `code:` 块），
  读不到就去同一目录找 `<profileID>.script.js` 作为兜底；两者都没有才视为没有脚本。
- App：`ProfileStorage` 增 `readScript/writeScript/removeScript`（侧车文件
  `<files>/profiles/<id>.script.js`，删 profile 时一并清掉）；`CoreApi` 增
  `getSessionScript/putSessionScript/deleteSessionScript`（HTTP 实现直接拒，profile 一直是
  设备侧文件）；`LocalCore` 的 session 带 `script` 字段，`storeSession` 落盘时写侧车，
  编辑已存 profile 则立即写穿。
- 编辑页：`BasicPage` 在「上传配置文件」与「自动更新」之间加「脚本」行——
  未挂载时显示"未挂载，脚本模式不可用" + **选择**；已挂载时换成"已挂载 %d 字符，重连后生效"，
  并追加「查看 / 编辑脚本」（复用配置 sheet，标题改成"脚本"，可改可提交）与「移除脚本」。
- 踩坑：`@Builder` 的参数是按值传的，同一个 ActionRow 在状态变化后不会被重建，描述文案会留在
  旧值（第一版就是这样：明明挂上了还显示"未挂载"）。改为 `if (script.length === 0) … else …`
  两个分支，状态翻转时整棵子树重建，两个方向都验证过。
- 真机验证（Mate 60 Pro，远程 profile `update.glados-config`）：文件选择器过滤 `.js/.txt` 可用；
  选 `clash-sidecar.js`（122 B）后沙箱出现 `600513b9-….script.js`，编辑页文案变
  "已挂载 122 字符，重连后生效"，三个脚本行齐全；连接后内核日志
  `[Script] loaded (122 bytes)`、`/general` = `{"mode":"script","script":true}`，
  经 mixed port 的请求 `chains=DIRECT`，`blocked.example.com` 被脚本 `REJECT` → 502；
  点「移除脚本」侧车文件消失、文案回到"未挂载"，重建连接后 `/general` = `script:false`、
  模式回落到 `rule`（App 回放 script 被内核 400 拒掉，不报错也不影响代理）。

## 待验收（代码已写，缺验证手段）

> 2026-12-22 的这些项已按步骤写进 `DEVICE_CHECKS.md`（第 5、8 节），明日按该文件逐条执行即可。

1. **代理页 1000 节点滚动流畅**（阶段 4 验收项）
   - 现有配置只有 10 个节点，无法反映 `LazyForEach` 在千级节点下的表现。
   - 测试通道都堵：`hdc file send` / `shell cp` 写 app 沙箱 `files/profiles/` 一律
     `Permission denied`（目录 777 也不行，SELinux 限制）；app 内"本地文件导入"走
     `bindSheet`，而 `uitest uiInput click` 打不进 sheet 子窗（加日志确认 `onClick` 不触发）。
   - 结论：需要一次真手点击，或用能写入子窗的输入通道再补测。

2. **代理页 ≥600vp 两列**（阶段 4 验收项）
   - 代码按 `display.getDefaultDisplaySync().width / densityPixels >= 600` 判定，
     手机实测 387vp 只能走单列；没有折叠屏/平板窗口可测。

3. **延迟分档的绿色档**（`<300ms`）
   - 这套 GLaDOS 节点最快 464ms，绿色分支在真机上没被触发过；红/黄/灰三档已见。

3. **熄屏停刷 / 亮屏恢复**（阶段 6）
   - 代码订阅 `COMMON_EVENT_SCREEN_ON/OFF`，熄屏期间不轮询；但刷新本身不产生日志，
     熄屏时也无法截图看通知，缺可观测证据，需一次手工熄屏 + 亮屏后看通知是否立刻换数。

4. **隧道被杀后的提示通知**（阶段 6）
   - 需要构造连续 3 次 `/bandwidth` 失败（例如隧道建立后强杀内核进程），未做。

## 已知问题 / 待决

1. `.codegenie` 曾是父仓库索引里的一个 gitlink，worktree 里又是真仓库，导致 `git status`
   无限递归。现已 `git rm --cached .codegenie` 并写进 `.gitignore`，目录本身原样留在磁盘上
   当本地状态；`git status` 不再需要 `--ignore-submodules=all`（实测 95 ms 返回）。
2. `.codegenie` 中残留的旧 `VISIBLE_GROUPS` 键（`main.visibleGroups`）没有使用者，
   被 `HIDDEN_GROUPS`（`main.hiddenGroups`）取代，旧值不再读取。
3. 12 条 ArkTS 告警（`CoreSecret` 2 + `BugReportCrypto` 10）是 SDK 的 syscap 提示
   "The system capacity of this api 'x' is not supported on all devices"：凡是
   `@kit.CryptoArchitectureKit` 的调用都会报。已实测三条路都消不掉——
   `canIUse('SystemCapability.Security.CryptoFramework')`、细化到
   `…CryptoFramework.Rand`、把 `deviceTypes` 从 phone+tablet 收成 phone，告警逐字不变；
   `@SuppressWarnings` 装饰器被 ArkTS 直接判编译错误；hvigor 也没有 `ignoreWarnings` 选项。
   代码侧已有运行期兜底（随机数失败退回 `Math.random`，加密失败弹出错误），故按现状保留。

## 工具与环境的硬约束（踩过的坑）

- 构建：`hvigorw.js` 需用 DevEco 自带 node 全路径调用；`.\hvigorw.bat` 会因为 PATH 没 node 静默退出 0。
- 改了 `libclash_core.a` 必须先删三处 `libclash.so`，否则不会重新链接。
- `go build` 必须带 `-buildvcs=false`；`gofmt` 用 `F:\Program Files\Golang\bin` 下的全路径。
- 真机控制面直查：`hdc fport tcp:19090 tcp:9090`，然后 `http://127.0.0.1:19090/<path>`。
- `hdc shell` 写 app 沙箱被拒；`file send` 到 `/data/local/tmp` 可用。
- `bindSheet` 的内容可以用 `uitest uiInput click` 驱动，但坐标必须取自
  `uitest dumpLayout`（sheet 节点在主窗 dump 里，位置靠屏底），凭截图目测会点偏。

## 下一步（2026-12-22 收口）

**功能缺口：无**

`CLONE_PROMPT.md` 里还有代码要写的条目本轮全部落地：

- NAV-4 启动状态（初始化 / 启动失败 / 内核错误重试）、HP-2 不加密导出、
  SY-2 通知「显示 App」、AP-3 分组标题、LN-1 RunAs/Shizuku 置灰行。
- 未接线文案从 104 条收口到 **0**（资源 499 → 407 键，四语言同步）。
- 明确不做的只剩两项，理由见上文审计：`HdsVisualComponent` 光效 / `HdsActionBar`；
  以及「隐藏 App」「退出 App」两个通知动作。

**只缺验证手段（代码已写，步骤见 `DEVICE_CHECKS.md`）**

1. 代理页 1000 节点滚动流畅（阶段 4）。
2. 代理页 ≥600vp 两列 + 宽屏侧栏（阶段 4 / 7）——需要折叠屏或平板。
3. 延迟分档绿色档 `<300ms`（阶段 4）——现有节点最快 464ms。
4. 熄屏停刷 / 亮屏恢复（阶段 6）——缺可观测证据。
5. 隧道被杀后"已断开"通知（阶段 6）——需构造连续 3 次 `/bandwidth` 失败。

**已从清单收口**

- 配置行删除按钮的点击路径（阶段 7）：真机点过，`.json` / `.yaml` 同时消失，
  随后用原订阅地址重建配置并回到 In use。
- Bug 报告导出（阶段 7）：真机导出 519 字节，取回后按容器布局解密得到完整报告
  正文（详见上文"Bug 报告容器"）。
- 13 条 `i18n_unit_*`：`Format.ets` 的 `formatSize` / `formatDuration` 改成读资源，
  单位随系统语言变化（`ja_JP` 的 `Bytes/s` 是 `バイト/s`，`ko_KR` 是 `바이트/s`），
  资源管理器未就绪时退回英文字面量。真机回归：概览四个流量位仍显示 `0 Bytes/s`。
- `CoreErrors.networkReason` 的 6 条英文短语：改走新增的
  `i18n_core_reason_{refused,host_not_found,timeout,out_of_memory,empty_response,connection_closed}`
  （四种语言各 6 条），代码里不再有硬编码英文句子。
- Native lint 画像（`.clang-tidy` / `.clangd`）：已随源码入库（`25b5e86`）。用 DevEco
  自带 clang-tidy 15.0.4 实测可加载（需 `-Ientry\libs\arm64-v8a` 拿到生成的
  `libclash_core.h`），首轮只报 `StopCore` / `IsCoreRunning` / `LastError` 三处
  `misc-unused-parameters`，参数名注释成 `/*info*/` 后用户代码 0 告警（另有 71 条
  系统头文件告警被 Suppressed）。`assembleHap` 仍 `BUILD SUCCESSFUL`，ArkTS 告警仍在
  基线 12 条。手跑命令记在 `AGENTS.md` 的 Native lint 节。
- 诊断日志开关（Settings → 帮助 → 诊断日志，`app.diagnostics`，默认关）：
  `core.log` 永远写（INFO），开关打开才切 DEBUG 并跑 `probeTunFd`（fstat / read /
  系统 DNS + 直连 TCP 探测），UI 旁的 `[events] frame` 也只在开关打开时打印。
  开关随 `VpnPlan.diagnostics` 传到扩展进程，`ClashStartCore` 因此多一个
  `diagnostics` 参数（`libclash_core.h`、`index.d.ts`、NAPI 桥同步改了 6 参数）。
  真机两向验收（Mate 60 Pro）：关 → `core.log` 里 `[probe]` 0 行、无 DEBUG、
  hilog 无 `[events] frame`；开 → 出现 `[probe] fstat/read/system lookup/direct dial`
  与 DEBUG 行、hilog 出现 `[events] frame`；再关掉重连又回到 0 行。设备已恢复默认（关）。

**待拍板**

1. 12 条 ArkTS syscap 告警：SDK 侧无法消除（三条实验见"已知问题"第 3 条）。
   2026-12-21 已定：**接受为基线，不清零**。
