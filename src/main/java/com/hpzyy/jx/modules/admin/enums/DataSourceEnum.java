package com.hpzyy.jx.modules.admin.enums;

/**
 * 数据来源枚举
 * 对应数据库表：`dept_income_data.data_source`, `dept_expense_data.data_source`, `performance_data.data_source`
 */
public enum DataSourceEnum {
    FINANCIAL_MANUAL("财务手工录入", "财务手工录入"),
    FINANCIAL_IMPORT("财务导入明细", "财务导入明细"),
    SYSTEM_INTERFACE("系统接口", "系统接口"),
    SYSTEM_AUTO_COLLECT("系统自动采集", "系统自动采集"),
    DEPT_REPORT("科室上报", "科室上报");

    private final String value;
    private final String displayName;

    DataSourceEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static DataSourceEnum fromValue(String value) {
        for (DataSourceEnum source : values()) {
            if (source.value.equals(value)) {
                return source;
            }
        }
        throw new IllegalArgumentException("无效的数据来源: " + value);
    }
}