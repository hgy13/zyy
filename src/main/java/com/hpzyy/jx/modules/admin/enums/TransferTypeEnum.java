package com.hpzyy.jx.modules.admin.enums;
/**
 * 员工调科类型枚举
 * 对应数据库表 `employee_transfer_record` 的 `transfer_type` 字段
 */
public enum TransferTypeEnum {

    /**
     * 科室调动
     */
    DEPT_TRANSFER("科室调动", "科室调动"),

    /**
     * 兼职安排
     */
    PART_TIME_ARRANGEMENT("兼职安排", "兼职安排"),

    /**
     * 轮转学习
     */
    ROTATION_LEARNING("轮转学习", "轮转学习"),

    /**
     * 其他
     */
    OTHER("其他", "其他");

    private final String code;
    private final String description;

    TransferTypeEnum(String code, String description) {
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
    public static TransferTypeEnum getByCode(String code) {
        for (TransferTypeEnum value : values()) {
            if (value.getCode().equals(code)) {
                return value;
            }
        }
        return null;
    }
}