#!/usr/bin/env bash
# Builds the mihomo based kernel (libclash_core.a) for HarmonyOS.
#
# Prerequisites:
#   1. Go 1.24+ on PATH
#   2. HarmonyOS NDK (the one shipped with DevEco Studio)
#
# Set OHOS_NDK_HOME to .../sdk/default/openharmony/native (or hms/native).
# The script writes entry/libs/<abi>/libclash_core.a, which
# entry/src/main/cpp/CMakeLists.txt links into libclash.so statically.
set -euo pipefail

here="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
root="$(cd "$here/.." && pwd)"

: "${OHOS_NDK_HOME:?set OHOS_NDK_HOME to the openharmony/native directory of the SDK}"

cc="$OHOS_NDK_HOME/llvm/bin/clang"
sysroot="$OHOS_NDK_HOME/sysroot"
out="$root/entry/libs/arm64-v8a"

mkdir -p "$out"

export CGO_ENABLED=1
export GOOS=linux
export GOARCH=arm64
export CC="$cc"
export CGO_CFLAGS="--target=aarch64-linux-ohos --sysroot=$sysroot"
export CGO_LDFLAGS="--target=aarch64-linux-ohos --sysroot=$sysroot"

cd "$here"
# c-archive, not c-shared: the OHOS dynamic loader (musl) refuses to dlopen a
# library that uses the initial-exec TLS model, which the Go runtime does.
# Linking the archive into libclash.so keeps that TLS in the initial image.
# -buildvcs=false: the repository's index records a submodule that points back
# at the repository root, so any git call made by the build hangs.
go build -buildvcs=false -buildmode=c-archive -trimpath -ldflags "-s -w" -o "$out/libclash_core.a" .

echo "libclash_core.a written to $out"
