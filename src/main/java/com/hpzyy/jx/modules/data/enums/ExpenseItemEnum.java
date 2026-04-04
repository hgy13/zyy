package com.hpzyy.jx.modules.data.enums;

/**
 * 科室支出项目枚举
 * 对应数据库表：`dept_expense_data.expense_item`
 */
public enum ExpenseItemEnum {
    PERSONNEL_SALARY("人员工资", "人员工资"),
    DRUG_COST("药品成本", "药品成本"),
    MATERIAL_COST("材料成本", "材料成本"),
    DEPRECIATION("折旧", "折旧"),
    OTHER("其他", "其他");

    private final String value;
    private final String displayName;

    ExpenseItemEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static ExpenseItemEnum fromValue(String value) {
        for (ExpenseItemEnum item : values()) {
            if (item.value.equals(value)) {
                return item;
            }
        }
        throw new IllegalArgumentException("无效的支出项目: " + value);
    }
}