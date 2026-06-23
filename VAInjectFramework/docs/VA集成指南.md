# VA 注入框架集成指南

## 一、核心注入点分析

### 1.1 目标应用启动流程（VA内部）

```
VClientImpl.bindApplication()
    ↓
bindApplicationNoCheck()
    ├─ NativeEngine.launchEngine()        // Native引擎启动
    ├─ NativeEngine.startDexOverride()    // Dex覆盖
    ├─ createPackageContext()             // 创建包上下文（ClassLoader创建）
    ├─ ... 各种环境修复
    ├─ LoadedApk.makeApplication.call()   // ⭐ 创建Application（attachBaseContext已调用）
    ├─ ContextFixer.fixContext()          // 修复Context
    ├─ ... 安装ContentProvider
    ├─ beforeApplicationCreate()          // 回调
    ├─ mInstrumentation.callApplicationOnCreate()  // ⭐ 调用Application.onCreate()
    └─ afterApplicationCreate()           // 回调
```

### 1.2 最佳注入时机

**推荐位置：`LoadedApk.makeApplication.call()` 之后，`callApplicationOnCreate()` 之前**

原因：
- ✅ Application 已创建，attachBaseContext 已调用
- ✅ ClassLoader 已就绪，可以注入 Dex
- ✅ 目标应用的代码还没开始执行（onCreate 还没调用）
- ✅ 有完整的 Context 可以用

---

## 二、具体修改步骤

### 2.1 第一步：把注入框架代码加入VA项目

将 `lib/src/main/java/com/va/inject/` 整个目录复制到 VA 的 lib 模块中：

```
VirtualApp/lib/src/main/java/com/va/inject/
    ├── core/
    │   └── InjectManager.java
    ├── config/
    │   └── InjectConfig.java
    ├── dex/
    │   └── DexInjector.java
    ├── so/
    │   └── SoInjector.java
    └── utils/
        ├── FileUtils.java
        └── ReflectUtils.java
```

### 2.2 第二步：修改 VClientImpl.java

**文件路径：** `VirtualApp/lib/src/main/java/com/lody/virtual/client/VClientImpl.java`

**修改位置：** 在 `bindApplicationNoCheck` 方法中，找到这行代码：

```java
mInitialApplication = LoadedApk.makeApplication.call(data.info, false, null);
mirror.android.app.ActivityThread.mInitialApplication.set(mainThread, mInitialApplication);
ContextFixer.fixContext(mInitialApplication);
```

**在这之后，`if (data.providers != null)` 之前，添加注入代码：**

```java
// ==================== 注入代码开始 ====================
try {
    // 配置注入参数
    InjectConfig config = InjectConfig.newBuilder()
            .enable(true)
            // Dex配置（把你的dex放到assets中）
            .dexPath("inject.dex")
            .dexInAssets(true)
            // SO配置
            .soFileName("libinject.so")
            .soInAssets(true)
            // JNI配置
            .needJniOnLoad(true)
            .jniClassName("com.va.inject.example.InjectEntry")
            // 目标包名（为空则所有应用都注入）
            .targetPackage("")  // 如: com.tencent.mm
            .build();

    // 执行注入
    boolean injectSuccess = InjectManager.getInstance().inject(mInitialApplication, config);
    Log.i(TAG, "注入结果: " + injectSuccess);
} catch (Throwable e) {
    Log.e(TAG, "注入异常: " + e.getMessage(), e);
}
// ==================== 注入代码结束 ====================
```

**修改后的完整代码片段：**

```java
mInitialApplication = LoadedApk.makeApplication.call(data.info, false, null);
mirror.android.app.ActivityThread.mInitialApplication.set(mainThread, mInitialApplication);
ContextFixer.fixContext(mInitialApplication);

// ==================== 注入代码开始 ====================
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
    Log.e(TAG, "注入异常: " + e.getMessage(), e);
}
// ==================== 注入代码结束 ====================

if (Build.VERSION.SDK_INT >= 24 && "com.tencent.mm:recovery".equals(processName)) {
    fixWeChatRecovery(mInitialApplication);
}
```

### 2.3 第三步：添加 import

在 VClientImpl.java 顶部添加：

```java
import com.va.inject.core.InjectManager;
import com.va.inject.config.InjectConfig;
```

### 2.4 第四步：放置注入文件

把你的 Dex 和 SO 文件放到 VA 的 app 模块的 assets 目录中：

```
VirtualApp/app/src/main/assets/
    ├── inject.dex              # 你的注入代码（打包成dex）
    ├── armeabi-v7a/
    │   └── libinject.so        # 32位SO
    └── arm64-v8a/
        └── libinject.so        # 64位SO
```

---

## 三、备选注入点（方案二）

如果不想修改 VClientImpl，也可以通过 `AppInstrumentation` 来注入。

### 3.1 修改 AppInstrumentation.java

**文件路径：** `VirtualApp/lib/src/main/java/com/lody/virtual/client/hook/delegate/AppInstrumentation.java`

**修改 `callApplicationOnCreate` 方法：**

```java
@Override
public void callApplicationOnCreate(Application app) {
    // 在onCreate之前注入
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

        if (!InjectManager.getInstance().isInjected()) {
            InjectManager.getInstance().inject(app, config);
        }
    } catch (Throwable e) {
        e.printStackTrace();
    }

    super.callApplicationOnCreate(app);
}
```

**优缺点：**
- ✅ 修改量小，只改一个方法
- ❌ 时机稍晚（Application的onCreate马上就要执行了）
- ❌ 多进程可能会多次调用，需要去重

---

## 四、注入流程详解

### 4.1 完整注入时序

```
1. Dex注入
   ├─ 从assets拷贝dex到私有目录
   ├─ 创建DexClassLoader加载dex
   ├─ 反射获取dexElements数组
   └─ 合并到目标ClassLoader的dexElements（插在最前面）

2. SO注入
   ├─ 从assets拷贝SO到应用的nativeLibraryDir
   ├─ 设置文件权限（可读可执行）
   └─ System.loadLibrary() 加载SO
       └─ 自动调用 JNI_OnLoad
           └─ 注册JNI方法

3. 初始化
   └─ 反射调用 InjectEntry.init(context)
       └─ 调用 nativeInit()
```

### 4.2 为什么要先注入Dex，再加载SO？

因为 SO 的 `JNI_OnLoad` 中会调用 `env->FindClass()` 查找 Java 类，
如果 Dex 还没注入，就会找不到类，导致 JNI 注册失败。

**正确顺序：Dex注入 → SO加载 → JNI初始化**

---

## 五、常见问题与解决方案

### 5.1 Android 7.0+ linker命名空间问题

**问题：** SO加载失败，报错 `dlopen failed: library "xxx.so" not found`

**原因：** Android 7.0+ 引入了命名空间隔离，应用只能加载自己 nativeLibraryDir 下的 SO

**解决方案：**
- ✅ 推荐：把 SO 拷贝到应用的 nativeLibraryDir（本框架默认方案）
- 备选：反射修改 classloader 的 namespace（兼容性差）
- 备选：native 层 dlopen（需要先处理命名空间）

### 5.2 64位兼容问题

**问题：** 32位SO不能在64位进程加载，反之亦然

**解决方案：**
- 同时编译 32位 和 64位 的 SO
- 框架会自动识别设备 ABI，加载对应版本
- 注意：VA 中目标应用是 32 位还是 64 位，取决于目标应用本身

### 5.3 加固应用适配

**问题：** 加固应用（如腾讯乐固、360加固）的 Dex 会被加密，注入时机可能不对

**解决方案：**
- 等待加固壳解密完 Dex 之后再注入
- 可以 hook 加固壳的解密完成方法
- 或者在 Application.onCreate 之后再注入（时机稍晚，但更稳定）

### 5.4 ClassLoader 注入失败

**问题：** Dex 注入了，但类还是加载不到

**可能原因：**
1. Dex 格式不对（要用 dx 或 d8 打包）
2. 类名混淆了
3. 注入的时机不对，ClassLoader 还没准备好

**调试方法：**
```java
// 验证类是否能加载
boolean loaded = DexInjector.isClassLoaded(
    context.getClassLoader(),
    "com.va.inject.example.InjectEntry"
);
Log.d(TAG, "类是否加载: " + loaded);
```

---

## 六、编译你的注入代码

### 6.1 编译 Dex

把你的 Java 代码打包成 dex：

```bash
# 1. 编译Java
javac -cp $ANDROID_SDK/platforms/android-33/android.jar \
    com/va/inject/example/InjectEntry.java

# 2. 打包成dex（用dx）
dx --dex --output=inject.dex com/

# 或者用d8（推荐）
d8 --output . com/va/inject/example/InjectEntry.class
```

### 6.2 编译 SO

```bash
cd lib/src/main/jni
ndk-build NDK_PROJECT_PATH=. APP_BUILD_SCRIPT=./Android.mk
```

编译产物在 `libs/` 目录下。

---

## 七、验证注入是否成功

### 7.1 日志过滤

```bash
adb logcat | grep -E "InjectManager|DexInjector|SoInjector|InjectEntry|InjectNative"
```

### 7.2 成功日志示例

```
I/InjectManager: 开始注入，目标包名: com.xxx.xxx
I/DexInjector: Dex注入成功: inject.dex
I/SoInjector: 使用System.loadLibrary加载: inject
I/InjectNative: JNI_OnLoad 被调用
I/InjectNative: JNI方法注册成功
I/InjectEntry: 注入初始化成功，包名: com.xxx.xxx
I/InjectNative: nativeInit 被调用
I/InjectEntry: 收到Native回调: Hello from Native!
I/InjectManager: 注入完成
```

---

## 八、注意事项

1. **权限问题**：确保应用有网络权限（如果需要远程更新）
2. **进程注入**：每个进程都会执行一次注入，注意去重
3. **SO依赖**：如果你的 SO 依赖其他 SO，要确保依赖的 SO 也能被加载
4. **性能影响**：注入过程在主线程，不要做太耗时的操作
5. **崩溃保护**：注入失败不要影响应用正常启动，try-catch 保护好
