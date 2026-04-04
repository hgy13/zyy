package com.hpzyy.jx.modules.admin.enums;

/**
 * 实体类型枚举
 * 对应数据库中的核心业务表
 */
public enum EntityType {
    USER,               // 用户 (user)
    EMPLOYEE,           // 员工 (employee)
    SYSTEM_ROLE,        // 系统角色 (system_role_dict)
    DEPARTMENT,         // 部门 (department)
    ACCOUNTING_DEPT,    // 核算部门 (accounting_dept)
    USER_ROLE_ASSIGNMENT, // 用户角色关联 (user.role_id 变更可视为对关联的更新)
    // ... 可根据需要添加其他实体，如 KPI, ACCOUNTING_PERIOD 等
}