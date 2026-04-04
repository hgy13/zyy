package com.hpzyy.jx.modules.admin.enums;

/**
 * 部门/科室类型枚举
 * 对应数据库表：`department.dept_type`, `accounting_dept.accounting_dept_type`
 */
public enum DeptTypeEnum {
    CLINICAL("临床", "临床科室"),
    MEDICAL_TECH("医技", "医技科室"),
    ADMINISTRATIVE("行政", "行政科室"),
    LOGISTICS("后勤", "后勤科室");

    private final String value;
    private final String displayName;

    DeptTypeEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }

    public String getValue() {
        return value;
    }
    public String getDisplayName() {
        return displayName;
    }

    public static DeptTypeEnum fromValue(String value) {
        for (DeptTypeEnum type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("无效的科室类型: " + value);
    }
}