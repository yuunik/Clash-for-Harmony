# 阶段状态与待办

对照 `CLONE_PROMPT.md` 的八个阶段，记录每阶段完成度、已验收项、待验收项和已知问题。
每次推进后更新本文件，避免"看起来做完了"和"其实还有口子"混在一起。

最后更新：2026-12-20（阶段 5 完成，下一步阶段 6）

## 阶段进度

| 阶段 | 内容 | 状态 |
| --- | --- | --- |
| 0 | 基线校准（文档、颜色 token、SnackBar 宿主、写操作抛错、四语言） | 完成，真机验收 |
| 1 | 内核工具链 + 连接生命周期 + 概览页 | 完成，真机验收 |
| 2 | 配置切换/重载、模式记忆、可见性轮询、事件流 | 完成，真机验收 |
| 3 | 配置中心（Profiles）与自动更新 | 完成，真机验收 |
| 4 | 代理页（多组堆叠、吸顶组头、延迟分档） | 完成，**两项验收未做**（见下） |
| 5 | 设置页（可配即有效，不可配即明示） | 完成，真机验收 |
| 6 | 系统集成（常驻通知、长时任务、剪贴板、屏幕状态） | 未开始 |
| 7 | HDS 全面换装与适配 | 未开始 |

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

## 待验收（代码已写，缺验证手段）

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

## 已知问题 / 待决

1. `.codegenie` 被记成 gitlink 且 worktree 指回仓库根，导致 `git status` 无限递归。
   **所有 git 命令必须带 `--ignore-submodules=all`**。根因属用户数据，未修。
2. `[events] frame`、`probeTunFd`、`openCoreLog` 等诊断日志长期保留还是收进 debug 开关，未拍板。
3. `CoreErrors.networkReason` 返回英文短语，未走四语言资源键（计划留到阶段 7）。
4. 仓库根新增了未跟踪的 `.clang-tidy` / `.clangd`（工具链配置），未纳入版本控制，待决定。
5. `.codegenie` 中残留的旧 `VISIBLE_GROUPS` 键（`main.visibleGroups`）没有使用者，
   被 `HIDDEN_GROUPS`（`main.hiddenGroups`）取代，旧值不再读取。

## 工具与环境的硬约束（踩过的坑）

- 构建：`hvigorw.js` 需用 DevEco 自带 node 全路径调用；`.\hvigorw.bat` 会因为 PATH 没 node 静默退出 0。
- 改了 `libclash_core.a` 必须先删三处 `libclash.so`，否则不会重新链接。
- `go build` 必须带 `-buildvcs=false`；`gofmt` 用 `F:\Program Files\Golang\bin` 下的全路径。
- 真机控制面直查：`hdc fport tcp:19090 tcp:9090`，然后 `http://127.0.0.1:19090/<path>`。
- `hdc shell` 写 app 沙箱被拒；`file send` 到 `/data/local/tmp` 可用。
- `bindSheet` 内容无法用 `uitest uiInput click` 驱动（坐标落在主窗，点击被当作点遮罩）。

## 下一步

阶段 5 已完成。接着做阶段 6 系统集成：常驻通知、长时任务、剪贴板、屏幕状态。
