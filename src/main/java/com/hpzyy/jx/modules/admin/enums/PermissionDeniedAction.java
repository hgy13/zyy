package com.hpzyy.jx.modules.admin.enums;
/**
 * 权限不足时的处理方式枚举
 */
public enum PermissionDeniedAction {
    THROW_EXCEPTION, // 抛出权限不足异常
    RETURN_EMPTY,    // 返回空数据
    RETURN_DEFAULT   // 返回默认值
}