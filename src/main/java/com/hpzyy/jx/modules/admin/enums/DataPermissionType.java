package com.hpzyy.jx.modules.admin.enums;

/**
 * 数据权限类型枚举
 */
public enum DataPermissionType {
    AUTO,           // 自动判断
    HOSPITAL_LEADER, // 院领导权限
    DEPT_LEADER,    // 科室负责人权限
    NURSE_LEADER,   // 护士长权限
    EMPLOYEE,       // 普通员工权限
    FINANCE,        // 财务人员权限
    ADMIN,          // 管理员权限
    SPECIFIC_DEPT,  // 指定部门权限
    CUSTOM          // 自定义权限
}