package com.hpzyy.jx.modules.dto.command;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 负责人额度计算结果
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaderQuotaCalculationResult {

    private Integer leaderId;
    private String leaderName;
    private String leaderRole;

    // 计算基础
    private BigDecimal baseAmount;
    private BigDecimal totalPoolAmount;
    private BigDecimal allocationAmount;

    // 计算结果
    private BigDecimal quotaAmount;
    private BigDecimal quotaRatio;
    private BigDecimal actualQuota;

    // 构成明细
    private BigDecimal basicQuota;          // 基本额度
    private BigDecimal performanceQuota;    // 绩效额度
    private BigDecimal managementQuota;     // 管理额度
    private BigDecimal specialQuota;        // 特殊额度
    private BigDecimal adjustmentQuota;     // 调整额度

    // 计算参数
    private BigDecimal baseRatio;           // 基础比例
    private BigDecimal performanceRatio;    // 绩效比例
    private BigDecimal managementRatio;     // 管理比例
    private BigDecimal specialRatio;        // 特殊比例

    // 上下限控制
    private BigDecimal minQuota;
    private BigDecimal maxQuota;
    private boolean isMinLimited;
    private boolean isMaxLimited;

    // 验证结果
    private boolean isValid;
    private String validationMessage;

    // 计算明细
    private CalculationDetail calculationDetail;

    /**
     * 计算明细
     */
    @Data
    @Builder
    public static class CalculationDetail {
        private String calculationFormula;
        private String calculationSteps;
        private Object calculationParameters;
        private BigDecimal intermediateResult1;
        private BigDecimal intermediateResult2;
        private BigDecimal intermediateResult3;
        private BigDecimal finalResult;

        private String appliedRule;
        private String ruleVersion;
        private LocalDate ruleEffectiveDate;

        private String referenceData;
        private String dataSource;
        private String remark;
    }
}