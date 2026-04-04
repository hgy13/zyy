package com.hpzyy.jx.modules.config.enums;

/**
 * 临床业务规则适用角色枚举
 * 对应数据库表：`clinical_business_rule.applicable_role`
 */
public enum ApplicableRoleEnum {
    HOSPITAL_LEADER("院领导", "院领导"),
    DEPT_DIRECTOR("科主任", "科主任"),
    DOCTOR("医生", "医生"),
    NURSE("护士", "护士"),
    MEDICAL_TECH("医技", "医技人员");

    private final String value;
    private final String displayName;

    ApplicableRoleEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static ApplicableRoleEnum fromValue(String value) {
        for (ApplicableRoleEnum role : values()) {
            if (role.value.equals(value)) {
                return role;
            }
        }
        throw new IllegalArgumentException("无效的适用角色: " + value);
    }
}