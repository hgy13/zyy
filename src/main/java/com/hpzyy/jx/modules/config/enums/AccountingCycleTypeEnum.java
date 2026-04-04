package com.hpzyy.jx.modules.config.enums;

/**
 * 核算周期类型枚举
 * 对应数据库表：`accounting_process_definition.accounting_cycle_type`
 */
public enum AccountingCycleTypeEnum {
    MONTH("月", "月度"),
    QUARTER("季", "季度"),
    YEAR("年", "年度"),
    MANUAL("手动", "手动触发");

    private final String value;
    private final String displayName;

    AccountingCycleTypeEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static AccountingCycleTypeEnum fromValue(String value) {
        for (AccountingCycleTypeEnum type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("无效的核算周期类型: " + value);
    }
}