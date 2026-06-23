# VA Inject Framework - VirtualApp 注入框架

基于 VirtualApp 的安卓免 root 注入框架，支持在目标应用进程中注入自定义 dex 和 so 库。

## 功能特性

- ✅ **Dex 注入**：动态注入 Dex 到目标应用 ClassLoader
- ✅ **SO 注入**：支持加载自定义 SO，自动处理 linker 命名空间
- ✅ **JNI 互调**：Java 层和 Native 层可正常互相调用
- ✅ **64 位兼容**：支持 arm64-v8a 和 armeabi-v7a
- ✅ **时机可控**：支持在 attachBaseContext 阶段完成注入
- ✅ **灵活配置**：支持目标包名过滤、多种注入配置

## 项目结构

```
VAInjectFramework/
├── lib/                          # 注入框架核心库
│   └── src/main/
│       ├── java/com/va/inject/
│       │   ├── core/
│       │   │   └── InjectManager.java       # 注入管理器（入口）
│       │   ├── config/
│       │   │   └── InjectConfig.java        # 注入配置
│       │   ├── dex/
│       │   │   └── DexInjector.java         # Dex注入器
│       │   ├── so/
│       │   │   └── SoInjector.java          # SO注入器
│       │   └── utils/
│       │       ├── FileUtils.java           # 文件工具
│       │       └── ReflectUtils.java        # 反射工具
│       └── jni/
│           ├── inject.cpp                   # JNI示例代码
│           ├── Android.mk                   # NDK编译脚本
│           └── Application.mk               # NDK配置
├── example/                      # 注入代码示例
│   └── src/main/java/com/va/inject/example/
│       └── InjectEntry.java                 # 注入的Java类示例
└── docs/
    └── VA集成指南.md             # VA源码集成详细指南
```

## 快速开始

### 1. 集成到 VirtualApp

将 `lib/src/main/java/com/va/inject/` 复制到 VA 的 lib 模块中。

### 2. 修改 VClientImpl.java

在 `bindApplicationNoCheck` 方法中，Application 创建之后添加注入代码：

```java
import com.va.inject.core.InjectManager;
import com.va.inject.config.InjectConfig;

// ...

// 在 LoadedApk.makeApplication.call() 之后添加
try {
    InjectConfig config = InjectConfig.newBuilder()
            .enable(true)
            .dexPath("inject.dex")
            .dexInAssets(true)
            .soFileName("libinject.so")
            .soInAssets(true)
            .needJniOnLoad(true)
            .jniClassName("com.va.inject.example.InjectEntry")
            .build();

    InjectManager.getInstance().inject(mInitialApplication, config);
} catch (Throwable e) {
    Log.e(TAG, "注入异常", e);
}
```

### 3. 放置注入文件

把编译好的 Dex 和 SO 放到 assets 目录：

```
app/src/main/assets/
    ├── inject.dex
    ├── armeabi-v7a/
    │   └── libinject.so
    └── arm64-v8a/
        └── libinject.so
```

### 4. 编译运行

编译 VA 项目，启动目标应用，查看日志验证注入是否成功。

## 核心原理

### Dex 注入原理

Android 的 ClassLoader 内部有一个 `DexPathList`，其中包含 `dexElements` 数组。
通过反射把我们的 dex 插入到数组最前面，让目标应用优先加载我们的类。

### SO 注入原理

Android 7.0+ 引入了 linker 命名空间隔离，应用只能加载自己 `nativeLibraryDir` 下的 SO。

本框架采用**拷贝到 nativeLibraryDir** 的方案，兼容性最好。

### 注入顺序

**Dex 注入 → SO 加载 → JNI 初始化**

为什么要这个顺序？
因为 SO 的 `JNI_OnLoad` 中会调用 `FindClass()` 查找 Java 类，
如果 Dex 还没注入，就会找不到类，导致 JNI 注册失败。

## 配置说明

### InjectConfig 配置项

| 配置项 | 类型 | 说明 | 默认值 |
|--------|------|------|--------|
| enable | boolean | 是否启用注入 | true |
| dexPath | String | Dex文件路径 | null |
| dexInAssets | boolean | Dex是否在assets中 | true |
| soPath | String | SO文件路径 | null |
| soInAssets | boolean | SO是否在assets中 | true |
| soFileName | String | SO文件名 | null |
| targetPackage | String | 目标包名（空则全部注入） | null |
| needJniOnLoad | boolean | 是否需要JNI初始化 | true |
| jniClassName | String | JNI类名 | null |
| handleNamespace | boolean | 是否处理命名空间 | true |

### 使用示例

```java
InjectConfig config = InjectConfig.newBuilder()
        .enable(true)
        .dexPath("mycode.dex")
        .dexInAssets(true)
        .soFileName("libmylib.so")
        .soInAssets(true)
        .targetPackage("com.tencent.mm")  // 只注入微信
        .needJniOnLoad(true)
        .jniClassName("com.example.MyEntry")
        .build();

InjectManager.getInstance().inject(application, config);
```

## 兼容性

| Android 版本 | 状态 | 说明 |
|-------------|------|------|
| Android 8.0 | ✅ | 完全支持 |
| Android 9.0 | ✅ | 完全支持 |
| Android 10 | ✅ | 完全支持 |
| Android 11 | ✅ | 完全支持 |
| Android 12 | ✅ | 完全支持 |
| Android 13 | ✅ | 完全支持 |

| 架构 | 状态 |
|------|------|
| armeabi-v7a (32位) | ✅ |
| arm64-v8a (64位) | ✅ |

## 常见问题

### Q: SO 加载失败，报 dlopen failed?

A: Android 7.0+ 有命名空间限制，确保 SO 拷贝到了 nativeLibraryDir。
本框架默认就是这么做的，如果还是失败，检查文件权限和路径。

### Q: Dex 注入了，但类加载不到？

A: 检查以下几点：
1. Dex 是否正确编译（用 dx 或 d8）
2. 类名是否正确（完整包名）
3. 注入时机是否正确（ClassLoader 创建之后）

### Q: 加固应用注入失败？

A: 加固应用的 Dex 会被加密，需要等壳解密完再注入。
可以在 Application.onCreate 之后再注入，或者 hook 壳的解密方法。

### Q: 多进程会重复注入吗？

A: InjectManager 有 `mInjected` 标记，同一进程不会重复注入。
但每个进程都会执行一次注入，这是正常的。

## 日志调试

过滤日志：

```bash
adb logcat | grep -E "InjectManager|DexInjector|SoInjector|InjectNative"
```

成功日志示例：

```
I/InjectManager: 开始注入，目标包名: com.xxx.xxx
I/DexInjector: Dex注入成功: inject.dex
I/SoInjector: 使用System.loadLibrary加载: inject
I/InjectNative: JNI_OnLoad 被调用
I/InjectNative: JNI方法注册成功
I/InjectEntry: 注入初始化成功
I/InjectManager: 注入完成
```

## 编译说明

### 编译 Dex

```bash
# 编译Java
javac -cp android.jar com/va/inject/example/InjectEntry.java

# 打包成dex
d8 --output . com/va/inject/example/InjectEntry.class
```

### 编译 SO

```bash
cd lib/src/main/jni
ndk-build NDK_PROJECT_PATH=. APP_BUILD_SCRIPT=./Android.mk
```

## 注意事项

1. **崩溃保护**：注入代码要用 try-catch 保护，失败不要影响应用正常启动
2. **主线程**：注入过程在主线程，不要做耗时操作
3. **权限**：确保应用有文件读写权限
4. **SO依赖**：如果 SO 依赖其他库，要确保依赖库也能被加载
5. **加固适配**：加固应用可能需要特殊处理

## 相关文档

- [VA 集成指南](docs/VA集成指南.md) - 详细的 VA 源码修改步骤

## License

仅供学习研究使用，请勿用于非法用途。
