package com.hpzyy.jx.modules.config;

/**
 * 绩效分配阶段枚举
 * 对应数据库表：`individual_performance_allocation.allocation_stage`
 */
public enum AllocationStageEnum {
    LEADER_PRE_ALLOCATION("负责人额度预提", "负责人额度预提"),
    EMPLOYEE_SECONDARY_ALLOCATION("员工二次分配", "员工二次分配");

    private final String value;
    private final String displayName;

    AllocationStageEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static AllocationStageEnum fromValue(String value) {
        for (AllocationStageEnum stage : values()) {
            if (stage.value.equals(value)) {
                return stage;
            }
        }
        throw new IllegalArgumentException("无效的分配阶段: " + value);
    }
}