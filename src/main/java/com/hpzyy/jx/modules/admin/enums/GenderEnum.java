package com.hpzyy.jx.modules.admin.enums;

/**
 * 性别枚举
 * 对应数据库表：`employee.gender`
 */
public enum GenderEnum {
    MALE("男", "男"),
    FEMALE("女", "女");

    private final String value;
    private final String displayName;

    GenderEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static GenderEnum fromValue(String value) {
        for (GenderEnum gender : values()) {
            if (gender.value.equals(value)) {
                return gender;
            }
        }
        throw new IllegalArgumentException("无效的性别: " + value);
    }
}