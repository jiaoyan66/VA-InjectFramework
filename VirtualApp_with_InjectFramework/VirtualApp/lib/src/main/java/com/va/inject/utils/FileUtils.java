package com.va.inject.utils;

import android.content.Context;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * 文件工具类
 */
public class FileUtils {

    private static final String TAG = "FileUtils";

    /**
     * 从assets拷贝文件
     */
    public static boolean copyFromAssets(Context context, String assetPath, String destPath) {
        InputStream is = null;
        FileOutputStream fos = null;
        try {
            is = context.getAssets().open(assetPath);
            File destFile = new File(destPath);
            if (!destFile.getParentFile().exists()) {
                destFile.getParentFile().mkdirs();
            }
            fos = new FileOutputStream(destFile);
            byte[] buffer = new byte[8192];
            int len;
            while ((len = is.read(buffer)) != -1) {
                fos.write(buffer, 0, len);
            }
            fos.flush();
            return true;
        } catch (IOException e) {
            Log.e(TAG, "从assets拷贝文件失败: " + assetPath + " -> " + destPath, e);
            return false;
        } finally {
            try {
                if (is != null) is.close();
                if (fos != null) fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 检查文件是否存在
     */
    public static boolean fileExists(String path) {
        if (path == null) return false;
        return new File(path).exists();
    }

    /**
     * 设置文件权限（可读可执行）
     */
    public static void setExecutable(String path) {
        try {
            File file = new File(path);
            file.setReadable(true, false);
            file.setExecutable(true, false);
        } catch (Exception e) {
            Log.e(TAG, "设置文件权限失败: " + path, e);
        }
    }

    /**
     * 获取设备ABI
     */
    public static String getAbi() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            String[] abis = android.os.Build.SUPPORTED_ABIS;
            if (abis != null && abis.length > 0) {
                return abis[0];
            }
        }
        return android.os.Build.CPU_ABI;
    }

    /**
     * 判断是否是64位设备
     */
    public static boolean is64Bit() {
        String abi = getAbi();
        return abi.contains("arm64") || abi.contains("x86_64");
    }
}
