package com.hpzyy.jx.modules.config.enums;

/**
 * 指标分类枚举
 * 对应数据库表：`kpi.kpi_type`
 */
public enum KpiTypeEnum {
    WORKLOAD("工作量", "工作量指标"),
    QUALITY("质量", "质量指标"),
    EFFICIENCY("效率", "效率指标"),
    COST("成本", "成本指标"),
    SATISFACTION("满意度", "满意度指标");

    private final String value;
    private final String displayName;

    KpiTypeEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static KpiTypeEnum fromValue(String value) {
        for (KpiTypeEnum type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("无效的指标类型: " + value);
    }
}