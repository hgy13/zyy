package com.hpzyy.jx.modules.engine.enums;

/**
 * 核算步骤类型枚举
 * 对应数据库表：`accounting_step_definition.step_type`
 */
public enum StepTypeEnum {
    DATA_PREPARATION("数据准备", "数据准备"),
    DEPT_CALCULATION("科室计算", "科室计算"),
    HOSPITAL_CALCULATION("全院计算", "全院计算"),
    ALLOCATION_CALCULATION("分配计算", "分配计算"),
    POST_PROCESSING("后处理", "后处理");

    private final String value;
    private final String displayName;

    StepTypeEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static StepTypeEnum fromValue(String value) {
        for (StepTypeEnum type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("无效的核算步骤类型: " + value);
    }
}