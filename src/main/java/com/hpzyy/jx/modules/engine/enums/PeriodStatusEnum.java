package com.hpzyy.jx.modules.engine.enums;

/**
 * 核算周期状态枚举
 * 对应数据库表：`accounting_period.period_status`
 */
public enum PeriodStatusEnum {
    NOT_STARTED("未开始", "未开始"),
    IN_PROGRESS("进行中", "进行中"),
    ENDED("已结束", "已结束"),
    LOCKED("已锁定", "已锁定");

    private final String value;
    private final String displayName;

    PeriodStatusEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static PeriodStatusEnum fromValue(String value) {
        for (PeriodStatusEnum status : values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("无效的核算周期状态: " + value);
    }
}