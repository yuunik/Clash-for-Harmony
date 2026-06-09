#!/bin/bash

# This script cross-compiles the Golang Clash core for HarmonyOS.
# Prerequisites:
# 1. Golang 1.22+ installed
# 2. HarmonyOS NDK installed and configured

# Set these paths to your actual HarmonyOS NDK paths
OHOS_NDK_HOME="/path/to/ohos-sdk/linux/native"
export CC="${OHOS_NDK_HOME}/llvm/bin/clang"
export CXX="${OHOS_NDK_HOME}/llvm/bin/clang++"
export CGO_ENABLED=1

# Cross-compile for arm64 (HarmonyOS on modern devices)
export GOOS=linux
export GOARCH=arm64

# Add the ohos target sysroot and target arch flags
export CGO_CFLAGS="--target=aarch64-linux-ohos --sysroot=${OHOS_NDK_HOME}/sysroot"
export CGO_LDFLAGS="--target=aarch64-linux-ohos --sysroot=${OHOS_NDK_HOME}/sysroot"

echo "Building libclash.so for HarmonyOS..."
go build -buildmode=c-shared -o ../entry/src/main/cpp/libclash_go.so main.go

echo "Build complete. The library is saved at ../entry/src/main/cpp/libclash_go.so"
echo "You should link this in your CMakeLists.txt"
