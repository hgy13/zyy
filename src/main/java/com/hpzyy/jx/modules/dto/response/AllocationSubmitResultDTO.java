package com.hpzyy.jx.modules.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 分配提交结果
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocationSubmitResultDTO {

    private Integer allocationId;
    private Integer approvalId;
    private String approvalNo;
    private String allocationBatchNo;

    // 金额信息
    private BigDecimal totalAllocationAmount;
    private BigDecimal leaderQuotaAmount;
    private BigDecimal netAllocationAmount;

    // 数量信息
    private Integer allocatedEmployeeCount;
    private Integer allocationItemCount;

    // 时间信息
    private LocalDateTime submitTime;
    private LocalDateTime estimatedApprovalTime;

    // 状态信息
    private String currentStatus;
    private String nextApproverRole;
    private String nextApproverName;

    // 流程信息
    private String approvalProcessName;
    private Integer approvalLevelCount;
    private Integer currentApprovalLevel;

    // 关联信息
    private String deptName;
    private String allocatorName;

    // 明细预览
    private List<AllocationItemPreviewDTO> topItems;

    /**
     * 分配项预览
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AllocationItemPreviewDTO {
        private Integer employeeId;
        private String employeeName;
        private String employeeNumber;
        private BigDecimal amount;
        private String allocationType;
    }
}