package com.va.inject.utils;

import android.util.Log;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * 反射工具类
 */
public class ReflectUtils {

    private static final String TAG = "ReflectUtils";

    /**
     * 获取对象的字段值（递归查找父类）
     */
    public static Object getField(Object obj, String fieldName) {
        return getField(obj.getClass(), obj, fieldName);
    }

    /**
     * 获取指定类的字段值
     */
    public static Object getField(Class<?> clazz, Object obj, String fieldName) {
        try {
            Field field = findField(clazz, fieldName);
            if (field != null) {
                field.setAccessible(true);
                return field.get(obj);
            }
        } catch (Throwable e) {
            Log.e(TAG, "获取字段失败: " + clazz.getName() + "." + fieldName, e);
        }
        return null;
    }

    /**
     * 设置对象的字段值
     */
    public static void setField(Object obj, String fieldName, Object value) {
        setField(obj.getClass(), obj, fieldName, value);
    }

    /**
     * 设置指定类的字段值
     */
    public static void setField(Class<?> clazz, Object obj, String fieldName, Object value) {
        try {
            Field field = findField(clazz, fieldName);
            if (field != null) {
                field.setAccessible(true);
                field.set(obj, value);
            }
        } catch (Throwable e) {
            Log.e(TAG, "设置字段失败: " + clazz.getName() + "." + fieldName, e);
        }
    }

    /**
     * 查找字段（递归父类）
     */
    public static Field findField(Class<?> clazz, String fieldName) {
        while (clazz != null) {
            try {
                Field field = clazz.getDeclaredField(fieldName);
                field.setAccessible(true);
                return field;
            } catch (NoSuchFieldException e) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }

    /**
     * 调用方法
     */
    public static Object callMethod(Object obj, String methodName, Object... args) {
        return callMethod(obj.getClass(), obj, methodName, args);
    }

    /**
     * 调用指定类的方法
     */
    public static Object callMethod(Class<?> clazz, Object obj, String methodName, Object... args) {
        try {
            Method method = findMethod(clazz, methodName, getParameterTypes(args));
            if (method != null) {
                method.setAccessible(true);
                return method.invoke(obj, args);
            }
        } catch (Throwable e) {
            Log.e(TAG, "调用方法失败: " + clazz.getName() + "." + methodName, e);
        }
        return null;
    }

    /**
     * 查找方法（递归父类）
     */
    public static Method findMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) {
        while (clazz != null) {
            try {
                Method method = clazz.getDeclaredMethod(methodName, parameterTypes);
                method.setAccessible(true);
                return method;
            } catch (NoSuchMethodException e) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }

    /**
     * 获取参数类型数组
     */
    private static Class<?>[] getParameterTypes(Object... args) {
        if (args == null || args.length == 0) {
            return new Class<?>[0];
        }
        Class<?>[] types = new Class<?>[args.length];
        for (int i = 0; i < args.length; i++) {
            types[i] = args[i] != null ? args[i].getClass() : Object.class;
        }
        return types;
    }
}
