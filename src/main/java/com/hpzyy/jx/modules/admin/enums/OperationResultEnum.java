package com.hpzyy.jx.modules.admin.enums;

/**
 * 系统操作结果枚举
 * 对应数据库表：`operation_log.operation_result`
 */
public enum OperationResultEnum {
    SUCCESS("成功", "成功"),
    FAILURE("失败", "失败");

    private final String value;
    private final String displayName;

    OperationResultEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static OperationResultEnum fromValue(String value) {
        for (OperationResultEnum result : values()) {
            if (result.value.equals(value)) {
                return result;
            }
        }
        throw new IllegalArgumentException("无效的操作结果: " + value);
    }
}