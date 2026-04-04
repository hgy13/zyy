package com.hpzyy.jx.modules.config.enums;
//package com.hpzyy.jx.enums;

/**
 * 员工科室归属类型枚举
 * 对应数据库表 `employee_dept_assignment` 的 `assignment_type` 字段
 */
public enum AssignmentTypeEnum {

    /**
     * 主要科室
     */
    PRIMARY_DEPT("主要科室", "主要科室"),

    /**
     * 兼职科室
     */
    PART_TIME_DEPT("兼职科室", "兼职科室"),

    /**
     * 轮转科室
     */
    ROTATION_DEPT("轮转科室", "轮转科室");

    private final String code;
    private final String description;

    AssignmentTypeEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据代码获取枚举
     */
    public static AssignmentTypeEnum getByCode(String code) {
        for (AssignmentTypeEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }
}