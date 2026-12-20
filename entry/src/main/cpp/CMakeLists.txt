cmake_minimum_required(VERSION 3.4.1)
project(clash)

set(CMAKE_CXX_STANDARD 17)

set(NATIVERENDER_ROOT_PATH ${CMAKE_CURRENT_SOURCE_DIR})

# hvigor passes the ABI it is building for; keep a default so a manual cmake
# invocation still resolves the kernel library.
if(NOT DEFINED OHOS_ARCH OR OHOS_ARCH STREQUAL "")
    set(OHOS_ARCH "arm64-v8a")
endif()

include_directories(${NATIVERENDER_ROOT_PATH}
                    ${NATIVERENDER_ROOT_PATH}/include)

# libclash_core.a is the mihomo based kernel built by core_go/build.sh (or
# build.ps1). It is linked statically and not packaged as its own library: the
# OHOS loader (musl) cannot dlopen a library that uses the initial-exec TLS
# model, which the Go runtime does, so the kernel has to live in the initial
# image of the NAPI library instead.
set(CORE_LIB_DIR ${CMAKE_CURRENT_SOURCE_DIR}/../../../libs/${OHOS_ARCH})
include_directories(${CORE_LIB_DIR})

# We define the shared library for the NAPI module
add_library(clash SHARED clash_napi.cpp)

# Link against the kernel, Node-API and hilog for logging
target_link_libraries(clash PUBLIC ${CORE_LIB_DIR}/libclash_core.a libace_napi.z.so libhilog_ndk.z.so)
