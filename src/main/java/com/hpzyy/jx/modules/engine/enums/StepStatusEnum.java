package com.hpzyy.jx.modules.engine.enums;
/**
 * 核算步骤实例状态枚举
 * 对应数据库表：`accounting_step_instance.step_status`
 */
public enum StepStatusEnum {
    NOT_STARTED("未开始", "未开始"),
    EXECUTING("执行中", "执行中"),
    SUCCESS("成功", "成功"),
    FAILED("失败", "失败"),
    SKIPPED("跳过", "已跳过");

    private final String value;
    private final String displayName;

    StepStatusEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static StepStatusEnum fromValue(String value) {
        for (StepStatusEnum status : values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("无效的步骤状态: " + value);
    }
}