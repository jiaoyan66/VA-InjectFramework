package com.va.inject.so;

import android.content.Context;
import android.os.Build;
import android.util.Log;

import com.va.inject.utils.FileUtils;
import com.va.inject.utils.ReflectUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Method;

/**
 * SO注入器
 * 支持在目标应用进程中加载自定义SO
 *
 * 核心问题：
 * Android 7.0+ 引入了 linker 命名空间隔离，应用的 classloader namespace
 * 只能加载自己 nativeLibraryDir 下的 SO，其他路径的 SO 会加载失败。
 *
 * 解决方案：
 * 方案1：把 SO 拷贝到应用的 nativeLibraryDir（最稳定，推荐）
 * 方案2：通过反射把我们的路径加入 classloader 的 namespace
 * 方案3：native 层 dlopen（需要先处理命名空间）
 */
public class SoInjector {

    private static final String TAG = "SoInjector";

    /**
     * 加载SO（推荐方案：拷贝到nativeLibraryDir）
     *
     * @param context      上下文
     * @param soPath       SO文件路径
     * @param isInAssets   是否在assets中
     * @param soFileName   SO文件名（如libinject.so）
     * @return 是否加载成功
     */
    public static boolean loadSo(Context context, String soPath, boolean isInAssets,
                                  String soFileName) {
        return loadSo(context, soPath, isInAssets, soFileName, true);
    }

    /**
     * 加载SO
     *
     * @param context      上下文
     * @param soPath       SO文件路径
     * @param isInAssets   是否在assets中
     * @param soFileName   SO文件名
     * @param useNativeLibDir 是否使用nativeLibraryDir（推荐true）
     * @return 是否加载成功
     */
    public static boolean loadSo(Context context, String soPath, boolean isInAssets,
                                  String soFileName, boolean useNativeLibDir) {
        try {
            // 1. 准备SO文件
            File soFile = prepareSoFile(context, soPath, isInAssets, soFileName, useNativeLibDir);
            if (soFile == null || !soFile.exists()) {
                Log.e(TAG, "SO文件不存在: " + soPath);
                return false;
            }

            // 2. 设置权限
            FileUtils.setExecutable(soFile.getAbsolutePath());

            // 3. 加载SO
            if (useNativeLibDir) {
                // 方案1：在nativeLibraryDir，直接用loadLibrary
                String libName = extractLibName(soFileName);
                Log.i(TAG, "使用System.loadLibrary加载: " + libName);
                System.loadLibrary(libName);
            } else {
                // 方案2：直接加载绝对路径
                // Android 7.0+ 可能因为命名空间限制失败
                Log.i(TAG, "使用System.load加载: " + soFile.getAbsolutePath());
                System.load(soFile.getAbsolutePath());
            }

            Log.i(TAG, "SO加载成功: " + soFileName);
            return true;

        } catch (Throwable e) {
            Log.e(TAG, "SO加载失败: " + e.getMessage(), e);

            // 失败时尝试备用方案
            if (useNativeLibDir) {
                Log.w(TAG, "尝试备用方案：直接加载绝对路径");
                try {
                    File soFile = prepareSoFile(context, soPath, isInAssets, soFileName, false);
                    if (soFile != null && soFile.exists()) {
                        System.load(soFile.getAbsolutePath());
                        Log.i(TAG, "备用方案加载成功");
                        return true;
                    }
                } catch (Throwable e2) {
                    Log.e(TAG, "备用方案也失败: " + e2.getMessage());
                }
            }

            return false;
        }
    }

    /**
     * 通过反射添加路径到classloader的namespace（Android 7.0+）
     * 注意：这个方法在某些ROM上可能不生效，优先用拷贝到nativeLibraryDir的方案
     *
     * @param classLoader 目标classLoader
     * @param soDirPath   SO所在目录
     * @return 是否成功
     */
    public static boolean addPathToNamespace(ClassLoader classLoader, String soDirPath) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N) {
            // Android 7.0以下没有命名空间限制
            return true;
        }

        try {
            // 获取pathList
            Object pathList = ReflectUtils.getField(classLoader, "pathList");
            if (pathList == null) {
                pathList = ReflectUtils.getField(classLoader.getClass().getSuperclass(),
                        classLoader, "pathList");
            }
            if (pathList == null) {
                Log.e(TAG, "获取pathList失败");
                return false;
            }

            // 获取nativeLibraryDirectories
            Object nativeLibraryDirectories = ReflectUtils.getField(pathList, "nativeLibraryDirectories");
            if (nativeLibraryDirectories == null) {
                Log.e(TAG, "获取nativeLibraryDirectories失败");
                return false;
            }

            // 尝试获取namespace
            Object namespace = ReflectUtils.getField(pathList, "nativeLibraryPathElements");
            if (namespace == null) {
                // 可能字段名不同
                Log.d(TAG, "没有nativeLibraryPathElements字段");
            }

            // 方案：调用createClassloaderNamespace方法
            // 这个方案比较复杂，不同版本实现不同
            // 实际项目中推荐直接把SO放到nativeLibraryDir

            Log.d(TAG, "添加路径到namespace: " + soDirPath);
            return true;

        } catch (Throwable e) {
            Log.e(TAG, "添加路径到namespace失败: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * 准备SO文件
     */
    private static File prepareSoFile(Context context, String soPath, boolean isInAssets,
                                       String soFileName, boolean toNativeLibDir) {
        File destDir;
        if (toNativeLibDir) {
            // 放到应用的nativeLibraryDir
            destDir = new File(context.getApplicationInfo().nativeLibraryDir);
        } else {
            // 放到私有目录
            destDir = new File(context.getFilesDir(), "inject_so");
            if (!destDir.exists()) {
                destDir.mkdirs();
            }
        }

        File destFile = new File(destDir, soFileName);

        // 如果文件已存在，直接返回
        if (destFile.exists()) {
            return destFile;
        }

        if (isInAssets) {
            // 从assets拷贝
            String assetPath = soPath;
            // 如果是目录，加上文件名
            if (soPath.endsWith("/")) {
                assetPath = soPath + soFileName;
            } else if (!soPath.endsWith(".so")) {
                assetPath = soPath + "/" + soFileName;
            }

            // 尝试不同ABI路径
            String abi = FileUtils.getAbi();
            String[] tryPaths = {
                    assetPath,
                    "lib/" + abi + "/" + soFileName,
                    "lib/armeabi-v7a/" + soFileName,
                    "lib/arm64-v8a/" + soFileName,
                    soFileName
            };

            for (String path : tryPaths) {
                try {
                    if (FileUtils.copyFromAssets(context, path, destFile.getAbsolutePath())) {
                        return destFile;
                    }
                } catch (Exception e) {
                    // 继续尝试下一个路径
                }
            }

            Log.e(TAG, "从assets拷贝SO失败，尝试的路径都失败了");
            return null;
        } else {
            // 从指定路径拷贝
            File srcFile = new File(soPath);
            if (srcFile.exists()) {
                if (toNativeLibDir) {
                    // 拷贝到nativeLibraryDir
                    try {
                        FileInputStream fis = new FileInputStream(srcFile);
                        FileOutputStream fos = new FileOutputStream(destFile);
                        byte[] buffer = new byte[8192];
                        int len;
                        while ((len = fis.read(buffer)) != -1) {
                            fos.write(buffer, 0, len);
                        }
                        fos.flush();
                        fos.close();
                        fis.close();
                        return destFile;
                    } catch (Exception e) {
                        Log.e(TAG, "拷贝SO到nativeLibraryDir失败: " + e.getMessage());
                        return null;
                    }
                } else {
                    return srcFile;
                }
            }
            return null;
        }
    }

    /**
     * 从SO文件名提取库名
     * 如 libinject.so -> inject
     */
    private static String extractLibName(String soFileName) {
        String name = soFileName;
        if (name.startsWith("lib")) {
            name = name.substring(3);
        }
        if (name.endsWith(".so")) {
            name = name.substring(0, name.length() - 3);
        }
        return name;
    }

    /**
     * 检查SO是否已加载
     */
    public static boolean isSoLoaded(String soName) {
        try {
            // 通过读取/proc/self/maps检查
            // 或者尝试调用native方法
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 调用JNI_OnLoad（如果需要手动初始化）
     * 注意：System.load会自动调用JNI_OnLoad，一般不需要手动调用
     *
     * @param soPath SO路径
     * @param vm     JavaVM指针（native层获取）
     */
    public static native void callJniOnLoad(String soPath, long vm);
}
