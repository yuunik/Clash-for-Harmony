# Clash for Harmony

> Languages: **English** (default) · `zh_CN` · `ja_JP` · `ko_KR` resource qualifiers; any other locale falls back to English.

| Light mode icon | Dark mode icon |
| :---: | :---: |
| <img src="entry/src/main/resources/base/media/app_icon.png" width="160" alt="Clash for Harmony light icon"> | <img src="entry/src/main/resources/base/media/app_icon_dark.png" width="160" alt="Clash for Harmony dark icon"> |

Clash for Harmony is a native HarmonyOS NEXT port of a Clash proxy client, modeled on the Android
Clash for Android layout. It is not a cross-platform shell: the UI, abilities and VPN service are
written directly against HarmonyOS kits (ArkTS + ArkUI, Stage model), and the control surface is
backed by an in-process core implementation before a real kernel is attached.

- Platform: HarmonyOS NEXT, SDK API 26 / HarmonyOS 26.0.0 (`compileSdkVersion 26.0.1`, compatible/target `26.0.0`).
- Stack: ArkTS + ArkUI + Stage model + `VpnExtensionAbility` + HDS immersive material (`@kit.UIDesignKit`) + CMake/NAPI bridge.
- Bundle: `com.github.kr328.clash.harmony`; launcher label `Clash`, recent-tasks name `Clash for Harmony`.
- License: not declared in `oh-package.json5`; upstream cores and reference projects keep their original licenses.

## Features

- **Overview dashboard**: app banner, running status, live traffic and bandwidth, outbound mode,
  active profile, proxy providers, listener list and statistics; the actions card manages providers
  and clears statistics.
- **Profile management**: import URL subscriptions, local files or YAML text through a single bottom
  sheet; set the active profile, edit YAML, update a remote subscription, copy the subscription link,
  or delete a profile. Profiles are persisted in the app sandbox.
- **Proxy control**: proxy groups with sticky headers, a group filter panel, per-node selection and
  URL-test latency results.
- **Settings categories**: Launching, App, Inbounds, Profiles updater, Network (outbound IPv6,
  resolver, fake-IP, network interface, hosts) and Help; preference widgets for switches, selectors,
  text fields, links and unique lists, plus a package picker for per-app access control and a bug
  report flow.
- **VPN extension**: `ClashVpnAbility` extends `VpnExtensionAbility` and holds the tunnel parameters
  (local `172.19.0.1/30`, DNS `172.19.0.2`) and route modes — default route, exclude private
  networks, or no route. The ability lifecycle is wired through `CoreService.start/stop`; the
  dashboard does not yet surface a start/stop control.
- **Four-language UI**: English is the default (`base`), with `zh_CN`, `ja_JP` and `ko_KR` string
  qualifiers; unsupported system languages resolve to English.
- **Light and dark themes**: in-app colors, the start window, the splash/banner artwork and the
  launcher icon all follow the color mode (follow system / light / dark).
- **Local control surface**: `CoreService` dispatches to the sandbox-backed `LocalCore` by default
  and switches to the HTTP/control-socket API (`ClashApi`, `127.0.0.1:9090`) once a real kernel is
  attached.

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
├── core_go/                         Go core source (placeholder cross-compile, not a hvigor module)
│   ├── main.go
│   └── build.sh
├── cat_vpn/                         Upstream Android/Gradle source kept for reference only
└── entry/                           Main HAP module
    ├── build-profile.json5          Module build config
    ├── hvigorfile.ts                Module hvigor script
    └── src/main/
        ├── module.json5             Ability, VPN extension, and permissions
        ├── cpp/                     NAPI C++ bridge
        │   ├── CMakeLists.txt
        │   └── clash_napi.cpp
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
- No prebuilt native library is committed; the UI currently runs against the in-process `LocalCore`
  fallback. The NAPI bridge in `entry/src/main/cpp` and the Go core in `core_go` are scaffolding for a
  later real kernel integration.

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

### Rebuilding the Go core (optional)

`core_go/build.sh` cross-compiles the Go core to `libclash_go.so` for `openharmony/arm64`. Set
`OHOS_NDK_HOME` to the HarmonyOS NDK and run the script from `core_go/`; this is only needed when a
real kernel library is wired into the NAPI bridge.

## Operation guide

### 1. Overview

1. The splash/banner appears first, followed by the dashboard.
2. The status area shows the active profile, traffic, outbound mode, listeners and connection
   statistics.
3. The actions card opens the provider list (with per-provider subscription refresh) and clears the
   collected statistics.

### 2. Profiles

1. Open the Profiles tab and use the "New Profile" card to add a configuration.
2. Import by URL, text, or picked file; the single attached bottom sheet switches between the create
   flow and the editor.
3. Use the profile card options to set it active, edit YAML, update the remote subscription, copy the
   subscription link, or delete it.

### 3. Proxies

1. Open the Proxies tab. The group filter panel switches between proxy groups.
2. Tap a member to select it; latency labels show URL-test results.

### 4. Settings

- **Launching**: launch mode summary.
- **App**: color mode (follow system / light / dark) and an auto-start switch (disabled in this build).
- **Inbounds**: listener and system-proxy configuration, VPN access-control mode (allow all / allow
  packages / disallow packages) and the per-app package picker.
- **Profiles**: updater settings (with tunnel, success/failure notification, retry count).
- **Network**: outbound IPv6, resolver servers, fake-IP, network interface and hosts.
- **Help**: diagnostics and the bug report flow.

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

## Acknowledgments

- Thanks to the mihomo / Clash Meta community for the proxy core design this client targets.
- Thanks to the Clash for Android project for the product layout and settings reference.
- Thanks to the Huawei HarmonyOS / OpenHarmony documentation and community for ArkUI immersive
  materials, the VPN extension, and light/dark resource adaptation.

## License

This project does not declare a license in `oh-package.json5`. Upstream cores and reference projects
continue to follow their original licenses.
