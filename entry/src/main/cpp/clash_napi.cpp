#include "napi/native_api.h"
#include <hilog/log.h>
#include <thread>
#include <chrono>
#include <string>

#define LOG_TAG "ClashNapi"
#define LOG_DOMAIN 0x0000

static napi_threadsafe_function tsfn = nullptr;
static std::thread nativeThread;
static bool isRunning = false;

// Mock Go Core function
extern "C" void startVpnNative(int fd) {
    OH_LOG_Print(LOG_APP, LOG_INFO, LOG_DOMAIN, LOG_TAG, "Clash native core would start here with FD: %{public}d", fd);
    isRunning = true;
    
    // Simulate background thread generating traffic data
    nativeThread = std::thread([]() {
        int up = 100;
        int down = 200;
        while(isRunning) {
            std::this_thread::sleep_for(std::chrono::seconds(1));
            if (tsfn != nullptr) {
                up += 50;
                down += 150;
                std::string* payload = new std::string("{\"type\":\"traffic\",\"up\":" + std::to_string(up) + ",\"down\":" + std::to_string(down) + "}");
                napi_status status = napi_call_threadsafe_function(tsfn, payload, napi_tsfn_nonblocking);
                if (status != napi_ok) {
                    OH_LOG_Print(LOG_APP, LOG_ERROR, LOG_DOMAIN, LOG_TAG, "Failed to call tsfn");
                }
            }
        }
    });
}

extern "C" void stopVpnNative() {
    OH_LOG_Print(LOG_APP, LOG_INFO, LOG_DOMAIN, LOG_TAG, "Clash native core would stop here");
    isRunning = false;
    if (nativeThread.joinable()) {
        nativeThread.join();
    }
}

static void CallJs(napi_env env, napi_value js_cb, void* context, void* data) {
    std::string* payload = static_cast<std::string*>(data);
    if (env != nullptr && js_cb != nullptr) {
        napi_value undefined;
        napi_get_undefined(env, &undefined);
        napi_value args[1];
        napi_create_string_utf8(env, payload->c_str(), NAPI_AUTO_LENGTH, &args[0]);
        napi_call_function(env, undefined, js_cb, 1, args, nullptr);
    }
    delete payload;
}

static napi_value RegisterCallback(napi_env env, napi_callback_info info) {
    size_t argc = 1;
    napi_value args[1];
    napi_get_cb_info(env, info, &argc, args, nullptr, nullptr);

    if (argc >= 1) {
        napi_value workName;
        napi_create_string_utf8(env, "ClashEventCallback", NAPI_AUTO_LENGTH, &workName);
        napi_create_threadsafe_function(env, args[0], nullptr, workName, 0, 1, nullptr, nullptr, nullptr, CallJs, &tsfn);
    }
    return nullptr;
}

static napi_value StartVpn(napi_env env, napi_callback_info info) {
    size_t argc = 1;
    napi_value args[1] = {nullptr};
    napi_get_cb_info(env, info, &argc, args, nullptr, nullptr);

    if (argc >= 1) {
        int fd = -1;
        napi_get_value_int32(env, args[0], &fd);
        startVpnNative(fd);
    }
    return nullptr;
}

static napi_value StopVpn(napi_env env, napi_callback_info info) {
    stopVpnNative();
    return nullptr;
}

EXTERN_C_START
static napi_value Init(napi_env env, napi_value exports) {
    napi_property_descriptor desc[] = {
        {"startVpn", nullptr, StartVpn, nullptr, nullptr, nullptr, napi_default, nullptr},
        {"stopVpn", nullptr, StopVpn, nullptr, nullptr, nullptr, napi_default, nullptr},
        {"registerCallback", nullptr, RegisterCallback, nullptr, nullptr, nullptr, napi_default, nullptr}
    };
    napi_define_properties(env, exports, sizeof(desc) / sizeof(desc[0]), desc);
    return exports;
}
EXTERN_C_END

static napi_module clashModule = {
    .nm_version = 1,
    .nm_flags = 0,
    .nm_filename = nullptr,
    .nm_register_func = Init,
    .nm_modname = "libclash",
    .nm_priv = ((void*)0),
    .reserved = { 0 },
};

extern "C" __attribute__((constructor)) void RegisterClashModule(void) {
    napi_module_register(&clashModule);
}
