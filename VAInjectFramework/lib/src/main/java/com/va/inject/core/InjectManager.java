package com.va.inject.core;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import com.va.inject.config.InjectConfig;
import com.va.inject.dex.DexInjector;
import com.va.inject.so.SoInjector;

/**
 * 注入管理器
 * 统一管理Dex和SO的注入流程
 *
 * 使用方式：
 * 1. 在VA的bindApplication阶段调用 InjectManager.getInstance().inject(application, config)
 * 2. 先注入Dex，再注入SO（确保JNI能找到Java类）
 */
public class InjectManager {

    private static final String TAG = "InjectManager";

    private static InjectManager sInstance;

    private boolean mInjected = false;
    private InjectConfig mConfig;

    private InjectManager() {
    }

    public static InjectManager getInstance() {
        if (sInstance == null) {
            synchronized (InjectManager.class) {
                if (sInstance == null) {
                    sInstance = new InjectManager();
                }
            }
        }
        return sInstance;
    }

    /**
     * 执行注入（在Application.attachBaseContext之后调用）
     *
     * @param application 目标Application
     * @param config      注入配置
     * @return 是否注入成功
     */
    public boolean inject(Application application, InjectConfig config) {
        if (mInjected) {
            Log.d(TAG, "已注入，无需重复注入");
            return true;
        }

        if (config == null || !config.isEnable()) {
            Log.d(TAG, "注入未启用");
            return false;
        }

        mConfig = config;

        // 检查是否是目标包名
        String packageName = application.getPackageName();
        if (config.getTargetPackage() != null && !config.getTargetPackage().isEmpty()) {
            if (!config.getTargetPackage().equals(packageName)) {
                Log.d(TAG, "非目标应用，跳过注入: " + packageName);
                return false;
            }
        }

        Log.i(TAG, "开始注入，目标包名: " + packageName);

        try {
            // 1. 先注入Dex（确保SO的JNI能找到Java类）
            boolean dexSuccess = injectDex(application, config);
            if (!dexSuccess) {
                Log.e(TAG, "Dex注入失败，继续尝试SO注入");
            }

            // 2. 再注入SO
            boolean soSuccess = injectSo(application, config);
            if (!soSuccess) {
                Log.e(TAG, "SO注入失败");
                return false;
            }

            // 3. 调用JNI初始化（如果需要）
            if (config.isNeedJniOnLoad() && config.getJniClassName() != null) {
                invokeJniInit(application, config);
            }

            mInjected = true;
            Log.i(TAG, "注入完成");
            return true;

        } catch (Throwable e) {
            Log.e(TAG, "注入异常: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * 注入Dex
     */
    private boolean injectDex(Context context, InjectConfig config) {
        if (config.getDexPath() == null || config.getDexPath().isEmpty()) {
            Log.d(TAG, "未配置Dex路径，跳过Dex注入");
            return true;
        }

        Log.i(TAG, "开始注入Dex: " + config.getDexPath());
        boolean success = DexInjector.injectDex(
                context,
                config.getDexPath(),
                config.isDexInAssets(),
                context.getClassLoader()
        );

        if (success) {
            // 验证Dex注入是否成功
            if (config.getJniClassName() != null) {
                boolean loaded = DexInjector.isClassLoaded(
                        context.getClassLoader(),
                        config.getJniClassName()
                );
                Log.i(TAG, "Dex注入验证 - 类" + config.getJniClassName() +
                        (loaded ? "已加载" : "未找到"));
            }
        }

        return success;
    }

    /**
     * 注入SO
     */
    private boolean injectSo(Context context, InjectConfig config) {
        if (config.getSoFileName() == null || config.getSoFileName().isEmpty()) {
            Log.d(TAG, "未配置SO文件名，跳过SO注入");
            return true;
        }

        String soPath = config.getSoPath();
        if (soPath == null || soPath.isEmpty()) {
            soPath = "";
        }

        Log.i(TAG, "开始注入SO: " + config.getSoFileName());
        return SoInjector.loadSo(
                context,
                soPath,
                config.isSoInAssets(),
                config.getSoFileName()
        );
    }

    /**
     * 调用JNI初始化
     * 通过反射调用注入的Java类的初始化方法
     */
    private void invokeJniInit(Context context, InjectConfig config) {
        try {
            String className = config.getJniClassName();
            Log.i(TAG, "调用JNI初始化: " + className);

            Class<?> clazz = context.getClassLoader().loadClass(className);
            // 尝试调用init方法
            try {
                java.lang.reflect.Method initMethod = clazz.getMethod("init", Context.class);
                initMethod.invoke(null, context);
                Log.i(TAG, "JNI初始化方法调用成功");
            } catch (NoSuchMethodException e) {
                Log.d(TAG, "没有找到init(Context)方法，尝试静态初始化");
                // 类加载时静态代码块会自动执行，JNI_OnLoad也会在SO加载时调用
                // 这里只是触发类加载
                clazz.newInstance();
            }
        } catch (Throwable e) {
            Log.e(TAG, "调用JNI初始化失败: " + e.getMessage(), e);
        }
    }

    /**
     * 是否已注入
     */
    public boolean isInjected() {
        return mInjected;
    }

    /**
     * 获取配置
     */
    public InjectConfig getConfig() {
        return mConfig;
    }

    /**
     * 重置（慎用，可能导致崩溃）
     */
    public void reset() {
        mInjected = false;
        mConfig = null;
    }
}
