#include "napi/native_api.h"
#include "libclash_core.h"
#include <hilog/log.h>
#include <cstdlib>
#include <string>

#define CLASH_LOG_TAG "ClashNapi"
#define CLASH_LOG_DOMAIN 0x0000

// The kernel itself is libclash_core.a, a Go c-archive built from mihomo by
// core_go/build.ps1 and linked into this library. This bridge is intentionally
// thin: it converts the JavaScript arguments, calls the exported Go entry points
// and reports failures verbatim so the UI can show the real reason instead of a
// silent success.

static std::string ReadString(napi_env env, napi_value value) {
    size_t length = 0;
    if (napi_get_value_string_utf8(env, value, nullptr, 0, &length) != napi_ok) {
        return std::string();
    }
    std::string buffer(length, '\0');
    size_t written = 0;
    if (napi_get_value_string_utf8(env, value, &buffer[0], length + 1, &written) != napi_ok) {
        return std::string();
    }
    buffer.resize(written);
    return buffer;
}

static napi_value StartCore(napi_env env, napi_callback_info info) {
    size_t argc = 6;
    napi_value args[6] = {nullptr};
    napi_get_cb_info(env, info, &argc, args, nullptr, nullptr);

    int32_t result = -1;
    if (argc >= 6) {
        std::string configPath = ReadString(env, args[0]);
        std::string profileId = ReadString(env, args[1]);
        int32_t apiPort = 0;
        napi_get_value_int32(env, args[2], &apiPort);
        std::string secret = ReadString(env, args[3]);
        int32_t tunFd = -1;
        napi_get_value_int32(env, args[4], &tunFd);
        int32_t diagnostics = 0;
        napi_get_value_int32(env, args[5], &diagnostics);

        OH_LOG_Print(LOG_APP, LOG_INFO, CLASH_LOG_DOMAIN, CLASH_LOG_TAG,
                     "Starting core: profile=%{public}s port=%{public}d fd=%{public}d diagnostics=%{public}d",
                     profileId.c_str(), apiPort, tunFd, diagnostics);
        result = ClashStartCore(const_cast<char*>(configPath.c_str()),
                                const_cast<char*>(profileId.c_str()),
                                apiPort,
                                const_cast<char*>(secret.c_str()),
                                tunFd,
                                diagnostics);
        if (result != 0) {
            char* reason = ClashLastError();
            OH_LOG_Print(LOG_APP, LOG_ERROR, CLASH_LOG_DOMAIN, CLASH_LOG_TAG,
                         "Core start failed (%{public}d): %{public}s", result,
                         reason == nullptr ? "unknown" : reason);
            if (reason != nullptr) {
                free(reason);
            }
        }
    }

    napi_value code;
    napi_create_int32(env, result, &code);
    return code;
}

static napi_value StopCore(napi_env env, napi_callback_info /*info*/) {
    int32_t result = ClashStopCore();
    napi_value code;
    napi_create_int32(env, result, &code);
    return code;
}

static napi_value IsCoreRunning(napi_env env, napi_callback_info /*info*/) {
    int32_t running_code = ClashIsRunning();
    napi_value running;
    napi_get_boolean(env, running_code == 1, &running);
    return running;
}

static napi_value LastError(napi_env env, napi_callback_info /*info*/) {
    char* reason = ClashLastError();
    napi_value message;
    napi_create_string_utf8(env, reason == nullptr ? "" : reason, NAPI_AUTO_LENGTH, &message);
    if (reason != nullptr) {
        free(reason);
    }
    return message;
}

EXTERN_C_START
static napi_value Init(napi_env env, napi_value exports) {
    napi_property_descriptor desc[] = {
        {"startCore", nullptr, StartCore, nullptr, nullptr, nullptr, napi_default, nullptr},
        {"stopCore", nullptr, StopCore, nullptr, nullptr, nullptr, napi_default, nullptr},
        {"isCoreRunning", nullptr, IsCoreRunning, nullptr, nullptr, nullptr, napi_default, nullptr},
        {"lastError", nullptr, LastError, nullptr, nullptr, nullptr, napi_default, nullptr}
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

