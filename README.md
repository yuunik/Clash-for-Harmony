# Clash for Harmony

> Languages: **English** (default) · `zh_CN` · `ja_JP` · `ko_KR` resource qualifiers; any other locale falls back to English.

| Light mode icon | Dark mode icon |
| :---: | :---: |
| <img src="entry/src/main/resources/base/media/app_icon.png" width="160" alt="Clash for Harmony light icon"> | <img src="entry/src/main/resources/base/media/app_icon_dark.png" width="160" alt="Clash for Harmony dark icon"> |

Clash for Harmony is a native HarmonyOS NEXT port of a Clash proxy client, modeled on the Android
Clash for Android layout. It is not a cross-platform shell: the UI, abilities and VPN service are
written directly against HarmonyOS kits (ArkTS + ArkUI, Stage model), and the control surface is
served by a mihomo kernel that runs inside the VPN extension ability.

- Platform: HarmonyOS NEXT, SDK API 26 / HarmonyOS 26.0.0 (`compileSdkVersion 26.0.1`, compatible/target `26.0.0`).
- Stack: ArkTS + ArkUI + Stage model + `VpnExtensionAbility` + HDS immersive material (`@kit.UIDesignKit`) + CMake/NAPI bridge.
- Bundle: `com.github.kr328.clash.harmony`; launcher label `Clash`, recent-tasks name `Clash for Harmony`.
- License: not declared in `oh-package.json5`; upstream cores and reference projects keep their original licenses.

## Features

- **Overview dashboard**: app banner, running status with a connect/disconnect button, live traffic with
  a 60-second uplink/download trend chart, bandwidth, outbound mode, active profile, proxy providers,
  listener list and statistics; the actions card manages providers, runs the service connectivity
  check and clears statistics.
- **Service connectivity**: a sheet that asks the kernel to fetch thirteen popular hosts (Google,
  GitHub, YouTube, ChatGPT, Claude, Gemini, Netflix, Disney+, Prime Video, Spotify, TikTok, Discord,
  Bilibili) through the profile's first selector group and reports the round trip per host, so a
  node that reaches latency checks but not the services shows up before it is trusted. The header
  names the group in use; with the tunnel down the sheet says so and the action stays disabled.
  Each row carries the service's own brand mark from the bundled `media/svc_*` resources, so the
  sheet never fetches icons over the network.
- **Profile management**: create a profile from a subscription link or a local file through a single
  bottom sheet; set the active profile, edit YAML, update a remote subscription, or delete a profile.
  Profiles are persisted in the app sandbox.
- **Proxy control**: every policy group stacked in one list with a sticky header per group; the
  header prints the group name over the selected member and carries the group health check and the
  hide toggle. A gap and a small indent separate the header from its members, and the selected node
  is marked by a bar on its leading edge, so a group reads as a parent with its nodes underneath.
  The quick-jump panel opens from the page toolbar - its only entry - rather than a
  button floating over the list, sits below that toolbar over a scrim that closes it on tap, and is
  only as tall as its rows; two members per row from 600vp; a group can be hidden, and the panel is
  where a hidden group can be brought back. The page re-reads its groups when the tunnel comes up or
  stops, so it never keeps the empty snapshot it took while the kernel was starting. Both a
  group-wide health check and a per-node one refresh the latency shown next to the node, coloured by
  band (under 300 ms, under 1000 ms, above) with an untested or timed-out node left muted.
- **Settings categories**: Launching, App, Inbounds, Profiles updater, Network (outbound IPv6,
  resolver, fake-IP, network interface, hosts) and Help; preference widgets for switches, selectors,
  text fields, links and unique lists, plus a package picker for per-app access control and a bug
  report flow.
- **VPN extension**: `ClashVpnAbility` extends `VpnExtensionAbility`, holds the tunnel parameters
  (local `172.19.0.1/30`, DNS `198.18.0.2`) and route modes — default route, exclude private
  networks, or no route — and starts the mihomo kernel on the tunnel descriptor the system hands over.
  The kernel answers the resolver itself: questions come back as fake addresses from `198.19.0.0/16`,
  the upstream lookup runs over DoH through the tunnel, and TLS/QUIC/HTTP sniffing restores the host
  name for applications that skip the resolver and dial an address they already had. Without those two
  halves a tunnelled application reaches the address it was handed rather than the service it asked
  for — which is what an empty response from a proxied page looks like.
  Connecting from the overview asks for the system VPN permission, waits until the kernel answers on
  `127.0.0.1:9090` and only then reports the tunnel as running; disconnecting stops the kernel before
  the interface goes away. A kernel that fails to start is reported with the kernel's own reason.
- **Tunnel notification**: while the tunnel runs, the extension keeps an ongoing notification with
  the live uplink and downlink rate, sampled every two seconds from the kernel's bandwidth counters.
  Tapping the card opens the app; its two buttons bring the app to the front and stop the tunnel. The
  notification stops sampling while the screen is off and resumes with a fresh baseline when it comes
  back, and three failed reads in a row replace it with a one-off "tunnel stopped" notice. The
  reference client's "hide app" and "close app" entries are not reproduced: an ongoing tunnel
  notification cannot be hidden, and the UI process may be reclaimed by the system at any time.
- **Startup states**: the status card reads "Clash 正在初始化" while the kernel boots, a connect
  attempt that never produced a tunnel leaves a "Clash 启动失败" card with the reason and both a
  retry and the bug report entry, and a kernel that reported an error keeps the same two actions.
- **Diagnostics and clipboard**: Settings → Help copies a state report (version, kernel status and
  error, mode, active profile, traffic, connection count) to the clipboard, and the profile options
  sheet copies a remote profile's subscription link — or the name, for a local profile.
- **Diagnostic log switch**: Settings → Help also has a 诊断日志 toggle, off by default. Off, the
  kernel writes an INFO `core.log` next to the profile; on, it records DEBUG detail, probes the tunnel
  descriptor (an fstat, a read, a system lookup and a direct TCP dial) and echoes every event frame to
  the app log. The probe costs a few network round trips, so the switch is for chasing a failure, and
  it only applies to the next connection.
- **Accessibility**: icon-only controls carry a spoken label and a 44vp touch target, decorative
  icons are hidden from the screen reader, and every colour comes from a light/dark token pair.
- **Phone and wide layouts**: on a phone the destinations sit in a floating bottom island; from
  600vp wide (tablet, unfolded, desktop window) the same bar turns into a rail down the start edge
  so it stays next to the content it switches.
- **Four-language UI**: English is the default (`base`), with `zh_CN`, `ja_JP` and `ko_KR` string
  qualifiers; unsupported system languages resolve to English.
- **Light and dark themes**: in-app colors, the start window, the splash/banner artwork and the
  launcher icon all follow the color mode (follow system / light / dark).
- **Control surface split**: `CoreService` owns two surfaces. Profiles, sessions and the client-only
  configuration categories stay on the sandbox-backed `LocalCore` (they are files, not kernel state);
  the runtime surface (`/status`, `/general`, `/listeners`, proxies, providers, traffic, bandwidth,
  connection counters) comes from the kernel's API on `127.0.0.1:9090` once the tunnel is up. Without
  a kernel, `LocalCore` is read-only for runtime calls: profile import, editing and selection stay real
  (they persist in the app sandbox), while the outbound mode, listeners, proxy selection, providers,
  network settings and statistics report "Core is not running" instead of pretending the change was
  applied. Settings the app owns but the kernel does not expose yet (Inbounds, Profiles updater,
  Network) keep reporting that they are unsupported while the kernel is running.

## Icons and splash screen

Icons and the splash/banner follow the color mode. The in-app artwork and start window resolve the
`dark` resource qualifier automatically; the desktop launcher icon does not re-resolve the qualifier
on its own, so it is switched explicitly at runtime through `bundleManager.setAlternateIcon`.

| Purpose | Light resource | Dark resource |
| :--- | :--- | :--- |
| Default launcher icon | `entry/src/main/resources/base/media/app_icon.png` | `entry/src/main/resources/base/media/app_icon_dark.png` (alternate icon `dark`) |
| Qualifier launcher fallback | `entry/src/main/resources/base/media/app_icon.png` | `entry/src/main/resources/dark/media/app_icon.png` |
| Splash / banner foreground | `entry/src/main/resources/base/media/app_icon_transparent.png` | `entry/src/main/resources/dark/media/app_icon_transparent.png` |
| Start-window background | `entry/src/main/resources/base/element/color.json` | `entry/src/main/resources/dark/element/color.json` |

The alternate icon is declared in `AppScope/app.json5` under `alternateIcons`. On launch and on every
configuration change, `EntryAbility.applyAppIcon` reads the active color mode: dark mode enables the
`dark` alternate icon; light mode clears the alternate icon and returns to the default.

## Directory structure

```text
Clash-for-Harmony/
├── AppScope/                        App-level config, icon, and label
│   ├── app.json5                    Bundle name, version, default icon, alternateIcons
│   └── resources/                   App-level base/dark icon resources
├── build-profile.json5              Project build config (API 26 / HarmonyOS 26.0.0)
├── hvigorfile.ts                    Project hvigor script
├── hvigor/                          hvigor settings
├── oh-package.json5                 Package info and dependencies
├── core_go/                         Go kernel source (mihomo wrapper, not a hvigor module)
│   ├── main.go                      Kernel entry, loopback adapter and NAPI exports
│   ├── go.mod / go.sum              Pinned mihomo version
│   ├── ohos_g.c                     Per-thread `g` slot in a pthread key (OHOS TLS workaround)
│   ├── ohos/                        Go runtime overlay and the patched gVisor file
│   ├── build.sh                     Cross-compile from Linux/macOS
│   └── build.ps1                    Cross-compile from Windows
├── cat_vpn/                         Upstream Android/Gradle source kept for reference only
├── .agents/                         Agent skills: repo conventions and HarmonyOS NEXT reference
└── entry/                           Main HAP module
    ├── build-profile.json5          Module build config (`externalNativeOptions`, arm64-v8a)
    ├── hvigorfile.ts                Module hvigor script
    ├── libs/arm64-v8a/              Prebuilt kernel: `libclash_core.a` (+ generated header)
    └── src/main/
        ├── module.json5             Ability, VPN extension, and permissions
        ├── cpp/                     NAPI C++ bridge
        │   ├── CMakeLists.txt
        │   ├── clash_napi.cpp
        │   └── types/libclash/      Type declarations for the `libclash.so` import
        ├── ets/
        │   ├── entryability/        EntryAbility (UI entry, bootstrap, launcher icon)
        │   ├── vpnability/          ClashVpnAbility (VPN extension)
        │   ├── common/              Constants, theme, i18n, preferences, format, secure store
        │   ├── components/          Reusable UI and preference widgets
        │   ├── model/               Clash config models and parser
        │   ├── service/             Core service, local core, Clash API, storage, VPN plan
        │   └── pages/              Overview, Profiles, Proxies, Settings, Index shell
        └── resources/               Strings, colors, icons, routes, network config
```

## Quick start

### Requirements

- DevEco Studio with the HarmonyOS SDK API 26 (HarmonyOS 26.0.0).
- The hvigor command-line tool bundled with DevEco Studio.
- Go 1.24+ and the HarmonyOS NDK (bundled with DevEco Studio) when rebuilding the kernel.
- `entry/libs/arm64-v8a/libclash_core.a` is not committed. Build it once with `core_go/build.ps1`
  (Windows) or `core_go/build.sh` (Linux/macOS) before assembling the HAP: `CMakeLists.txt` links it
  into `libclash.so` statically.
- `core_go/build.ps1` patches two dependencies on the fly, so the first build needs network access to
  the module proxy: the Go runtime overlay in `core_go/ohos/` and a local copy of the patched gVisor
  module (see [Rebuilding the kernel](#rebuilding-the-kernel)).

### Building the HAP

From the repository root, use DevEco Studio's bundled Node and hvigor (the `hvigorw.bat` wrapper
relies on `node.exe` being on `PATH`):

```powershell
& 'F:\Program Files\Huawei\DevEco Studio\tools\node\node.exe' `
  'F:\Program Files\Huawei\DevEco Studio\tools\hvigor\bin\hvigorw.js' `
  --mode module -p module=entry@default -p product=default `
  -p requiredDeviceType=phone assembleHap `
  --analyze=normal --parallel --incremental --daemon
```

A successful build reports `BUILD SUCCESSFUL`. The output is
`entry/build/default/outputs/default/entry-default-signed.hap` (debug signing from
`build-profile.json5`).

The HAP carries two arm64-v8a libraries: `libclash.so` (NAPI bridge plus the statically linked mihomo
kernel, compiled by hvigor through `externalNativeOptions`) and `libc++_shared.so`.

### Rebuilding the kernel

The kernel is the Go module in `core_go/`, which wraps mihomo and exposes four C entry points. The
scripts cross-compile it for `openharmony/arm64` with the NDK's clang and write
`entry/libs/arm64-v8a/libclash_core.a` plus the generated `libclash_core.h` the NAPI bridge includes.
The archive is linked into `libclash.so` rather than shipped as its own library, and three patches make
a Go runtime work inside a `dlopen`ed OHOS library:

- **Thread pointer.** The OHOS loader (musl) gives a `dlopen`ed library no static TLS offsets, and
  mihomo's goroutine switch keeps `g` in TLS, so the runtime cannot use TP-relative storage at all.
  `core_go/ohos/tls_arm64.s` (overlaid onto `GOROOT/src/runtime/`) replaces `load_g`/`save_g` with
  calls into `core_go/ohos_g.c`, which stores `g` in a pthread key.
- **Startup arguments.** musl runs `.init_array` without arguments, so `core_go/ohos/asm_arm64.s` starts
  the runtime with `argc = 0` and a zeroed, word-aligned `argv`/`envp`/`auxv` block.
- **TUN file descriptor.** gVisor's `fdbased` link treats any fd `fstat` refuses as fatal; the kernel
  receives the VPN fd, whose `fstat` is denied. `core_go/ohos/patches/gvisor_fdbased_endpoint.go`
  copies the file and, on `fstat` failure, keeps going on the socket-fd-untestable path.
  The build copies the whole gVisor module to a local directory (go refuses to overlay files under
  `GOMODCACHE`), applies the patch and builds against a generated `-modfile`.
- **Script mode.** mihomo has three tunnel modes; this client's dashboard offers a fourth one, so
  `core_go/ohos/patches/mihomo/` adds `script` to the mode mapping, a `Script` case to
  `resolveMetadata` and a goja-backed `matchScript`. Both gVisor and mihomo are staged the same way:
  copy, patch, `replace` in a generated `-modfile`.

The kernel is also built with `-tags with_gvisor`, because mihomo's `tun` inbound needs the gVisor
stack; without it, starting the TUN adapter fails with `gVisor is not included in this build`.

```powershell
# Windows: DevEco's SDK lives under "Program Files"; the script creates a space-free junction for CC.
.\core_go\build.ps1
```

```bash
# Linux/macOS: point OHOS_NDK_HOME at .../sdk/default/openharmony/native
OHOS_NDK_HOME=/path/to/native ./core_go/build.sh
```

Both scripts pass `-buildvcs=false`: a `git` call from inside the build once hung on the nested
`.codegenie` repository that the parent tree recorded as a gitlink. That entry is gone from the index
and `.codegenie/` is ignored, so the flag is now only belt and braces. After a new archive, delete the
three intermediates (`intermediates/cmake/default/obj/arm64-v8a/libclash.so`, its
`intermediates/libs` and `stripped_native_libs` counterparts) or hvigor will not relink; then run the
hvigor build so the new library is packaged.

### Known limitations

- **The VPN routes only traffic that the profile sends through the tunnel.** The extension inserts a
  default route over the kernel interface `vpn-tun` (the name HarmonyOS fixes for the virtual NIC), but
  `protect(fd)` has no HarmonyOS equivalent, so the kernel's own sockets would be captured by its own
  tunnel and loop. Instead the extension adds its own bundle to `blockedApplications` whenever the
  profile does not define trusted applications; a profile that lists trusted applications must list the
  app itself or DNS in the kernel will fail.
- The kernel is loaded into the VPN extension process, not run as a separate process: a kernel crash
  takes the extension down with it, so the UI can report an error but cannot restart the kernel on
  its own. The kernel writes its own log to `files/profiles/core.log`; `hdc file recv` it to see why a
  connection failed, and flip Settings → Help → 诊断日志 before reconnecting when the INFO log is not
  enough.
- HarmonyOS has no `protect(fd)` equivalent, so the kernel's outbound sockets are not excluded from the
  tunnel; the loopback control API stays reachable because it never leaves `127.0.0.1`.
- Changing the active profile while connected does not reload the kernel; disconnect and connect again.
- System proxy, redirect and transparent-proxy listeners report as unsupported. The DNS and HTTP &
  Socks5 listeners can be switched at runtime: mihomo is told to bind or unbind their sockets,
  without reloading the configuration, so the tunnel keeps running either way.
- Automatic profile updates run on a foreground timer: `@every <duration>`, `@daily`, `@weekly` and
  five-field cron expressions are evaluated once a minute while the app is alive, and a window missed
  while the app was away runs on the next launch. HarmonyOS gives an app no background slot for this,
  so a profile that comes due while the app stays closed is updated late rather than on time.
- Update results are notified only while the update runs, and only once the user grants notifications:
  an automatic update posts a short notification on success or failure, following the two switches in
  **Settings → Profiles**. A denied permission leaves the result in the app log only.
- The tunnel notification lives in the VPN extension process rather than in a background task: the
  extension's timers keep running while the app is in the background, so requesting a long-running task
  from the UI would only add a second, system-owned "app is running" notification next to the tunnel one.
- **Download with proxy has no effect yet.** An automatic update downloads in the UI process, which has
  no proxy-aware HTTP client, so the switch is stored and shown but every fetch goes out directly.
- Saving a profile reports stage progress but not a per-provider count: the kernel loads the whole YAML
  from disk in one write, so there is no per-provider upload to report against.
- The two-column profile grid could only be verified in a single-column phone window; the 600vp
  breakpoint has not been seen on a tablet.

## Operation guide

### 1. Overview

1. The splash/banner appears first, followed by the dashboard.
2. The status card shows the active profile and a **Connect** / **Disconnect** button. Connecting asks
   for the system VPN permission, creates the tunnel and starts the kernel; the card switches to the
   loading state until the control API answers, and reports the kernel's reason when the tunnel or the
   kernel fails.
3. Once running, the card reports the active profile, the traffic card shows live up/down rates split
   by direct and proxied traffic, and the statistics card accumulates totals until cleared.
4. Editing the active profile's file on disk makes a "profile changed" bar appear with a **Reload**
   action. Reloading rebuilds the tunnel: the kernel cannot take a new configuration in place, because
   the TUN descriptor belongs to the VPN service and dies with the old link.
5. The outbound mode is remembered: the mode picked on the dashboard is replayed onto the kernel after
   every connect, so it survives a process restart. Polling stops while the app is in the background
   and resumes on return; the tunnel itself keeps running.
6. The mode row has four chips: direct, global, rule and **script**. Script is only usable when the
   active profile carries a `script:` key — the kernel compiles it at load, `GET /general` then reports
   `script: true`, and the chip lights up. Picking the chip asks the kernel for the fourth tunnel mode,
   where every connection names its own proxy; without a script the chip stays dimmed and selecting it
   reports that the profile has no script, because the kernel rejects `mode: script` outright.
   The script may be written as a single-line body (`script: <expressions>`) or as a block ending in
   `code: |`, and must define `function main(ctx)` returning a proxy name, `DIRECT` or `REJECT`.
   An unknown name fails only that connection, with the kernel's message. A profile whose own
   document has no `script:` can still use the mode: the editor's **Script** row attaches a sidecar
   file, which the kernel reads instead (see Profiles).
7. The status card follows a server-sent event stream (`/events`) instead of being polled: the kernel
   pushes the executor state, the loaded profile and the mode whenever they change, and the periodic
   poll only carries the traffic counters. When the stream ends it is re-subscribed a few seconds
   later, and polling takes the status back over in the meantime.
8. A kernel that stops answering turns the status card into an error state that shows the reason and
   offers **Open BugReport**.
9. The listener list reports what the kernel opened, always in the same order (VPN, system proxy,
   TUN, DNS, HTTP & Socks5, redirect, transport proxy, external controller) and always with all
   eight rows, because the card keeps its idle rows instead of emptying while the core is down.
   The VPN and TUN switches are connect and disconnect; the DNS and HTTP & Socks5 switches bind and
   unbind their sockets on the running kernel, so turning HTTP & Socks5 off closes the mixed port and
   turning DNS off closes the resolver socket while the tun keeps resolving through the kernel. The
   remaining four rows are off and state why this platform cannot offer them.
10. The actions card opens the provider list (with per-provider subscription refresh), opens the
    service connectivity sheet, and clears the collected statistics.
11. **Service connectivity** runs `GET /proxies/{group}/delay?url=…` on the kernel for each listed
    host, so the requests leave through the tunnel's node rather than from this app: the app blocks
    its own bundle from its tunnel to keep the kernel's sockets out of the tun, which is why an
    in-app HTTP client would only ever measure the direct network. The header names the group used —
    the profile's first selector, or GLOBAL when the profile has none. A host that answers with any
    HTTP status counts as reachable, a probe out of time counts as Timeout, and anything else shows
    the kernel's message under the URL.

### 2. Profiles

1. Open the Profiles tab and use the "New Profile" card to add a configuration. The grid shows one
   card per row on a phone and two columns from 600vp (tablet or a wide window).
2. The profile in use carries a primary-coloured outline and an **In use** label; it follows the
   selection saved in preferences, so it is still marked while the tunnel is down.
3. Import by URL, text, or picked file; the single attached bottom sheet switches between the create
   flow and the editor.
4. Use the profile card's options (the icon at its top right) to set it active, edit YAML, update the
   remote subscription, copy its subscription link, or delete it. On a phone, swiping a row left
   reveals the same delete button; wide windows keep the two-column grid, where a swipe has no
   meaning. Committing an edit writes the YAML back to the profile on disk, which is what makes the
   "profile changed" bar on Overview appear.
   **Copy link** puts the remote URL on the clipboard; a local profile has no link, so its name is
   copied instead.
5. When the profile list cannot be read, a card shows the reason with a **Retry** action instead of
   an empty list.
6. Saving an edit first verifies the YAML, then reports the stage it is in — verifying, saving or
   uploading providers `n/m` — and committing writes the document back to the profile on disk.
7. The auto-update expression set in the editor is evaluated once a minute: `@every 1h`, `@daily`,
   `@weekly` and cron lines all work, and a due profile with a remote URL is re-downloaded without
   asking (a missed window runs on the next launch).
8. The editor's **Script** row attaches a JavaScript file to the profile: **Choose** picks a `.js` or
   `.txt` file, **View / edit** opens it in the same sheet the configuration uses, and **Remove**
   detaches it. The script is stored next to the profile (`<id>.script.js`) instead of inside its
   YAML, because a remote subscription rewrites the whole document on refresh and would drop a
   `script:` block with it. The kernel reads the sidecar when the document carries no `script:`, so a
   subscription becomes usable with the Script mode; a change takes effect on the next reconnect.

### 3. Proxies

1. Open the Proxies tab. The group filter panel switches between proxy groups.
2. Tap a member to select it; latency labels show URL-test results.

### 4. Settings

- **Launching**: the basic mode card, plus the reference client's RunAs and Shizuku modes kept as
  greyed cards labelled unsupported.
- **App**: two groups — the auto-start switch (disabled in this build) under "App", and color mode
  (follow system / light / dark) under "UI".
- **Inbounds**: VPN (route mode, DNS hijack, access control, package picker), the DNS listener
  (listen address, IPv6, use hosts) and the HTTP & Socks5 listener (port, and proxy users entered as
  a name and a password). The remaining five entries — system proxy, TUN, redirect, transport proxy,
  external controller — are listed but greyed out with the reason they cannot be configured here.
- **Profiles**: updater settings (with tunnel, success/failure notification, retry count).
- **Network**: outbound IPv6, resolver servers, fake-IP, network interface and hosts; hosts entries
  are entered as a hostname and an address.
- **Help**: the bug report flow, which asks whether the report should be encrypted, then collects
  the kernel state and hands it to the system save dialog — AES-256-GCM into `clash-bugreport.bin`,
  or the plain text of the same report into `clash-bugreport.txt` for a device where the crypto kit
  refuses to run — and **Copy diagnostics**,
  which puts a state report (version, kernel status and error, outbound mode, active profile,
  traffic, connection count, timestamp) on the clipboard so it can be pasted into a report.

The three editable listeners behave differently. The VPN entry is the tunnel plan: route mode, DNS
hijack and access control are stored on the device and published to the VPN extension before the
tunnel comes up, so it can be edited while the tunnel is down. DNS and HTTP & Socks5 are kernel state:
they need a running core and are applied by re-parsing the configuration, so a changed port answers on
the new port immediately. Saving either one without a kernel reports "Core is not running" in the
shared snackbar; reaching a listener this platform cannot offer reports why instead of pretending the
edit was applied.

The Network category is kernel state too: outbound IPv6, resolver servers, fake-IP, network interface
and hosts are read from the running configuration, and a change is applied by re-parsing the merged
configuration, so it takes effect without restarting the tunnel. Values the kernel rejects (a malformed
nameserver, an empty bootstrap list) are refused with the parser's own message and the page re-reads
what is actually in effect. Without a kernel this category reports "Core is not running".

Only the Profiles-updater category still describes settings the kernel does not expose, so it keeps
reporting that it is unsupported after connecting; the rest of the kernel-backed surface (status,
mode, proxies, providers, traffic) is live.

### 5. Theme and icon

1. Choose Follow system, Light, or Dark under Settings → App.
2. Changing the color mode syncs in-app colors, the start window, the banner artwork and the launcher
   icon. Dark mode uses the dark alternate icon; light mode returns to the default light icon.

## Code and source references

- **Upstream UI reference**: the Android Clash for Android client (`cat_vpn/`,
  `com.github.kr328.clash`) defines the page layout, preference categories and behavior mirrored
  here; it is kept for reference only and is not a buildable hvigor module.
- **Core ecosystem**: the Clash / mihomo (Clash Meta) proxy core, see
  <https://github.com/MetaCubeX/mihomo>.
- **Native bridge**: `entry/src/main/cpp/clash_napi.cpp` exposes the NAPI entry; the Go core source
  lives in `core_go/`.
- **System capabilities**: HarmonyOS SDK, ArkUI, ArkTS, Ability Kit, Network Kit, Localization Kit,
  UIDesign Kit (HDS immersive material), and API 26 `setAlternateIcon`.
- **Agent skills** (`.agents/skills/`):
  - `harmonyos-arkui/` — this repo's ArkTS restrictions, resource/i18n conventions and semantic UI
    contract; load before editing `.ets`.
  - `harmony-next/` — a trimmed HarmonyOS NEXT reference layer (guides, scaffolds, NDK/IDE/emulator
    playbooks and templates) vendored from `linhay/harmony-next.skills`. The offline API snapshot is
    not bundled; verify API signatures against the local SDK declarations and Huawei online docs.

## Acknowledgments

- Thanks to the mihomo / Clash Meta community for the proxy core design this client targets.
- Thanks to the Clash for Android project for the product layout and settings reference.
- Thanks to the Huawei HarmonyOS / OpenHarmony documentation and community for ArkUI immersive
  materials, the VPN extension, and light/dark resource adaptation.

## License

This project does not declare a license in `oh-package.json5`. Upstream cores and reference projects
continue to follow their original licenses.
