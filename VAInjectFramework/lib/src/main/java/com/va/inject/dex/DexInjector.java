package com.va.inject.dex;

import android.content.Context;
import android.util.Log;

import com.va.inject.utils.FileUtils;
import com.va.inject.utils.ReflectUtils;

import java.io.File;
import java.lang.reflect.Array;

import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;

/**
 * Dex注入器
 * 将自定义Dex注入到目标应用的ClassLoader中
 *
 * 原理：
 * Android的ClassLoader（PathClassLoader/DexClassLoader）内部有一个DexPathList，
 * DexPathList中有一个dexElements数组，每个元素对应一个dex文件。
 * 我们通过反射把我们的dex插入到这个数组的最前面，就能让目标应用加载我们的类。
 */
public class DexInjector {

    private static final String TAG = "DexInjector";

    /**
     * 将Dex注入到目标ClassLoader
     *
     * @param context      上下文
     * @param dexPath      Dex文件路径（可以是assets路径或绝对路径）
     * @param isInAssets   是否在assets中
     * @param targetClassLoader 目标ClassLoader
     * @return 是否注入成功
     */
    public static boolean injectDex(Context context, String dexPath, boolean isInAssets,
                                     ClassLoader targetClassLoader) {
        try {
            // 1. 准备Dex文件
            File dexFile = prepareDexFile(context, dexPath, isInAssets);
            if (dexFile == null || !dexFile.exists()) {
                Log.e(TAG, "Dex文件不存在: " + dexPath);
                return false;
            }

            // 2. 创建优化目录
            File optDir = new File(context.getFilesDir(), "dex_opt");
            if (!optDir.exists()) {
                optDir.mkdirs();
            }

            // 3. 创建临时DexClassLoader加载我们的dex
            DexClassLoader tempClassLoader = new DexClassLoader(
                    dexFile.getAbsolutePath(),
                    optDir.getAbsolutePath(),
                    null,
                    targetClassLoader
            );

            // 4. 获取我们的dexElements
            Object ourDexElements = getDexElements(tempClassLoader);
            if (ourDexElements == null) {
                Log.e(TAG, "获取ourDexElements失败");
                return false;
            }

            // 5. 获取目标ClassLoader的dexElements
            Object targetDexElements = getDexElements(targetClassLoader);
            if (targetDexElements == null) {
                Log.e(TAG, "获取targetDexElements失败");
                return false;
            }

            // 6. 合并数组（把我们的dex放在前面，优先加载）
            Object combinedArray = combineArray(ourDexElements, targetDexElements);

            // 7. 把合并后的数组设置回目标ClassLoader
            setDexElements(targetClassLoader, combinedArray);

            Log.i(TAG, "Dex注入成功: " + dexPath);
            return true;

        } catch (Throwable e) {
            Log.e(TAG, "Dex注入失败: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * 准备Dex文件
     */
    private static File prepareDexFile(Context context, String dexPath, boolean isInAssets) {
        if (isInAssets) {
            // 从assets拷贝到私有目录
            File destFile = new File(context.getFilesDir(), "inject_dex/" + new File(dexPath).getName());
            if (!destFile.getParentFile().exists()) {
                destFile.getParentFile().mkdirs();
            }
            if (FileUtils.copyFromAssets(context, dexPath, destFile.getAbsolutePath())) {
                return destFile;
            }
            return null;
        } else {
            return new File(dexPath);
        }
    }

    /**
     * 获取ClassLoader的dexElements
     */
    private static Object getDexElements(ClassLoader classLoader) {
        try {
            // 获取pathList字段
            Object pathList = ReflectUtils.getField(classLoader, "pathList");
            if (pathList == null) {
                // 尝试BaseDexClassLoader的pathList
                pathList = ReflectUtils.getField(classLoader.getClass().getSuperclass(), classLoader, "pathList");
            }
            if (pathList == null) {
                Log.e(TAG, "获取pathList失败");
                return null;
            }

            // 获取dexElements字段
            return ReflectUtils.getField(pathList, "dexElements");
        } catch (Throwable e) {
            Log.e(TAG, "获取dexElements失败: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * 设置ClassLoader的dexElements
     */
    private static void setDexElements(ClassLoader classLoader, Object dexElements) {
        try {
            Object pathList = ReflectUtils.getField(classLoader, "pathList");
            if (pathList == null) {
                pathList = ReflectUtils.getField(classLoader.getClass().getSuperclass(), classLoader, "pathList");
            }
            ReflectUtils.setField(pathList, "dexElements", dexElements);
        } catch (Throwable e) {
            Log.e(TAG, "设置dexElements失败: " + e.getMessage(), e);
        }
    }

    /**
     * 合并两个数组（前 + 后）
     */
    private static Object combineArray(Object firstArray, Object secondArray) {
        int firstLength = Array.getLength(firstArray);
        int secondLength = Array.getLength(secondArray);
        int totalLength = firstLength + secondLength;

        Object newArray = Array.newInstance(
                firstArray.getClass().getComponentType(),
                totalLength
        );

        // 拷贝第一个数组
        for (int i = 0; i < firstLength; i++) {
            Array.set(newArray, i, Array.get(firstArray, i));
        }

        // 拷贝第二个数组
        for (int i = 0; i < secondLength; i++) {
            Array.set(newArray, firstLength + i, Array.get(secondArray, i));
        }

        return newArray;
    }

    /**
     * 检查类是否已加载（用于验证注入是否成功）
     */
    public static boolean isClassLoaded(ClassLoader classLoader, String className) {
        try {
            classLoader.loadClass(className);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
}
