package com.hpzyy.jx.modules.admin.enums;

/**
 * 考核目标类型枚举
 * 对应数据库表：`accounting_dept_kpi.target_type`
 */
public enum TargetTypeEnum {
    COMPLETION_VALUE("完成值", "完成值"),
    ACHIEVEMENT_RATE("达成率", "达成率"),
    SCORE("评分", "评分");

    private final String value;
    private final String displayName;

    TargetTypeEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static TargetTypeEnum fromValue(String value) {
        for (TargetTypeEnum type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("无效的考核目标类型: " + value);
    }
}