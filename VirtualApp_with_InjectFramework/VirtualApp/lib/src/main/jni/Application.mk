# Application.mk
# 编译目标架构

# 目标ABI：同时编译32位和64位
APP_ABI := armeabi-v7a arm64-v8a

# 或者只编译64位
# APP_ABI := arm64-v8a

# 最低支持的Android版本
APP_PLATFORM := android-21

# 使用C++ STL
APP_STL := c++_shared

# 开启优化
APP_CPPFLAGS += -O2 -fvisibility=hidden
