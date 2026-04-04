package com.hpzyy.jx.modules.config.enums;
/**
 * HIS科室映射类型枚举
 */
public enum HisDeptMappingTypeEnum {

    /**
     * 执行科室
     */
    EXECUTING_DEPT("执行科室", "执行科室"),
    /**
     * 开单科室
     */
    ORDERING_DEPT("开单科室", "开单科室"),
    /**
     * 记账科室
     */
    CHARGING_DEPT("记账科室", "记账科室");

    private final String code;
    private final String description;

    HisDeptMappingTypeEnum(String code, String description) {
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
     * 根据描述获取枚举
     */
    public static HisDeptMappingTypeEnum getByDescription(String description) {
        for (HisDeptMappingTypeEnum value : values()) {
            if (value.description.equals(description)) {
                return value;
            }
        }
        return null;
    }
}