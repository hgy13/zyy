package com.hpzyy.jx.modules.admin.enums;

/**
 * 员工岗位类别枚举
 * 对应数据库表：`employee.position_category`
 */
public enum PositionCategoryEnum {
    DOCTOR("医生", "医生"),
    NURSE("护士", "护士"),
    MEDICAL_TECH("医技", "医技人员"),
    ADMINISTRATIVE("行政", "行政人员"),
    LOGISTICS("后勤", "后勤人员");

    private final String value;
    private final String displayName;

    PositionCategoryEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static PositionCategoryEnum fromValue(String value) {
        for (PositionCategoryEnum category : values()) {
            if (category.value.equals(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException("无效的岗位类别: " + value);
    }
}