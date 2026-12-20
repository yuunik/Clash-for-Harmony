# Clash for Harmony × cat_vpn 1:1 功能复刻需求与实施提示词

> 版本 2.0，基于 2026-12-19 的仓库实际状态逐文件核对后重写，替代旧版（v1.x）。
> 依据只有两份：`cat_vpn/`（参考实现的反编译源码）与 `entry/`（本工程当前代码）。凡本文未在源码中找到证据的行为，一律不写进需求。

## 本版与旧版的关键差异（先看这一节）

1. **页面集合纠偏**：cat_vpn 3.0.3.premium 只有 4 个目的地（概览 / 配置 / 代理 / 设置）。原稿要求复刻的日志页、连接列表页、规则页在参考端并不存在（那是 Clash for Windows/Meta 的界面），本版全部删除，改为"不新增"。
2. **工程结构纠偏**：本仓库是**单个 hvigor 模块 `entry`**（见 `AGENTS.md` 与 `build-profile.json5`）。旧版的 `common/features/products` 三层模块、`route_map.json` 动态路由方案不落地，改为在 `entry` 内部按 `pages / components / service / model / common / vpnability` 分层演进。
3. **平台结论纠偏**：RunAs / Shizuku / TUN / SystemProxy / Redirect / TransProxy / 开机自启 / 应用列表枚举，在 HarmonyOS 上**没有等价能力**，不是"待实现"而是"平台不可移植"。要求改为"显式标注不支持 + 降级"，禁止做成看起来能配、实际不生效的假开关。
4. **控制面纠偏**：cat_vpn 的后端不是原版 mihomo REST，而是 kr328 自有扩展 API（`/listeners`、`/profiles`、`/sessions`、`/network`、`/bandwidth`、`/connections/count`、`/events`）。本工程的 `ClashApi.ets` 已按这套接口写，但 `LocalCore.ets` 是内存占位实现，所有写操作都"假成功"。这是当前最大的功能空洞。
5. **组件库落点纠偏**：所谓"鸿蒙 7 沉浸光感组件库"在工程里就是 `@kit.UIDesignKit`（HDS）。它已接入（`HdsNavigation` / `HdsTabs` / `HdsListItemCard`），但只覆盖了外壳和部分设置行。第 3 节给出"哪个界面元素必须用哪个 HDS 组件、没有的怎么自研"的完整映射。

---

## 0. 事实基线

### 0.1 参考实现：cat_vpn 是什么

- 路径：`cat_vpn/`，包名 `com.github.kr328.clash`，`versionName 3.0.3.premium`，`targetSdk 33`（`cat_vpn/app/build.gradle`）。
- UI：Jetpack Compose + Material 3，四个目的地 `Destination { Overview, Profiles, Proxy, Settings }`（`app/main/Destination.java`）。
- 导航：手机是底部标签 + 页面横向 Pager；**宽屏（平板/横屏）切换成 `NavigationRail`**（`app/main/MainPageKt.java` 引用 `NavigationRailKt` 与 `PagerState`）。
- 设置分类：`Category { Launching, App, Inbounds, Profiles, Network, Help }`（`app/main/settings/Category.java`）。
- 控制面：kr328 自有扩展 API（`app/api/*`），由核心（mihomo 衍生）实现；流量/带宽/连接数/事件是 WebSocket 流。
- 系统集成：常驻通知（含流量与"显示/隐藏/关闭应用"动作）、配置更新结果通知、开机自启、屏幕开关观察、剪贴板、文件选择/查看/编辑、加密 BugReport、核心启动状态页。

### 0.2 本仓库现状：已经有什么

| 层 | 现状 |
| --- | --- |
| 外壳 | `pages/Index.ets`：`HdsNavigation` + `HdsTabs` 浮动栏，已开 `systemMaterialEffect`；记住上次标签 |
| 页面 | `Overview.ets`（619 行）、`Profiles.ets`（351）、`Proxies.ets`（311）、`Settings.ets`（约 1.4k） |
| 组件 | `PreferenceWidgets`（5 种 HDS 列表卡片版偏好：开关/选择器/文本/跳转/唯一列表）、`ProfileCreator`、`ProfileEditor`、`PackagePicker`、`Common` |
| 服务 | `CoreService`（连接/轮询/快照）、`ClashApi`（REST + store 进度 WS）、`CoreApi` 接口、`LocalCore`（内存占位）、`VpnPlan`、`ProfileStorage`、`BugReporter` |
| VPN | `vpnability/ClashVpnAbility.ets`：`VpnExtensionAbility` 建 TUN（172.19.0.1/30、DNS 172.19.0.2、MTU 1500、三种路由模式、应用黑白名单），调用 NAPI `startVpn(fd)` |
| 原生 | `entry/src/main/cpp/clash_napi.cpp` 只导出 `startVpn(fd)` / `stopVpn()`；`core_go/main.go` 仅 1.5KB 占位 |
| 资源 | 428 条文案（base/zh_CN/ja_JP/ko_KR 四套），其中 **123 条已定义但无任何代码引用**（见附录 A，直接对应未完成 UI） |

**必须正视的三个事实：**

1. `CoreService.start()/stop()` 已经写好，但**没有任何页面调用它**（全仓库只有定义处出现）。也就是说：应用目前无法连接。
2. `LocalCore` 返回空代理列表、空 provider、`Idle` 状态，写操作全部静默成功；`CoreService` 在未连接 VPN 时就用它兜底。UI 因此会呈现"一切正常但什么也没有"的假象。
3. 通知、长时任务、剪贴板、开机自启、自动更新调度，代码里**一行都没有**：全仓库找不到 `notificationManager`、`backgroundTaskManager`、`pasteboard`，唯一的定时器是 `CoreService` 里 1 秒一次的轮询。

### 0.3 "1:1 复刻"的判定口径

对每个功能，只能落进以下四类之一，并在差距表里写明：

- **A 行为一致**：用户可见行为与参考实现相同（文案可本地化，交互路径可因平台控件不同而微调，但结果与状态必须一致）。
- **B 平台可替代**：能力存在但 API 不同（如通知、文件选择、剪贴板），行为必须等价。
- **C 平台不可移植**：Android 特权/系统级能力在 HarmonyOS 不存在（RunAs、Shizuku、TUN、系统代理、TransProxy）。要求：**UI 显式标注"不支持"并禁用**，不得静默失败，不得做假开关。
- **D 参考端没有**：不新增。想做也要单独立项，不能混进"复刻"。

---

## 1. 功能差距总表

优先级：**P0 = 不修就等于没有产品**；P1 = 复刻不完整、用户能感知；P2 = 细节与打磨。

### 1.1 导航与外壳

| 编号 | 参考行为（证据） | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| NAV-1 | 四目的地、顺序 Overview→Profiles→Proxy→Settings（`Destination.java`） | 一致（`Index.ets` 枚举同序） | A 已对齐 | — |
| NAV-2 | 宽屏切 `NavigationRail`，页面可横滑切换（`MainPageKt`） | 固定底栏，无横滑，无平板/横屏适配 | 缺 | P1 |
| NAV-3 | 底栏沉浸材质；滚动时标题栏模糊过渡 | 底栏已开材质；但 `gradientMask.maskColor` 写死 `'#66FFFFFF'`，违反 token 规则；标题栏未启用材质与滚动效果 | 部分 | P2 |
| NAV-4 | 启动阶段有核心状态页：初始化中 / 核心已死 / 启动失败，附"打开 BugReport""重置启动模式"（`i18n_startup_*`） | 无此页面，失败只在 Toast 与日志里出现 | 缺 | P0 |
| NAV-5 | 全局 Snackbar 宿主（`BottomSnackbarHost`）承载操作结果 | 各页零散 `showToast` | 缺统一宿主 | P1 |

### 1.2 概览（Overview）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| OV-1 | 状态卡五态：Loading / Idle / NoProfile / Running(带配置名) / Error | 五态已实现；但无内核时永远 Idle | 部分 | P0 |
| OV-2 | VPN 监听器开关即"连接/断开"；开启失败有错误提示（`i18n_overview_errors_start_listener`） | 开关只 `PATCH /listeners/{type}/enabled`，**从不启动 VPN 扩展**；无连接主按钮 | 缺（核心缺口） | P0 |
| OV-3 | 流量四格：直连↑↓、代理↑↓，实时刷新 | 四格有；1 秒 HTTP 轮询（参考为 WS 流） | 部分 | P1 |
| OV-4 | 流量曲线（`TrafficsKt` 绘制趋势） | 无图表 | 缺 | P2 |
| OV-5 | 模式四选：直连/全局/规则/脚本 | 已实现 | A | — |
| OV-6 | 监听器 8 类：VPN、SystemProxy、TUN、DNS、HTTP&Socks5、Redirect、TransProxy、ExternalController；每类带开关、字段行、"VPN(已变更)"提示、点按复制地址、"已复制"提示 | 8 类与开关、字段行已有；缺 `hasChanges` 提示、缺复制、开启失败只报类型不报可读名称；SystemProxy/TUN/Redirect/TransProxy 实际不可用却可开关 | 部分 | P1 |
| OV-7 | 统计 6 字段（连接/转发/直连上下/代理上下）+ 清空统计 | 已实现 | A | — |
| OV-8 | Provider 面板：代理 provider 与规则 provider 分列，显示更新时间，可单独更新，失败有提示 | 已实现；更新按钮仅 HTTP 类型显示，失败提示文案粒度不足 | 部分 | P2 |
| OV-9 | Running 时状态文案带当前配置名 | 已实现 | A | — |

### 1.3 配置（Profiles）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| PR-1 | 卡片列表：名称、更新时间、激活态、右上"更多"菜单；宽屏两列网格 | 单列；有菜单与更新时间；**激活态无视觉标记**；无网格 | 部分 | P1 |
| PR-2 | 新建：先选类型（远程链接 / 本地文件），远程校验 URL，本地走文件选择 | 已实现 | A | — |
| PR-3 | 编辑器四块：基本信息、自动更新、外部资源(providers)、配置内容查看/编辑/上传 | 已实现（`ProfileEditor.ets`） | A | — |
| PR-4 | 保存流程有阶段进度：校验 → 下载/上传 → 逐个上传 provider(n/m) → 落库 | `ProfileEditor` 已调用 `storeSession(id, onProgress)` 消费进度；缺 provider 逐个计数与失败分型文案（`profiles_create_profile_*` 未接线） | 部分 | P2 |
| PR-5 | 更新远程配置（失败有提示） | 已实现 | A | — |
| PR-6 | 删除、切换激活 | 已实现；切换后是否真正生效取决于内核 | 部分 | P1 |
| PR-7 | 自动更新按 5 种规则（禁用/每天/每周/cron/固定间隔）真实调度，结果可通知 | 只存了表达式，**没有任何调度执行** | 缺 | P1 |
| PR-8 | 复制订阅链接 | 参考端**没有**此功能；README 第 25/145 行却写了。应删该描述，不要补功能 | 文档错误 | P2 |

### 1.4 代理（Proxy）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| PX-1 | 所有策略组在一张长列表里自上而下堆叠，组头吸顶，滚动时跟踪首个可见组 | 一次只显示一个组，靠浮层切换 | 缺（结构差异） | P1 |
| PX-2 | 组头右侧：组测速、设为可见/不可见、打开组列表；标题行 "组名 > 当前节点" | 有测速图标与组列表；**无可见性开关**（`i18n_proxy_group_header_set_invisible/visible` 未接线） | 部分 | P1 |
| PX-3 | 节点行：名称、类型、延迟毫秒（mean）、时钟按钮测速、选中态 | 已实现；测速走 provider healthcheck，与参考一致（参考没有单节点 /delay 接口） | A | — |
| PX-4 | 延迟着色分档 | 已有分档（<300 绿、<1000 黄、其它红）；但黄色写死 `'#E6A700'`，超时（delay=0）显示红色而非灰 | 部分（token 化 + 语义统一） | P2 |
| PX-5 | 空态（无配置/无组）与错误态 | 空态有；加载失败没有错误态与重试入口 | 部分 | P2 |
| PX-6 | 组内节点按宽度多列排布 | 单列 | 缺 | P2 |

### 1.5 设置 · 启动（Launching）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| LN-1 | 三选：基础 / RunAs / Shizuku；各自"管理"（安装/卸载 RunAs、查看并请求 Shizuku 授权）；切换失败有错误 | 只有一个"基础模式"说明卡 | C 平台不可移植 + 文案缺失 | P1（改为说明+禁用） |
| LN-2 | 启动失败可"重置启动模式"、可跳 BugReport | 无 | 缺（并入 NAV-4） | P1 |

### 1.6 设置 · 应用（App）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| AP-1 | 自动启动开关（真实开机自启） | 开关存在但禁用、无引导说明 | C 平台不允许 → 改引导 | P2 |
| AP-2 | UI 模式：跟随系统 / 浅色 / 深色 | 已实现 | A | — |
| AP-3 | 分组标题"应用""界面" | 文案已定义（`i18n_settings_app_app_name` / `ui_name`）但未渲染 | 缺 | P2 |

### 1.7 设置 · 入站（Inbounds）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| IN-1 | 8 类监听器详情：VPN（路由模式、DNS 劫持、系统代理、访问控制+应用列表）、DNS、HTTP&Socks5、SystemProxy、TUN、Redirect、TransProxy、ExternalController | 全部详情页已实现，字段齐全 | A（界面） | — |
| IN-2 | HTTP&Socks5 用户列表：用户名与密码两个字段 | 单行 `user:pass` 文本，`..._users_password` 文案未用 | 部分 | P2 |
| IN-3 | 各监听器配置保存即交给核心生效 | 保存只改内存/接口，无内核时静默失败；无"需要重连/重启生效"提示 | 缺 | P1 |
| IN-4 | 访问控制应用列表：枚举本机应用，可搜索、区分系统应用、标记已卸载 | 只能手输包名并用 `bundleManager.getBundleInfo` 校验（平台限制） | C 降级，已实现 | 记录差异 |
| IN-5 | TUN / SystemProxy / Redirect / TransProxy 的字段真实可配 | 字段可编辑，但鸿蒙无对应能力 → **当前是假可配** | 必须改为禁用+不支持说明 | P0 |
| IN-6 | VPN 监听器可附带"系统代理 + 例外列表" | 鸿蒙侧无对应（扩展只能建 TUN） | 必须禁用 | P2 |

### 1.8 设置 · 网络（Network）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| NW-1 | 出站 IPv6、DNS 解析器 6 项、Fake-IP 3 项、接口（自动检测/静态）、Hosts | 全部实现 | A | — |
| NW-2 | 修改后持久化，重启仍在 | 只存在 `LocalCore` 内存里，进程重启即丢 | 缺 | P0 |
| NW-3 | Hosts 编辑：主机名 + 地址两个字段提示 | 单行 `host=ip`，`..._hosts_address` 未用 | 部分 | P2 |

### 1.9 设置 · 配置更新（Profiles updater）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| UP-1 | 走隧道更新、成功/失败通知、最大重试次数 | 四项界面齐全；未持久化；通知不存在 | 部分 | P1 |

### 1.10 帮助（Help）

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| HP-1 | 导出加密 BugReport | 已实现（`BugReporter`） | A | — |
| HP-2 | 可选择不加密导出 | 无（`..._without_encrypt` 文案未用） | 缺 | P2 |
| HP-3 | 导出过程有"saving"提示 | 无 | 缺 | P2 |

### 1.11 系统集成

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| SY-1 | 常驻通知：标题=配置名/无配置，副标题=空闲/使用中/正在更新 n 个配置，内容=↑↓ 与直连/代理明细 | 完全缺失（`i18n_notification_*` 与 `i18n_notifier_*` 共 16 条文案闲置） | 缺 | P0 |
| SY-2 | 通知动作：显示应用 / 隐藏应用 / 关闭应用 | 缺失 | 缺（需平台可行性评估） | P1 |
| SY-3 | 配置更新成功/失败通知（独立渠道） | 缺失 | 缺 | P1 |
| SY-4 | 后台长时任务保活，核心不被回收 | 缺失（仅有 `KEEP_BACKGROUND_RUNNING` 权限声明） | 缺 | P0 |
| SY-5 | 通知权限运行时申请 | 缺失 | 缺 | P0 |
| SY-6 | 开机自启 | 缺失（HarmonyOS 第三方应用无此能力） | C 改引导 | P2 |
| SY-7 | 剪贴板复制监听器地址/密钥 | 缺失（全仓库无 `pasteboard`） | 缺 | P2 |
| SY-8 | 屏幕开关状态（用于显示/隐藏动作） | 缺失 | 缺（随 SY-2） | P2 |

### 1.12 内核与控制面

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| CO-1 | 真实内核承担代理、DNS、规则、provider、配置存储 | `LocalCore` 内存占位，返回空数据，写操作假成功 | 缺（最大空洞） | P0 |
| CO-2 | 原生桥负责启动内核并传递 TUN fd | `clash_napi.cpp` 只有 `startVpn/stopVpn`，`core_go/main.go` 为占位 | 缺 | P0 |
| CO-3 | `/events` 事件流（配置更新、执行器变化）驱动 UI 刷新与通知 | 未订阅，全量轮询 | 缺 | P1 |
| CO-4 | `/traffic`、`/bandwidth`、`/connections/count` 为 WS 流 | HTTP 轮询（可接受，但要按页面可见性节流） | 部分 | P2 |
| CO-5 | `/profiles/sessions/{id}/store` WS 推进度 | 已实现 | A | — |
| CO-6 | Bearer token + 本机端口鉴权 | `CoreSecret` + `DEFAULT_CORE_PORT` 已实现 | A | — |
| CO-7 | 配置与设置由核心落盘 | 无持久化 | 缺 | P0 |
| CO-8 | Error 状态携带错误详情并可导出诊断 | 只透传 `error` 字符串 | 部分 | P1 |

### 1.13 VPN 扩展

| 编号 | 参考行为 | 鸿蒙现状 | 结论 | 优先级 |
| --- | --- | --- | --- | --- |
| VP-1 | 建立 TUN：地址、DNS、MTU、路由模式、应用黑白名单 | 已实现（`VpnPlan` + `ClashVpnAbility`） | A | — |
| VP-2 | 连接后核心立即接管流量 | 扩展调 `startVpn(fd)`，但内核不存在，`stopVpn` 是唯一其它调用 | 缺 | P0 |
| VP-3 | 排除私有网段清单覆盖 IPv4/IPv6 保留段 | 仅 7 条 IPv4 私网 | 部分 | P2 |
| VP-4 | DNS 劫持真实生效 | 只传 `dnsHijack` 标志，无人消费 | 缺 | P0 |
| VP-5 | 扩展被杀后自动恢复/提示 | 无 | 缺 | P1 |
| VP-6 | 建立失败给出可读原因 | 只有 `console.error` | 缺 | P2 |

---

## 2. 页面级未完成清单（"完成"的验收口径）

> 每个页面都必须具备四态：loading / empty / error / ready，各用命名 Builder 实现（`AGENTS.md` 硬性要求），不允许空白区域。

### 2.1 外壳 `pages/Index.ets`

- [ ] 标题栏启用 `titleBar({ style: { systemMaterialEffect, blurStrategy, scrollEffectOpts } })`，滚动时模糊过渡（NAV-3）。
- [ ] `gradientMask.maskColor` 改为 `Theme` 新增 token（如 `TAB_MASK`），`color.json` 浅/深两套补齐。
- [ ] 二级页面（配置编辑器、入站详情、BugReport、启动状态）改用 `HdsNavDestination` 入栈，不再用全屏 `bindSheet` 模拟页面。
- [ ] 大于等于中屏（`>= 600vp`）时切换 `HdsSideBar` / `HdsSideMenu` 导航，手机保持浮动底栏（NAV-2）。
- [ ] 全局 `HdsSnackBar` 宿主：所有操作结果与错误统一走它（NAV-5）。

### 2.2 概览 `pages/Overview.ets`

- [ ] 状态卡增加主操作：未连接显示"连接"，连接中显示"取消"，已连接显示"断开"；调用 `CoreService.start/stop`，失败进入错误态而非 Toast（OV-2）。
- [ ] VPN 监听器开关与连接状态双向同步：开=启动扩展，关=停止；其余 7 类监听器按第 6 节支持矩阵决定"可开关 / 不支持"（OV-2、OV-6）。
- [ ] `listener.status.hasChanges` 为真时渲染"VPN (已变更)"徽标 + "重启生效"说明（OV-6）。
- [ ] 监听器地址/密钥行可点按复制，成功弹"已复制"（SY-7）。
- [ ] 开启失败提示使用可读类型名（VPN / DNS / HTTP 与 Socks5 ...），而不是原始 key（OV-6）。
- [ ] 流量区增加最近 60 秒双线趋势图（Canvas 自绘，采样来自 `snapshot.traffic`）（OV-4）。
- [ ] Provider 面板：代理与规则 provider 分区，未更新时间显示"—"，更新失败按 provider 名称提示（OV-8）。
- [ ] 状态 `Error` 时提供"查看诊断/BugReport"入口（CO-8）。

### 2.3 配置 `pages/Profiles.ets`

- [ ] 卡片显示激活态（主色描边 + "使用中"标签）；`>= 600vp` 时两列网格（PR-1）。
- [ ] 菜单项与参考一致：编辑 / 更新 / 删除（不新增"复制链接"）（PR-1、PR-8）。
- [ ] 更新过程在卡片上显示进度与阶段；失败提示带原因（PR-4、PR-5）。
- [ ] 自动更新真正执行：保存表达式后注册调度，触发时走"走隧道更新"并推结果通知（PR-7、SY-3）。
- [ ] 空态引导"新建配置"，无网络时给出可重试的错误态（PR-1）。

### 2.4 代理 `pages/Proxies.ets`

- [ ] 改为一屏内所有组堆叠 + 组头吸顶；组列表浮层保留作为快速跳转（PX-1、PX-2）。
- [ ] 组头补齐：测速、设为不可见/可见（持久化到偏好）、组名 > 当前节点（PX-2）。
- [ ] 节点行延迟着色统一：`<300ms` 绿、`<1000ms` 黄、其它红、超时/无数据灰（PX-4）。
- [ ] 错误态：接口失败显示"无法读取代理组"+ 重试（PX-5）。
- [ ] `>= 600vp` 组内两列（PX-6）。
- [ ] 列表使用 `List + LazyForEach`，1000 节点滚动不掉帧（PX-1）。

### 2.5 设置 `pages/Settings.ets`

- [ ] 分类顺序固定：启动 / 应用 / 入站 / 配置 / 网络 / 帮助（与 `Category` 枚举一致）。
- [ ] 启动页：单卡片说明"仅支持应用内 VPN 扩展"，RunAs/Shizuku 两行**置灰并标注不支持**；删除虚假的"安装/授权"入口（LN-1）。
- [ ] 应用页补"应用""界面"分组标题（AP-3）；自动启动改为引导文案（AP-1）。
- [ ] 入站页按支持矩阵渲染：不可用项整组置灰 + "本平台不支持"说明，禁止可编辑（IN-5、IN-6）。
- [ ] HTTP&Socks5 用户列表拆成用户名/密码两个输入（IN-2）。
- [ ] 网络页 Hosts 拆成主机名/地址两列（NW-3）；所有项落到持久化存储（NW-2）。
- [ ] 保存后若需重连才生效，明确提示（IN-3）。

### 2.6 新增：核心启动状态页

- [ ] 覆盖 `initializing / dead / start_failed` 三态，附"打开 BugReport""重置启动模式"（NAV-4、LN-2）。
- [ ] 该页在连接流程中原位替换状态卡，不新开路由层级。

### 2.7 通知与常驻（详见第 5 节）

- [ ] 常驻通知、更新结果通知、通知权限申请、长时任务、动作按钮。
- [ ] 应用退到后台后流量仍在刷新（说明核心未随 UI 进程休眠）。

---

## 3. 沉浸光感组件库（`@kit.UIDesignKit` / HDS）使用规约

### 3.1 生效条件与探测（已具备，勿破坏）

- `entry/src/main/module.json5` 必须有：
  ```json5
  "metadata": [{ "name": "ohos.arkui.UIMaterial.state", "value": "enable" }]
  ```
- `build-profile.json5` 的 `targetSdkVersion` 不低于 `26.0.0`（当前 26.0.0 / compile 26.0.1）。
- 运行时必须探测：`hdsMaterial.getSystemMaterialTypes()` 非空才启用材质；为空则整体降级（`Index.ets` 已实现 `checkMaterialSupport()`，其它页面必须复用同一判断，不要各自 try/catch）。
- 材质只对**两处**生效：`HdsNavigation` / `HdsNavDestination` 的标题栏（`titleBar({ style: { systemMaterialEffect } })`）与 `HdsTabs` 浮动栏（`barFloatingStyle({ systemMaterialEffect })`）。其余容器不要假装有材质。

### 3.2 组件映射表（首选 HDS，无则自研）

| 界面元素 | 首选 HDS 组件 | 现状 | 备注 |
| --- | --- | --- | --- |
| 应用外壳、页面标题栏 | `HdsNavigation` / `HdsNavDestination` + `titleBar.style.systemMaterialEffect` | 外壳用了，标题栏未开 | 二级页必须用 `HdsNavDestination` |
| 底部主标签 | `HdsTabs` + `barFloatingStyle.systemMaterialEffect` | 已用 | 保持 `barOverlap(true)`、`BarPosition.End` |
| 平板/横屏导航 | `HdsSideBar` / `HdsSideMenu` | 未用 | `>=600vp` 切换 |
| 设置项、开关、选择器 | `HdsListItemCard` + `Prefix*` / `Suffix*`（Switch / Select / Text / Arrow / LoadingProgress） | 已用 4 种 | 新设置项一律复用它，不要手写 Row |
| 配置卡片、代理节点行 | `HdsListItemCard`（选中用 `SuffixRadio` / `SuffixCheckbox`，测速中用 `SuffixLoadingProgress`） | 手写卡片 | 统一换装 |
| 列表滑动删除 | `HdsListItem` + `HdsSwipeActionOptions` | 未用 | 配置卡片、访问控制包列表适用 |
| 底部批量操作 | `HdsActionBar` + `ActionBarButton` | 未用 | 代理"全部测速"、概览"管理 provider/清空统计" |
| 操作结果/错误提示 | `HdsSnackBar` | 用 Toast | 除纯复制提示外，全部走 SnackBar |
| 强调色选择（若做配色方案） | `HdsColorPicker` | 未用 | 参考端有 ColorScheme 枚举但未暴露 UI，属可选增强 |
| 状态卡"光感"流动效果 | `HdsVisualComponent` + `HdsSceneController`（`HdsSceneType.DUAL_EDGE_FLOW_LIGHT_WITH_BACKGROUND_MASK`） | 未用 | 仅"连接中/已连接"启动，离开页面 `stop()` |
| 图标 | 系统 `sys.symbol.*`；自定义用 `symbolRegister` | 已用系统符号 | 不再新增 PNG 图标 |
| 无对应：模式切换段选 | 自研 `SegmentButton` 封装（或 ArkUI 内置 `SegmentButton`） | 自研 Chip | 保留四态与无障碍 |
| 无对应：流量曲线 | Canvas 自研 | 无 | 60 个采样点，双线 + 渐变填充 |
| 无对应：配置文本编辑器 | `TextArea` + 等宽字体 + 行号列 | 已有 | 不引入第三方编辑器 |
| 无对应：日期/表达式输入 | `TextInput` + 校验 | 已有 | cron 表达式需即时校验 |

### 3.3 骨架（可直接改写）

标题栏材质（`HdsNavDestination` 同理）：

```ets
HdsNavigation() {
  // 页面内容
}
.titleBar({
  style: {
    systemMaterialEffect: {
      materialType: hdsMaterial.MaterialType.ADAPTIVE,
      materialLevel: hdsMaterial.MaterialLevel.ADAPTIVE
    },
    blurStrategy: BlurStrategy.ADAPTIVE,
    scrollEffectOpts: {
      enableScrollEffect: true,
      scrollEffectType: ScrollEffectType.IMMERSIVE_GRADIENT_BLUR
    },
    originalStyle: { backgroundStyle: { backgroundColor: Theme.SURFACE } }
  }
})
```

节点行（HDS 列表卡片 + 单选 + 延迟文本）：

```ets
// formatDelay / formatSize 来自 common/Format.ets（现为独立函数，不是 Format 类方法）
HdsListItemCard({
  textItem: {
    primaryText: { text: proxy.name },
    secondaryText: {
      text: `${proxy.type} · ${proxy.history.length > 0
        ? formatDelay(proxy.history[proxy.history.length - 1].delay,
                      proxy.history[proxy.history.length - 1].meanDelay)
        : ''}`
    }
  },
  suffixItem: new SuffixRadio({
    isCheck: proxy.name === group.now,
    selectColor: Theme.PRIMARY,
    onChange: () => { this.select(group.name, proxy.name); }
  }),
  onClick: () => { this.select(group.name, proxy.name); },
  cardBackgroundColor: Theme.SURFACE
})
```

状态卡光效（只在连接态运行）：

```ets
HdsVisualComponent()
  .scene(HdsSceneType.DUAL_EDGE_FLOW_LIGHT_WITH_BACKGROUND_MASK, this.sceneController)
  .width('100%')
  .height(160)
  .borderRadius(Theme.RADIUM_LARGE)

// aboutToAppear / 状态变化：connected -> controller.start()
// onPageHide / 断开：controller.stop()
```

### 3.4 硬性规则

1. **先查 HDS，再自研**。能在 `@kit.UIDesignKit` 找到对应组件的，禁止另写一套；自研组件必须放在 `components/` 并在文件头注明"HDS 无对应组件"及理由。
2. **禁止伪造材质**：不得用半透明色 + `backdropBlur` 手搓"玻璃"冒充沉浸光感；不支持设备上就是纯色表面。
3. **禁止硬编码颜色**：所有颜色来自 `Theme.*`（即 `$r('app.color.*')`），浅/深两套都要有；`Index.ets` 的 `'#66FFFFFF'` 与 `Proxies.ets` 的 `'#E6A700'` 必须替换。
4. **禁止在 `HdsListItemCard` 内部再塞自绘 Row 抢点击**：需要自定义内容时用 `PrefixCustomBuilder` / `SuffixCustomBuilder`，否则 hover/pressed 态失效。
5. **列表一律 `List` + `LazyForEach` + 稳定 key**（`AGENTS.md`）；代理节点、配置卡片、provider 列表都适用。
6. **图标按钮 ≥44vp 且带 `accessibilityText`**；装饰性图形 `accessibilityLevel('no')`。
7. **Toast 只允许用于"已复制"这类瞬时反馈**，其余结果与错误走 `HdsSnackBar`。

---

## 4. 控制面契约（必须先于 UI 对齐）

### 4.1 端点表（对照 `service/ClashApi.ets`）

| 端点 | 方法 | 用途 | 鸿蒙现状 |
| --- | --- | --- | --- |
| `/status` | GET | 执行器状态（Idle/Running/Error） | 已接 |
| `/general` | GET/PATCH | 模式 | 已接 |
| `/listeners` | GET | 8 类监听器状态 | 已接 |
| `/listeners/{type}/enabled` | PUT | 开关 | 已接（但不触发连接） |
| `/listeners/{type}/config` | GET/PATCH | 详情配置 | 已接 |
| `/proxies/{name}` | GET/PUT | 读组 / 选节点 | 已接 |
| `/providers/proxies`、`/providers/rules` | GET | provider 列表 | 已接 |
| `/providers/{kind}/{name}` | PUT | 更新 provider | 已接 |
| `/providers/proxies/{name}/healthcheck` | GET | 组测速 | 已接 |
| `/providers/proxies/{provider}/{proxy}/healthcheck` | GET | 单节点测速 | 已接 |
| `/profiles`、`/profiles/{id}` | GET/PUT/DELETE | 列表 / 选择 / 删除 | 已接 |
| `/profiles/config` | GET/PATCH | 更新器配置 | 已接 |
| `/profiles/sessions`、`.../attributes`、`.../config`、`.../providers`、`.../store` | POST/PUT/DELETE/WS | 新建与编辑会话 | 已接 |
| `/network/{outbound,resolver,fakeip,interface,hosts}` | GET/PATCH | 网络设置 | 已接 |
| `/traffic`、`/bandwidth`、`/connections/count` | GET/DELETE | 计数与清零 | 已接（GET 轮询；参考为 WS 流） |
| `/events` | WS | 配置更新、执行器事件 | **未接** |
| `/executor` | GET/PATCH | 启动模式与执行器配置 | **未接**（平台不可移植部分除外） |

> 注意：参考实现**没有** `/proxies/{name}/delay` 这类单节点延迟接口，测速一律走 provider healthcheck。不要自己发明端点。

### 4.2 WebSocket 语义

- `/events`：客户端订阅后持续收到事件；用于"配置已更新"（刷新列表 + 通知）、"执行器状态变化"（刷新状态卡）。
- `/traffic`、`/bandwidth`、`/connections/count`：核心按固定节奏推送。
- `/profiles/sessions/{id}/store`：推进度（校验、下载、provider n/m、完成），页面关闭必须主动断开。

### 4.3 `LocalCore` 的定位（必须改造）

- 它只能作为**未连接时的只读占位**：返回空列表、`Idle`、零流量。
- **所有写操作必须抛错**（例如 `Error('core not running')`），由 UI 显示"内核未就绪"，禁止返回成功。
- 目前 `LocalCore` 的假成功会让"配置保存/网络设置/监听器开关"看起来生效，是必须优先修掉的行为缺陷。

### 4.4 `core_go` 落地要求

- 引入 mihomo 库并实现 kr328 扩展 API 子集（上表 P0 端点优先：`/status`、`/general`、`/listeners`、`/proxies`、`/providers`、`/profiles`、`/sessions`、`/network`）。
- NAPI 增加：`startCore(configPath, socketFd, apiPort, secret)`、`stopCore()`、`protect(fd)`；`ClashVpnAbility` 在建 TUN 后把 fd 交给核心，并确保核心发出的 socket 不被回环进隧道。
- 核心崩溃要能把原因回传 `CoreService`，驱动启动状态页（NAV-4）而不是只写日志。

---

## 5. 系统集成规格

### 5.1 常驻通知

- 渠道：`status`（低打扰、常驻）与 `profile_result`（默认）。
- 内容映射（文案已存在，直接接线）：
  - 标题：当前配置名 / `..._state_no_profile`
  - 副标题：`idle` / `using_listeners`（可带监听器数量）/ `updating_profile`（带数量）
  - 正文：`↑ x ↓ y`，展开显示直连与代理明细（`..._state_large_content`）
- 动作：显示应用 / 隐藏应用 / 关闭应用。HarmonyOS 没有"隐藏应用"这个动作，等价实现是"将任务移至后台"；若目标 API 不可用，**移除该动作**并在文档与 UI 中记录，不得做成点了没反应。
- 点击通知回到概览页；连接/断开/错误时同步刷新通知，不留陈旧内容。

### 5.2 长时任务

- 连接成功后 `backgroundTaskManager.startBackgroundRunning(context, BackgroundMode.DATA_TRANSFER, wantAgent)`；断开时 `stopBackgroundRunning`。
- 任务被系统终止时：更新状态为 Error、发通知、页面回到"未连接 + 可重试"。

### 5.3 通知权限

- 首次连接前调用 `notificationManager.requestEnableNotification()`；被拒绝时连接流程照常，但状态卡提示"通知已关闭，后台可能被回收"，并提供跳转设置入口。

### 5.4 剪贴板 / 文件 / 深链

- 剪贴板：监听器地址与密钥可复制（`@kit.BasicServicesKit` 的 `pasteboard`）。
- 文件：配置导入用 `DocumentViewPicker`（已实现）；BugReport 导出保持 `DocumentSaveOptions`。
- 深链：参考端没有，不新增。

---

## 6. 平台不可移植项与替代方案

| 项目 | Android 行为 | HarmonyOS 结论 | 要求 |
| --- | --- | --- | --- |
| RunAs / Shizuku | 以 root/ADB 身份运行核心，获得 TUN 与系统代理能力 | 无对应机制 | 设置页置灰 + "本平台不支持"，保留基础模式说明 |
| TUN 监听器 | 直接建 TUN 网卡（需特权） | 只有 `VpnExtensionAbility` | 概览中 TUN 显示"不支持（改用 VPN）"，详情页禁用 |
| SystemProxy 监听器 | 写系统代理设置 | 第三方应用不能改系统代理 | 显示"不支持"，不提供开关 |
| Redirect / TransProxy | iptables 重定向/透明代理 | 无 | 显示"不支持" |
| 系统代理例外列表 | 随 SystemProxy 生效 | 无 | 随 SystemProxy 一起禁用 |
| 开机自启 | BootReceiver | 不允许第三方注册开机启动 | 设置项改为"在系统设置中允许自启动"的说明 |
| 应用列表枚举（访问控制） | 枚举全部已安装应用并可搜索 | 普通应用无法枚举他应用 | 保留手输 + 校验方案，文案说明"请输入包名"；不假装有列表 |
| 隐藏应用（通知动作） | 把任务移到后台 | 视 API 可用性 | 不可用则移除动作 |
| 应用内"桌面小组件/快捷开关" | 参考端没有 | — | 不新增 |

---

## 7. 分期实施提示词（可直接复制给执行者）

> 每阶段结束必须：`BUILD SUCCESSFUL`；无新增告警；四语言文案齐全；浅色/深色都手测；不引入未使用字符串。

### 阶段 0：基线校准（不改行为）

**目标**：消除文档与代码的偏差，为后续阶段铺路。

**改动**：
1. `README.md` 删除"copy the subscription link"（第 25、145 行）——参考端与本工程都没有该功能。
2. `Index.ets` 的 `gradientMask.maskColor`（`'#66FFFFFF'`）与 `Proxies.ets` 延迟黄色的 `'#E6A700'` 改用新增颜色 token（`color.json` 浅/深两套）。
3. 新增全局 SnackBar 宿主组件，替换现有零散 `showToast`（"已复制"除外）。
4. `LocalCore` 的所有写操作改为抛错，并在 UI 侧显示"内核未就绪"。

**验收**：构建通过；未连接时点任何保存项都能看到明确失败提示；页面外观与阶段前一致。

### 阶段 1：连接生命周期（P0）

**目标**：应用第一次真正"能连"。

**改动**：`Overview.ets` 状态卡主按钮 → `CoreService.start/stop`；`ClashVpnAbility` 与 `core_go` 的最小闭环（起核心、传 fd、暴露 `/status`）；监听器开关与连接联动；失败进入错误态（含 BugReport 入口）。

**验收**：点击连接→系统 VPN 授权→状态变 Running→流量四格有数；断开→状态回 Idle；核心故意崩溃→显示错误态而非白屏。

### 阶段 2：控制面补齐（P0/P1）

**目标**：状态真实、写入可靠。

**改动**：`/events` 订阅；`hasChanges` 提示；配置与网络设置落盘（核心侧）；`CoreService` 轮询按页面可见性暂停；补齐 `/executor`（仅基础模式）。

**验收**：改任意设置→杀进程重开→设置仍在；改配置后概览出现"已变更"提示；后台 5 分钟后回来流量连续。

### 阶段 3：配置中心（P1）

**目标**：配置页与参考端一致。

**改动**：激活态与网格；菜单三项；更新进度与失败原因；自动更新调度（5 种规则 + 通知）；store 进度逐个 provider。

**验收**：新建→编辑→更新→切换→删除全链路可用；每天/间隔规则到点真的更新并收到通知。

### 阶段 4：代理页（P1）

**目标**：一屏看全所有组。

**改动**：多组堆叠 + 吸顶组头 + 首可见组跟踪；组头三项操作；延迟分档；错误态；宽屏两列；`LazyForEach` 性能。

**验收**：1000 节点滚动顺畅；隐藏某组后该组消失且重启仍在；组测速与单节点测速结果都会刷新延迟。

### 阶段 5：设置页（P1）

**目标**：可配即有效，不可配即明示。

**改动**：启动页说明卡；入站支持矩阵；用户列表双字段；Hosts 双列；网络项持久化与校验；分组标题。

**验收**：四类不可用监听器整组置灰且有说明；可用的 VPN/DNS/HTTP&Socks5/ExternalController 保存后生效；文案无遗漏。

### 阶段 6：系统集成（P0/P1）

**目标**：退到后台也能用，状态随时可见。

**改动**：常驻通知（内容/动作）、更新结果通知、通知权限申请、长时任务、剪贴板、屏幕状态。

**验收**：连接后回桌面，通知显示实时速率；点"关闭应用"断开并退出；断网/被系统杀进程有明确提示。

### 阶段 7：HDS 全面换装与适配（P2）

**目标**：视觉与交互统一到沉浸光感规范。

**改动**：二级页 `HdsNavDestination`；配置/节点行换 `HdsListItemCard`；滑动删除 `HdsListItem`；底部 `HdsActionBar`；平板 `HdsSideBar`；状态卡 `HdsVisualComponent`；标题栏材质与滚动效果；无障碍与 44vp 检查。

**验收**：浅/深色下材质与描边一致；平板横屏为侧边导航；系统屏幕朗读能读全所有图标按钮；无硬编码颜色（全仓库 grep `#` 颜色字面量应为 0）。

---

## 8. 全局验收清单

**构建**（仓库根目录，必须看到 `BUILD SUCCESSFUL`）：

```powershell
& 'F:\Program Files\Huawei\DevEco Studio\tools\node\node.exe' `
  'F:\Program Files\Huawei\DevEco Studio\tools\hvigor\bin\hvigorw.js' `
  --mode module -p module=entry@default -p product=default `
  -p requiredDeviceType=phone assembleHap `
  --analyze=normal --parallel --incremental --daemon
```

- [ ] 构建成功，且没有新增 warning（没有"可接受告警基线"）。
- [ ] `entry/src/main/resources/{base,zh_CN,ja_JP,ko_KR}` 四套文案齐全，无中文硬编码。
- [ ] 浅色 / 深色 / 跟随系统三种模式逐页检查；纯黑模式若已存在一并检查。
- [ ] 无内核、无配置、无网络、VPN 授权被拒 四种异常下都有明确状态与下一步动作。
- [ ] `>=600vp` 与竖屏手机两种布局都验收。
- [ ] 1000 节点、200 条配置时列表滚动与测速不影响交互。
- [ ] 全仓库无 `'#RRGGBB'` 颜色字面量出现在视图代码中。
- [ ] 未使用文案数量下降（附录 A 是待接线清单，不是允许保留的清单）。

---

## 9. 禁止事项

1. 不得新增参考端没有的页面（日志、连接列表、规则浏览、全局搜索、独立的图表/仪表盘页；概览内的流量曲线不算新页面）。
2. 不得把不可用能力做成"看起来能开"的开关；必须置灰 + 说明。
3. 不得用自绘半透明叠层伪造沉浸光感；HDS 不支持就退回纯色。
4. 不得在没有内核时静默返回成功；写操作必须失败并提示。
5. 不得为赶进度跳过四语言、深色模式、无障碍文案。
6. 不得在 `HdsListItemCard` 内塞自绘整行内容破坏点击态。
7. 不得把 Android 的权限名、组件名、路由方案照抄到 HarmonyOS（旧版文档的错误来源）。

---

## 附录 A：已定义但未接线的文案（123 条，按功能分组）

用下面命令可随时重新生成清单（在仓库根目录执行）：

```powershell
$json = (Get-Content entry/src/main/resources/base/element/i18n_strings.json -Raw | ConvertFrom-Json).string
$ets = (Get-ChildItem entry/src/main/ets -Recurse -Filter *.ets | ForEach-Object { Get-Content $_.FullName -Raw }) -join "`n"
$json.name | Where-Object { $ets -notmatch [regex]::Escape($_) }
```

- **通知 16 条**：`i18n_notification_channels_status`、`..._channels_profile_result`、`..._notifications_state_title`、`..._state_content`、`..._state_large_content`、`..._state_no_profile`、`..._state_subtitle_idle`、`..._state_subtitle_using_listeners`、`..._state_subtitle_updating_profile`、`..._notifications_profile_updated_title`、`..._profile_updated_content`、`..._profile_update_failed_title`、`..._profile_update_failed_content`、`i18n_notifier_items_show_app`、`..._hide_app`、`..._close_app`
- **启动状态 9 条**：`i18n_startup_core_status_initializing`、`..._dead`、`..._message`、`..._start_failed`、`..._run_privileged_failed`、`..._open_bug_report`、`..._reset_launch_mode`、`i18n_startup_fatal_error`、`i18n_startup_running_on_unsupported_os`
- **启动模式 28 条**：`i18n_settings_launching_runas_*`（8）、`..._shizuku_*`（12）、`i18n_settings_launching_{switch,manage}`、`i18n_settings_categories_launch_mode_{run_as,shizuku}_{name,desc}`、`i18n_settings_errors_{install,uninstall}_run_as`
- **代理组操作 8 条**：`i18n_proxy_group_header_{url_test,set_visible,set_invisible,open_groups_list,with_now,without_now}`、`i18n_proxy_proxy_item_{delay,url_test}`
- **概览细节 7 条**：`i18n_overview_listeners_fields_fake_ip`、`..._toasts_copied`、`..._types_vpn_changed`、`i18n_overview_status_descriptions_error`、`i18n_overview_statistics_providers_update_{proxy,rule}_failed`、`i18n_overview_logo_description`
- **配置流程 9 条**：`i18n_profiles_more`、`i18n_profiles_create_profile_{error,file,ok}`、`i18n_profiles_edit_profile_ok`、`..._edit_profile_status_{save_profile,update_configuration}`、`i18n_profiles_status_update_profile_{title,message}`
- **通用组件 18 条**：`i18n_components_file_editor_{cancel,edit_file,ok,open,path_tips}`、`i18n_components_file_picker_{title,types_clash_configuration,types_clash_proxy_provider,types_clash_rule_provider}`、`i18n_components_bug_report_{title,saving,create_without_encrypt}`、`i18n_components_packages_picker_{apps,enabled,system_apps,search,app_uninstalled}`、`i18n_components_popups_error`
- **设置细节 12 条**：`i18n_settings_app_{app_name,ui_name,app_auto_start_error}`、`i18n_settings_inbounds_http_and_socks5_users_password`、`..._vpn_access_control_packages_picker_failed`、`i18n_settings_network_hosts_address`、`i18n_settings_preference_{cancel,delete,done,ok,value}`、`i18n_settings_select_category`
- **单位格式化 13 条**：`i18n_unit_{bytes,bytes_ps,kib,kib_ps,mib,mib_ps,gib,gib_ps,tib,tib_ps,sec,min,hour}`（`common/Format.ets` 目前把 `Bytes/KiB/...` 写死在代码里，应改为消费这些文案，否则 13 条永远闲置）
- **其它 3 条**：`i18n_app_name`、`i18n_app_name_debug`、`i18n_window_close`

## 附录 B：文件地图与命令

| 关注点 | 文件 |
| --- | --- |
| 外壳、导航 | `entry/src/main/ets/pages/Index.ets` |
| 概览 | `pages/Overview.ets` |
| 配置 | `pages/Profiles.ets`、`components/ProfileCreator.ets`、`components/ProfileEditor.ets` |
| 代理 | `pages/Proxies.ets` |
| 设置 | `pages/Settings.ets`、`components/PreferenceWidgets.ets`、`components/PackagePicker.ets` |
| 连接与轮询 | `service/CoreService.ets` |
| REST / WS | `service/ClashApi.ets`、`service/CoreApi.ets` |
| 无内核占位 | `service/LocalCore.ets`（阶段 0 必须改为"写操作失败"） |
| VPN 计划 | `service/VpnPlan.ets`、`vpnability/ClashVpnAbility.ets` |
| 诊断 | `service/BugReporter.ets`、`service/BugReportCrypto.ets` |
| 原生 | `entry/src/main/cpp/clash_napi.cpp`、`core_go/main.go`、`core_go/build.sh` |
| 文案 | `entry/src/main/resources/{base,zh_CN,ja_JP,ko_KR}/element/i18n_strings.json` |
| 颜色 | `entry/src/main/resources/{base,dark}/element/color.json`、`common/Theme.ets` |
| 项目规范 | `AGENTS.md`、`.agents/skills/harmonyos-arkui/SKILL.md` |

构建命令见第 8 节；核心变更走 `core_go/build.sh`，原生变更走 CMake 步骤，并在提交说明中写清产物是否刷新。
