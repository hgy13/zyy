package com.hpzyy.jx.modules.engine.enums;

/**
 * 提成计算基准枚举
 * 对应数据库表：`clinical_business_rule.calculation_basis`
 */
public enum CalculationBasisEnum {
    ITEM_PROFIT("项目利润", "项目利润"),
    ITEM_AMOUNT("项目金额", "项目金额");

    private final String value;
    private final String displayName;

    CalculationBasisEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static CalculationBasisEnum fromValue(String value) {
        for (CalculationBasisEnum basis : values()) {
            if (basis.value.equals(value)) {
                return basis;
            }
        }
        throw new IllegalArgumentException("无效的计算基准: " + value);
    }
}