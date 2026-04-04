package com.hpzyy.jx.modules.allocation.enums;

/**
 * 审计实体类型枚举
 * 用于在 operation_data 中标识被操作的核心业务实体
 */
public enum AuditEntityType {
    USER,               // 用户 (对应 user 表)
    EMPLOYEE,           // 员工 (对应 employee 表)
    SYSTEM_ROLE,        // 系统角色 (对应 system_role_dict 表)
    DEPARTMENT,         // 部门 (对应 department 表)
    ACCOUNTING_DEPT,    // 核算部门 (对应 accounting_dept 表)
    KPI,
    ;                // 指标 (对应 kpi 表)
    // ... 可根据需要添加其他实体

    public class PERFORMANCE_ALLOCATION_APPROVAL {
        public static short name() {
        }
    }
}