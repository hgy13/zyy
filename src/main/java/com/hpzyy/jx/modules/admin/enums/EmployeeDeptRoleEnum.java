package com.hpzyy.jx.modules.admin.enums;

/**
 * 员工在科室中的角色枚举
 * 对应数据库表：`employee_dept_assignment.role`
 */
public enum EmployeeDeptRoleEnum {
    DOCTOR("医生", "医生"),
    NURSE("护士", "护士"),
    DEPT_DIRECTOR("科主任", "科主任"),
    HEAD_NURSE("护士长", "护士长"),
    GENERAL_STAFF("普通员工", "普通员工");

    private final String value;
    private final String displayName;

    EmployeeDeptRoleEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static EmployeeDeptRoleEnum fromValue(String value) {
        for (EmployeeDeptRoleEnum role : values()) {
            if (role.value.equals(value)) {
                return role;
            }
        }
        throw new IllegalArgumentException("无效的员工科室角色: " + value);
    }
}