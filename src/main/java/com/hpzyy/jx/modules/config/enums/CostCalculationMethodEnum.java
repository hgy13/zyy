package com.hpzyy.jx.modules.config.enums;

/**
 * 成本计算方法枚举
 * 对应数据库表：`clinical_business_rule.cost_calculation_method`, `item_profit_commission_rule.cost_calculation_method`
 */
public enum CostCalculationMethodEnum {
    FIXED_COST_RATE("固定成本率", "固定成本率"),
    ASSOCIATED_ACTUAL_COST("关联实际成本", "关联实际成本"),
    NO_COST("不计成本", "不计成本");

    private final String value;
    private final String displayName;

    CostCalculationMethodEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static CostCalculationMethodEnum fromValue(String value) {
        for (CostCalculationMethodEnum method : values()) {
            if (method.value.equals(value)) {
                return method;
            }
        }
        throw new IllegalArgumentException("无效的成本计算方法: " + value);
    }
}