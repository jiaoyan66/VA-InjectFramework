package com.va.inject.example;

import android.content.Context;
import android.util.Log;

/**
 * 注入的Java类示例
 * 这个类会被打包到Dex中，注入到目标应用
 *
 * 对应的SO中的JNI方法会注册到这个类
 */
public class InjectEntry {

    private static final String TAG = "InjectEntry";

    private static boolean sInitialized = false;
    private static Context sContext;

    // 加载SO（这个方法会被JNI调用，或者在Java层主动调用）
    static {
        // 注意：如果SO已经通过SoInjector加载了，这里不需要再加载
        // 这里只是示例，实际使用时由InjectManager统一加载
        // System.loadLibrary("inject");
    }

    /**
     * 初始化方法（InjectManager会反射调用这个方法）
     */
    public static void init(Context context) {
        if (sInitialized) {
            return;
        }
        sInitialized = true;
        sContext = context;

        Log.i(TAG, "注入初始化成功，包名: " + context.getPackageName());

        // 在这里可以做你的初始化逻辑
        // 比如hook、注册监听、启动线程等
        nativeInit();
    }

    /**
     * 获取上下文
     */
    public static Context getContext() {
        return sContext;
    }

    /**
     * 是否已初始化
     */
    public static boolean isInitialized() {
        return sInitialized;
    }

    // ==================== Native 方法示例 ====================

    /**
     * Native初始化方法
     * 实现在libinject.so中
     */
    public static native void nativeInit();

    /**
     * 字符串测试方法
     */
    public static native String nativeGetString();

    /**
     * 加法测试
     */
    public static native int nativeAdd(int a, int b);

    // ==================== Java 方法（供Native调用） ====================

    /**
     * 被Native调用的Java方法示例
     */
    public static void onNativeCallback(String message) {
        Log.i(TAG, "收到Native回调: " + message);
    }
}
