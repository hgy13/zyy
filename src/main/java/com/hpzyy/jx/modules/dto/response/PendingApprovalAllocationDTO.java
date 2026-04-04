package com.hpzyy.jx.modules.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 待审核分配
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PendingApprovalAllocationDTO {

    private Integer allocationId;
    private String allocationNo;

    // 分配信息
    private Integer accountingDeptId;
    private String deptName;
    private BigDecimal totalAmount;
    private Integer employeeCount;

    // 提交信息
    private Integer submitterId;
    private String submitterName;
    private LocalDateTime submitTime;
    private String submitReason;

    // 审核流程
    private Integer approvalId;
    private String approvalProcess;
    private Integer currentLevel;
    private Integer totalLevels;

    // 当前处理
    private String currentApproverRole;
    private String currentApproverName;
    private LocalDateTime receivedTime;
    private Integer pendingDays;

    // 分配明细摘要
    private String allocationSummary;
    private String topRecipients;         // 前几名接收人

    // 紧急程度
    private String priority;              // 高/中/低
    private LocalDateTime dueTime;        // 处理截止时间
    private Boolean isUrgent;             // 是否紧急
    private String urgentReason;

    // 历史记录
    private Integer approvalCount;        // 已审核次数
    private Integer returnCount;          // 退回次数
    private String lastApprover;          // 上一审核人

    // 操作状态
    private Boolean canApprove;           // 当前用户能否审核
    private Boolean canReturn;            // 能否退回
    private Boolean canDelegate;          // 能否转交
}