package com.hpzyy.jx.modules.config.enums;

/**
 * 待办/审核流程业务类型枚举
 * 对应数据库表：`todo_task.business_type`, `approval_process_definition.process_type`
 */
public enum BusinessTypeEnum {
    PERFORMANCE_ALLOCATION_APPROVAL("绩效分配审核", "绩效分配审核"),
    PERFORMANCE_RESULT_APPROVAL("绩效结果审核", "绩效结果审核"),
    DATA_APPROVAL("数据审核", "数据审核"),
    QUALITY_DATA_APPROVAL("质量数据审核", "质量数据审核");

    private final String value;
    private final String displayName;

    BusinessTypeEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static BusinessTypeEnum fromValue(String value) {
        for (BusinessTypeEnum type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("无效的业务类型: " + value);
    }
}