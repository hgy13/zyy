package com.hpzyy.jx.modules.allocation.enums;


import lombok.Getter;

/**
 * 分配状态枚举
 */
@Getter
public enum AllocationStatus {

    DRAFT("DRAFT", "草稿", "分配方案处于编辑状态"),
    SUBMITTED("SUBMITTED", "已提交", "已提交审核，等待处理"),
    PENDING_APPROVAL("PENDING_APPROVAL", "待审核", "已分配到审核人，等待审核"),
    APPROVING("APPROVING", "审核中", "正在审核流程中"),
    APPROVED("APPROVED", "已审核", "审核通过，等待发布"),
    REJECTED("REJECTED", "被驳回", "审核不通过，需要修改"),
    RETURNED("RETURNED", "已退回", "被退回修改"),
    PUBLISHED("PUBLISHED", "已发布", "已正式发布，不可修改"),
    ARCHIVED("ARCHIVED", "已归档", "已完成归档，历史数据"),
    CANCELLED("CANCELLED", "已取消", "已取消分配"),
    WITHDRAWN("WITHDRAWN", "已撤回", "提交人主动撤回"),

    // 特殊状态
    PARTIALLY_ALLOCATED("PARTIALLY_ALLOCATED", "部分分配", "科室绩效部分分配"),
    FULLY_ALLOCATED("FULLY_ALLOCATED", "全部分配", "科室绩效全部分配"),
    OVER_ALLOCATED("OVER_ALLOCATED", "超额分配", "分配金额超过池金额"),
    UNDER_ALLOCATED("UNDER_ALLOCATED", "分配不足", "分配金额未达到要求"),

    // 异常状态
    DATA_ERROR("DATA_ERROR", "数据异常", "分配数据存在异常"),
    CALCULATION_ERROR("CALCULATION_ERROR", "计算异常", "金额计算存在错误"),
    VALIDATION_ERROR("VALIDATION_ERROR", "验证异常", "数据验证失败");

    private final String code;
    private final String name;
    private final String description;

    AllocationStatus(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }

    /**
     * 根据code获取枚举
     */
    public static AllocationStatus fromCode(String code) {
        for (AllocationStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        throw new IllegalArgumentException("无效的分配状态代码: " + code);
    }

    /**
     * 是否可编辑
     */
    public boolean isEditable() {
        return this == DRAFT || this == REJECTED || this == RETURNED || this == WITHDRAWN;
    }

    /**
     * 是否在审核流程中
     */
    public boolean isInApprovalProcess() {
        return this == SUBMITTED || this == PENDING_APPROVAL || this == APPROVING;
    }

    /**
     * 是否已完成
     */
    public boolean isCompleted() {
        return this == APPROVED || this == PUBLISHED || this == ARCHIVED;
    }

    /**
     * 是否异常状态
     */
    public boolean isAbnormal() {
        return this == DATA_ERROR || this == CALCULATION_ERROR || this == VALIDATION_ERROR
                || this == OVER_ALLOCATED || this == UNDER_ALLOCATED;
    }
}