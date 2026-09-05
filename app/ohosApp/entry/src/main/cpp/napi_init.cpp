/*
 * AI Baby Kuikly NAPI 入口。
 * 职责：注册图片/颜色/日志适配器，并把 Kotlin 侧 initKuikly 暴露给 ArkTS。
 */
#include <hilog/log.h>
#include <multimedia/image_framework/image/image_source_native.h>
#include <multimedia/image_framework/image/pixelmap_native.h>
#include <rawfile/raw_file_manager.h>
#include <Kuikly/Kuikly.h>
#include <cstring>
#include <string>
#include <string_view>
#include "napi/native_api.h"
#include "libshared_api.h"

static NativeResourceManager *g_resource_manager = nullptr;

static napi_value SetResourceManager(napi_env env, napi_callback_info info) {
    if (g_resource_manager) {
        return nullptr;
    }
    size_t argc = 1;
    napi_value args[1] = {nullptr};
    napi_get_cb_info(env, info, &argc, args, nullptr, nullptr);
    g_resource_manager = OH_ResourceManager_InitNativeResourceManager(env, args[0]);
    return nullptr;
}

static bool isEqual2(const char *str1, const char *str2) {
    if ((str1 == NULL && str2) || (str1 && str2 == NULL) || (str1 == NULL && str2 == NULL)) {
        return false;
    }
    return std::strcmp(str1, str2) == 0;
}

static char *MyFontAdapter(const char *fontFamily, char **fontBuffer, size_t *len,
                           KRFontDataDeallocator *deallocator) {
    // 业务暂未内嵌自定义字体，交回 SDK 默认逻辑
    return nullptr;
}

int32_t MyImageAdapterV3(const void *context,
                         const char *src,
                         KRAnyData imageParams,
                         KRSetImageCallback callback) {
    // http(s) 图片交回 SDK 内部网络加载；rawfile 内置资源在此解码。
    // 与 Android/iOS 端行为保持一致（当前业务无图片资源，此处仅保留扩展位）。
    if (src == nullptr || g_resource_manager == nullptr) {
        return 0;
    }
    std::string_view src_view(src);
    if (src_view.rfind("http://", 0) == 0 || src_view.rfind("https://", 0) == 0) {
        return 0;
    }
    // 去掉可能存在的路径前缀，按 rawfile 文件名解析
    std::string name(src_view);
    const std::string prefix = "rawfile:";
    if (src_view.rfind(prefix, 0) == 0) {
        name = name.substr(prefix.size());
    }
    if (RawFile *raw_file = OH_ResourceManager_OpenRawFile(g_resource_manager, name.c_str())) {
        RawFileDescriptor descriptor;
        if (OH_ResourceManager_GetRawFileDescriptor(raw_file, descriptor)) {
            OH_ImageSourceNative *image_source = nullptr;
            Image_ErrorCode errCode = OH_ImageSourceNative_CreateFromRawFile(&descriptor, &image_source);
            if (image_source) {
                OH_DecodingOptions *ops = nullptr;
                OH_DecodingOptions_Create(&ops);
                OH_PixelmapNative *resPixMap = nullptr;
                errCode = OH_ImageSourceNative_CreatePixelmap(image_source, ops, &resPixMap);
                OH_DecodingOptions_Release(ops);
                if (errCode == IMAGE_SUCCESS && resPixMap) {
                    ArkUI_DrawableDescriptor *imageDescriptor =
                        OH_ArkUI_DrawableDescriptor_CreateFromPixelMap(resPixMap);
                    callback(context, src, imageDescriptor, nullptr);
                    OH_ArkUI_DrawableDescriptor_Dispose(imageDescriptor);
                    OH_PixelmapNative_Release(resPixMap);
                    OH_ImageSourceNative_Release(image_source);
                    OH_ResourceManager_ReleaseRawFileDescriptor(descriptor);
                    return 1;
                }
                if (resPixMap) {
                    OH_PixelmapNative_Release(resPixMap);
                }
                OH_ImageSourceNative_Release(image_source);
            }
            OH_ResourceManager_ReleaseRawFileDescriptor(descriptor);
        }
        OH_ResourceManager_CloseRawFile(raw_file);
    }
    return 0;
}

static void MyLogAdapter(int logLevel, const char *tag, const char *message) {
    static int MyDomain = 0x1234;
    OH_LOG_Print(LOG_APP, LOG_INFO, MyDomain, tag != nullptr ? tag : "Kuikly", "%{public}s",
                 message != nullptr ? message : "");
}

static int64_t MyColorAdapter(const char *str) {
    // 返回 -1 让 kuikly 自动转换颜色字符串（默认十六进制规则已覆盖业务用法）
    return -1;
}

static int adapterRegistered = false;
static napi_value InitKuikly(napi_env env, napi_callback_info info) {
    if (!adapterRegistered) {
        KRRegisterColorAdapter(MyColorAdapter);
        KRRegisterLogAdapter(MyLogAdapter);
        KRRegisterFontAdapter(MyFontAdapter, "");
        KRRegisterImageAdapterV3(MyImageAdapterV3);
        adapterRegistered = true;
    }

    auto api = libshared_symbols();
    int handler = api->kotlin.root.initKuikly();
    napi_value result;
    napi_create_int32(env, handler, &result);
    return result;
}

EXTERN_C_START
static napi_value Init(napi_env env, napi_value exports) {
    napi_property_descriptor desc[] = {
        {"initKuikly", nullptr, InitKuikly, nullptr, nullptr, nullptr, napi_default, nullptr},
        {"setResourceManager", nullptr, SetResourceManager, nullptr, nullptr, nullptr, napi_default, nullptr},
    };
    napi_define_properties(env, exports, sizeof(desc) / sizeof(desc[0]), desc);
    return exports;
}
EXTERN_C_END

static napi_module entry_module = {
    .nm_version = 1,
    .nm_flags = 0,
    .nm_filename = nullptr,
    .nm_register_func = Init,
    .nm_modname = "kuikly_entry",
    .nm_priv = static_cast<void *>(0),
    .reserved = {0},
};

extern "C" __attribute__((constructor)) void RegisterKuikly_EntryModule(void) {
    napi_module_register(&entry_module);
}
