package com.hpzyy.jx.modules.admin.enums;


/**
 * 数据权限控制策略枚举
 */
public enum DataPermissionStrategy {
    SQL,    // SQL拼接方式
    MEMORY, // 内存过滤方式
    HYBRID  // 混合方式
}