/*
 * 注入SO的JNI示例代码
 * 文件名: inject.cpp
 *
 * 编译命令（NDK）：
 * ndk-build NDK_PROJECT_PATH=. APP_BUILD_SCRIPT=./Android.mk
 *
 * 或者用CMake
 */

#include <jni.h>
#include <string>
#include <android/log.h>

#define LOG_TAG "InjectNative"
#define LOGD(...) __android_log_print(ANDROID_LOG_DEBUG, LOG_TAG, __VA_ARGS__)
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

// Java类的完整路径
#define JAVA_CLASS "com/va/inject/example/InjectEntry"

// 全局的JavaVM指针
static JavaVM* g_jvm = NULL;
static jobject g_classLoader = NULL;

// ==================== JNI 方法实现 ====================

extern "C" JNIEXPORT void JNICALL
Java_com_va_inject_example_InjectEntry_nativeInit(JNIEnv *env, jclass clazz) {
    LOGI("nativeInit 被调用");

    // 在这里做你的Native初始化
    // 比如hook、inline hook、plt hook等

    // 示例：调用Java方法
    jmethodID callbackMethod = env->GetStaticMethodID(clazz, "onNativeCallback",
                                                       "(Ljava/lang/String;)V");
    if (callbackMethod != NULL) {
        jstring message = env->NewStringUTF("Hello from Native!");
        env->CallStaticVoidMethod(clazz, callbackMethod, message);
        env->DeleteLocalRef(message);
    }
}

extern "C" JNIEXPORT jstring JNICALL
Java_com_va_inject_example_InjectEntry_nativeGetString(JNIEnv *env, jclass clazz) {
    std::string hello = "Hello from inject SO!";
    return env->NewStringUTF(hello.c_str());
}

extern "C" JNIEXPORT jint JNICALL
Java_com_va_inject_example_InjectEntry_nativeAdd(JNIEnv *env, jclass clazz,
                                                   jint a, jint b) {
    return a + b;
}

// ==================== JNI_OnLoad ====================

/**
 * JNI_OnLoad 会在SO被加载时自动调用
 * 在这里注册JNI方法
 */
JNIEXPORT jint JNICALL JNI_OnLoad(JavaVM* vm, void* reserved) {
    LOGI("JNI_OnLoad 被调用");

    g_jvm = vm;
    JNIEnv* env = NULL;

    if (vm->GetEnv(reinterpret_cast<void**>(&env), JNI_VERSION_1_6) != JNI_OK) {
        LOGE("获取JNIEnv失败");
        return JNI_ERR;
    }

    // 查找Java类
    jclass clazz = env->FindClass(JAVA_CLASS);
    if (clazz == NULL) {
        LOGE("找不到Java类: %s", JAVA_CLASS);
        // 注意：如果Dex还没注入，这里会找不到类
        // 所以要确保Dex先注入，SO后加载
        return JNI_ERR;
    }

    // 注册JNI方法
    JNINativeMethod methods[] = {
        {"nativeInit",     "()V",                   (void*)Java_com_va_inject_example_InjectEntry_nativeInit},
        {"nativeGetString","()Ljava/lang/String;",  (void*)Java_com_va_inject_example_InjectEntry_nativeGetString},
        {"nativeAdd",      "(II)I",                 (void*)Java_com_va_inject_example_InjectEntry_nativeAdd},
    };

    jint result = env->RegisterNatives(clazz, methods, sizeof(methods) / sizeof(methods[0]));
    if (result != JNI_OK) {
        LOGE("注册JNI方法失败");
        return JNI_ERR;
    }

    LOGI("JNI方法注册成功");
    return JNI_VERSION_1_6;
}

/**
 * JNI_OnUnload 会在SO被卸载时调用
 */
JNIEXPORT void JNICALL JNI_OnUnload(JavaVM* vm, void* reserved) {
    LOGI("JNI_OnUnload 被调用");
    g_jvm = NULL;
}
