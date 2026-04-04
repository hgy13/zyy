package com.hpzyy.jx.modules.allocation.enums;

/**
 * 审批状态枚举
 * 对应数据库表：`dept_income_data.approval_status`, `performance_allocation_approval.approval_status` 等
 */
public enum ApprovalStatusEnum {
    PENDING("待审核", "待审核"),
    UNDER_REVIEW("审核中", "审核中"),
    APPROVED("已审核", "已审核"),
    REJECTED("已驳回", "已驳回"),
    TERMINATED("审核终止", "审核终止");

    private final String value;
    private final String displayName;

    ApprovalStatusEnum(String value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    public String getValue() { return value; }
    public String getDisplayName() { return displayName; }

    public static ApprovalStatusEnum fromValue(String value) {
        for (ApprovalStatusEnum status : values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("无效的审批状态: " + value);
    }
}