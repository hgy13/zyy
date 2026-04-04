package com.hpzyy.jx.modules.dto.response;

//package com.hpzy.jx.dto.allocation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 分配草稿
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocationDraftDTO {

    private Integer draftId;
    private String draftNo;

    // 关联信息
    private Integer accountingDeptResultId;
    private Integer allocatorEmployeeId;
    private String allocatorName;
    private String allocatorRole;

    // 时间信息
    private LocalDateTime createTime;
    private LocalDateTime lastUpdateTime;
    private LocalDateTime saveTime;

    // 内容信息
    private List<DraftAllocationItemDTO> items;
    private BigDecimal totalAmount;
    private Integer itemCount;

    // 草稿元数据
    private String draftStatus;           // 编辑中/已保存/已提交
    private Integer version;              // 版本号
    private Boolean hasChanged;           // 是否有变更
    private String changeSummary;         // 变更摘要

    // 扩展信息
    private String remark;
    private String calculationBasis;      // 计算依据
    private String referencePeriod;       // 参考周期

    /**
     * 草稿分配项
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DraftAllocationItemDTO {
        private Integer sequence;             // 序号
        private Integer employeeId;
        private String employeeName;
        private String employeeNumber;
        private String jobTitle;              // 职务
        private String employeeType;          // 员工类型

        // 金额信息
        private BigDecimal draftAmount;       // 草稿金额
        private BigDecimal suggestedAmount;   // 建议金额
        private BigDecimal lastPeriodAmount;  // 上期金额

        // 评分信息
        private Double performanceScore;      // 绩效得分
        private Double kpiScore;              // KPI得分
        private Double attendanceScore;       // 考勤得分
        private Double qualityScore;          // 质量得分

        // 分配依据
        private String allocationReason;      // 分配理由
        private String performanceItems;      // 绩效项目
        private String calculationFormula;    // 计算公式

        // 状态信息
        private Boolean isLocked;             // 是否锁定
        private Boolean isAdjusted;           // 是否调整过
        private String adjustmentReason;      // 调整原因

        private String remark;
    }
}