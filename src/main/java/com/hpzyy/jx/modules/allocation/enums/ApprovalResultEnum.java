package com.hpzyy.jx.modules.allocation.enums;

/**
 * 单次审核操作结果枚举
 * 对应数据库表：`approval_record.approval_result`
 */
public enum ApprovalResultEnum {
    PASS("通过", "通过"),
    REJECT("驳回", "驳回"),
    RETURN("退回", "退回"),
    TRANSFER("转审", "转审");

    private final String value;
    private final String displayName;

    ApprovalResultEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static ApprovalResultEnum fromValue(String value) {
        for (ApprovalResultEnum result : values()) {
            if (result.value.equals(value)) {
                return result;
            }
        }
        throw new IllegalArgumentException("无效的审核结果: " + value);
    }
}