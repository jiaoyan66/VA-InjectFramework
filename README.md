# VA Inject Framework - 编译产物与源码

VirtualApp 集成注入框架项目，包含两个部分：

## 📦 目录结构

```
.
├── VirtualApp_with_InjectFramework/   # 集成好的 VA 源码（已集入注入框架）
├── VAInjectFramework/                  # 独立注入框架源码
└── releases/                            # 编译好的产物
    ├── VirtualApp-inject-debug.apk      # 集成注入框架的 VA APK
    ├── libinject-armeabi-v7a/
    │   └── libinject.so                 # 32位 ARM 注入 SO
    └── libinject-arm64-v8a/
        └── libinject.so                 # 64位 ARM64 注入 SO
```

## 🚀 快速使用

1. 安装 `releases/VirtualApp-inject-debug.apk`
2. 把你的 dex 和 so 放到 `app/src/main/assets/` 目录
3. 修改 `VClientImpl.java` 里的配置（文件名、类名）
4. 启动目标应用看日志验证注入是否生效

## 🔨 重新编译

### 集成版 VA
```bash
cd VirtualApp_with_InjectFramework/VirtualApp
export ANDROID_HOME=/opt/android-sdk
gradle :app:assembleDebug
```

### 独立注入框架 SO
```bash
cd VAInjectFramework/lib/src/main/jni
ndk-build NDK_PROJECT_PATH=. APP_BUILD_SCRIPT=./Android.mk NDK_APPLICATION_MK=./Application.mk
```
