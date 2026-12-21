# Builds the mihomo based kernel (libclash_core.so) for HarmonyOS from Windows.
#
# DevEco's SDK lives under "Program Files", and Go splits CC on whitespace, so a
# space-free junction to the native SDK is created on demand. Override the
# location with OHOS_NDK_HOME when the SDK is installed elsewhere.
param(
    [string]$SdkNative = 'F:\Program Files\Huawei\DevEco Studio\sdk\default\openharmony\native'
)

$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$out = Join-Path $root 'entry\libs\arm64-v8a'

if (-not (Test-Path (Join-Path $SdkNative 'llvm\bin\clang.exe'))) {
    throw "HarmonyOS NDK not found at $SdkNative. Set -SdkNative to the openharmony/native directory."
}

$ndk = $SdkNative
if ($ndk -match '\s') {
    $ndk = 'C:\ohos-sdk-native'
    if (-not (Test-Path (Join-Path $ndk 'llvm\bin\clang.exe'))) {
        cmd /c mklink /J "$ndk" "$SdkNative" | Out-Null
    }
}

New-Item -ItemType Directory -Force -Path $out | Out-Null

# c-archive packing shells out to `ar`, which the NDK ships as `llvm-ar`; a copy
# named ar.exe makes the packer find it without touching PATH semantics.
$shim = Join-Path $env:LOCALAPPDATA 'clash-for-harmony\tools'
$llvmAr = Join-Path $ndk 'llvm\bin\llvm-ar.exe'
if (Test-Path $llvmAr) {
    New-Item -ItemType Directory -Force -Path $shim | Out-Null
    Copy-Item $llvmAr (Join-Path $shim 'ar.exe') -Force
    $env:PATH = "$shim;$env:PATH"
}

$env:GOPROXY = if ($env:GOPROXY) { $env:GOPROXY } else { 'https://goproxy.cn,direct' }
$env:CGO_ENABLED = '1'
$env:GOOS = 'linux'
$env:GOARCH = 'arm64'
$env:CC = "$($ndk.Replace('\','/'))/llvm/bin/clang.exe"
$env:CGO_CFLAGS = "--target=aarch64-linux-ohos --sysroot=$($ndk.Replace('\','/'))/sysroot"
$env:CGO_LDFLAGS = "--target=aarch64-linux-ohos --sysroot=$($ndk.Replace('\','/'))/sysroot"

Push-Location $PSScriptRoot
try {
    # The runtime patches in ohos/ are injected with -overlay, so the installed
    # Go toolchain is left untouched. The JSON has to name absolute paths, hence
    # it is generated here rather than checked in.
    $goroot = (& go env GOROOT).Trim()
    if (-not $goroot) {
        throw 'go env GOROOT returned nothing'
    }
    $gorootSrc = $goroot.Replace('\', '/') + '/src/runtime/'
    $replace = [ordered]@{}
    foreach ($name in @('tls_arm64.s', 'asm_arm64.s')) {
        $replace[$gorootSrc + $name] = (Join-Path $PSScriptRoot "ohos\$name").Replace('\', '/')
    }
    $overlay = Join-Path $PSScriptRoot 'ohos\overlay.json'
    [System.IO.File]::WriteAllText($overlay, (@{ Replace = $replace } | ConvertTo-Json -Depth 3))

    # The gVisor tunnel stack refuses to start when fstat() on the vNIC
    # descriptor is denied, which is the case on OHOS even though read and write
    # work (see ohos/patches/gvisor_fdbased_endpoint.go). -overlay may not touch
    # GOMODCACHE, so the module is copied into a local scratch directory, the
    # patch is applied there, and a generated modfile points the build at it.
    $module = (& go list -m -f '{{.Dir}}|{{.Version}}' github.com/metacubex/gvisor).Trim()
    if (-not $module) {
        throw 'go list could not resolve github.com/metacubex/gvisor'
    }
    $gvisorSource, $gvisorVersion = $module -split '\|'

    $deps = Join-Path $env:LOCALAPPDATA 'clash-for-harmony\deps'
    $gvisorCopy = Join-Path $deps 'gvisor'
    $stamp = Join-Path $gvisorCopy '.ohos-version'
    if (-not (Test-Path $stamp) -or (Get-Content $stamp -Raw).Trim() -ne $gvisorVersion) {
        if (Test-Path $gvisorCopy) {
            Remove-Item $gvisorCopy -Recurse -Force
        }
        New-Item -ItemType Directory -Force -Path $gvisorCopy | Out-Null
        Copy-Item (Join-Path $gvisorSource '*') $gvisorCopy -Recurse -Force
        Get-ChildItem $gvisorCopy -Recurse -File | ForEach-Object { $_.IsReadOnly = $false }
        Set-Content $stamp $gvisorVersion
    }

    $patched = Join-Path $gvisorCopy 'pkg\tcpip\link\fdbased\endpoint.go'
    Copy-Item (Join-Path $PSScriptRoot 'ohos\patches\gvisor_fdbased_endpoint.go') $patched -Force
    Set-ItemProperty -Path $patched -Name IsReadOnly -Value $false

    # mihomo needs two edits -overlay cannot make either: the mode parser has to
    # learn the fourth mode, and the resolve switch has to call it. Copied the
    # same way as gvisor, then pointed at by a second replace line.
    $core = (& go list -m -f '{{.Dir}}|{{.Version}}' github.com/metacubex/mihomo).Trim()
    if (-not $core) {
        throw 'go list could not resolve github.com/metacubex/mihomo'
    }
    $coreSource, $coreVersion = $core -split '\|'

    $coreCopy = Join-Path $deps 'mihomo'
    $coreStamp = Join-Path $coreCopy '.ohos-version'
    if (-not (Test-Path $coreStamp) -or (Get-Content $coreStamp -Raw).Trim() -ne $coreVersion) {
        if (Test-Path $coreCopy) {
            Remove-Item $coreCopy -Recurse -Force
        }
        New-Item -ItemType Directory -Force -Path $coreCopy | Out-Null
        Copy-Item (Join-Path $coreSource '*') $coreCopy -Recurse -Force
        Get-ChildItem $coreCopy -Recurse -File | ForEach-Object { $_.IsReadOnly = $false }
        Set-Content $coreStamp $coreVersion
    }

    $corePatches = Join-Path $PSScriptRoot 'ohos\patches\mihomo'
    Copy-Item (Join-Path $corePatches 'tunnel_mode.go') (Join-Path $coreCopy 'tunnel\mode.go') -Force
    Copy-Item (Join-Path $corePatches 'tunnel_script_mode.go') (Join-Path $coreCopy 'tunnel\script_mode.go') -Force

    # The resolve switch is spliced rather than replaced: the rest of tunnel.go
    # is mihomo's own code and patching by hand would rot with every bump.
    $tunnelFile = Join-Path $coreCopy 'tunnel\tunnel.go'
    $tunnelText = [System.IO.File]::ReadAllText($tunnelFile)
    if ($tunnelText -notmatch 'case Script:') {
        $anchor = "(?m)^`tcase Global:\r?\n`t`tproxy = proxies\[`"GLOBAL`"\]\r?\n"
        $found = [regex]::Match($tunnelText, $anchor)
        if (-not $found.Success) {
            throw 'mihomo resolveMetadata switch does not look like the patched shape'
        }
        $hook = "`tcase Script:`n`t`tproxy, err = matchScript(metadata)`n"
        $cut = $found.Index + $found.Length
        $tunnelText = $tunnelText.Substring(0, $cut) + $hook + $tunnelText.Substring($cut)
        [System.IO.File]::WriteAllText($tunnelFile, $tunnelText)
    }

    $modFile = Join-Path $deps 'build.mod'
    Copy-Item (Join-Path $PSScriptRoot 'go.mod') $modFile -Force
    Copy-Item (Join-Path $PSScriptRoot 'go.sum') (Join-Path $deps 'build.sum') -Force
    Add-Content $modFile ("`nreplace github.com/metacubex/gvisor => " + $gvisorCopy.Replace('\', '/'))
    Add-Content $modFile ("`nreplace github.com/metacubex/mihomo => " + $coreCopy.Replace('\', '/'))

    # c-archive, not c-shared: nothing here may rely on the dynamic loader. The
    # archive is linked into libclash.so, whose TLS access goes through the
    # patched runtime (see ohos/ and ohos_tls.c).
    # -buildvcs=false: the repository's index records a submodule that points
    # back at the repository root, so any git call made by the build hangs.
    # -tags with_gvisor: mihomo compiles the gVisor tunnel stack only when this
    # tag is set; without it the tun listener refuses to start at runtime.
    go build -buildvcs=false -modfile $modFile -mod=mod -overlay $overlay -tags with_gvisor -buildmode=c-archive -trimpath -ldflags "-s -w" -o (Join-Path $out 'libclash_core.a') .
    if ($LASTEXITCODE -ne 0) {
        throw "go build failed with exit code $LASTEXITCODE"
    }
} finally {
    Pop-Location
}

Write-Output "libclash_core.a written to $out"
