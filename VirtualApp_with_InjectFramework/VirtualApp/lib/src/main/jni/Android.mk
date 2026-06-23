# Android.mk - 注入SO的编译脚本
# 使用方法：ndk-build NDK_PROJECT_PATH=. APP_BUILD_SCRIPT=./Android.mk

LOCAL_PATH := $(call my-dir)

include $(CLEAR_VARS)

LOCAL_MODULE    := inject
LOCAL_SRC_FILES := inject.cpp
LOCAL_LDLIBS    := -llog
LOCAL_CPPFLAGS  += -std=c++11

# 如果需要用inline hook等，可以加上对应的库
# LOCAL_LDLIBS += -L$(LOCAL_PATH)/../libs/$(TARGET_ARCH_ABI) -lsubstrate

include $(BUILD_SHARED_LIBRARY)
