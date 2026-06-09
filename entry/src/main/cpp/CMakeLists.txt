cmake_minimum_required(VERSION 3.4.1)
project(clash)

set(NATIVERENDER_ROOT_PATH ${CMAKE_CURRENT_SOURCE_DIR})

include_directories(${NATIVERENDER_ROOT_PATH}
                    ${NATIVERENDER_ROOT_PATH}/include)

# We define the shared library for the NAPI module
add_library(clash SHARED clash_napi.cpp)

# Link against the Node-API and hilog for logging
target_link_libraries(clash PUBLIC libace_napi.z.so libhilog_ndk.z.so)
