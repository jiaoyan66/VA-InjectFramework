package com.va.inject.config;

/**
 * 注入配置类
 * 配置需要注入的Dex和SO文件信息
 */
public class InjectConfig {

    // 是否启用注入
    private boolean enable = true;

    // Dex文件路径（可以是assets中的路径，也可以是绝对路径）
    private String dexPath;

    // Dex是否在assets中
    private boolean dexInAssets = true;

    // SO文件路径
    private String soPath;

    // SO是否在assets中
    private boolean soInAssets = true;

    // SO文件名（如libinject.so）
    private String soFileName;

    // 注入的目标包名（为空则所有应用都注入）
    private String targetPackage;

    // 是否在attachBaseContext阶段注入
    private boolean injectAtAttachBaseContext = true;

    // 是否在Application.onCreate之前注入
    private boolean injectBeforeOnCreate = true;

    // JNI_OnLoad是否需要调用（SO有JNI时设为true）
    private boolean needJniOnLoad = true;

    // JNI初始化的类名（SO中JNI_OnLoad要注册的类）
    private String jniClassName;

    // 是否处理linker命名空间（Android 7.0+）
    private boolean handleNamespace = true;

    // 32位SO路径
    private String soPath32;

    // 64位SO路径
    private String soPath64;

    private InjectConfig() {
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean isEnable() {
        return enable;
    }

    public String getDexPath() {
        return dexPath;
    }

    public boolean isDexInAssets() {
        return dexInAssets;
    }

    public String getSoPath() {
        return soPath;
    }

    public boolean isSoInAssets() {
        return soInAssets;
    }

    public String getSoFileName() {
        return soFileName;
    }

    public String getTargetPackage() {
        return targetPackage;
    }

    public boolean isInjectAtAttachBaseContext() {
        return injectAtAttachBaseContext;
    }

    public boolean isInjectBeforeOnCreate() {
        return injectBeforeOnCreate;
    }

    public boolean isNeedJniOnLoad() {
        return needJniOnLoad;
    }

    public String getJniClassName() {
        return jniClassName;
    }

    public boolean isHandleNamespace() {
        return handleNamespace;
    }

    public String getSoPath32() {
        return soPath32;
    }

    public String getSoPath64() {
        return soPath64;
    }

    /**
     * 构建器
     */
    public static class Builder {
        private final InjectConfig config;

        public Builder() {
            config = new InjectConfig();
        }

        public Builder enable(boolean enable) {
            config.enable = enable;
            return this;
        }

        public Builder dexPath(String path) {
            config.dexPath = path;
            return this;
        }

        public Builder dexInAssets(boolean inAssets) {
            config.dexInAssets = inAssets;
            return this;
        }

        public Builder soPath(String path) {
            config.soPath = path;
            return this;
        }

        public Builder soInAssets(boolean inAssets) {
            config.soInAssets = inAssets;
            return this;
        }

        public Builder soFileName(String fileName) {
            config.soFileName = fileName;
            return this;
        }

        public Builder targetPackage(String pkg) {
            config.targetPackage = pkg;
            return this;
        }

        public Builder injectAtAttachBaseContext(boolean inject) {
            config.injectAtAttachBaseContext = inject;
            return this;
        }

        public Builder injectBeforeOnCreate(boolean inject) {
            config.injectBeforeOnCreate = inject;
            return this;
        }

        public Builder needJniOnLoad(boolean need) {
            config.needJniOnLoad = need;
            return this;
        }

        public Builder jniClassName(String className) {
            config.jniClassName = className;
            return this;
        }

        public Builder handleNamespace(boolean handle) {
            config.handleNamespace = handle;
            return this;
        }

        public Builder soPath32(String path) {
            config.soPath32 = path;
            return this;
        }

        public Builder soPath64(String path) {
            config.soPath64 = path;
            return this;
        }

        public InjectConfig build() {
            return config;
        }
    }
}
