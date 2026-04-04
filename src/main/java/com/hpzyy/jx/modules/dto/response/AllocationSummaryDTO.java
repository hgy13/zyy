package com.hpzyy.jx.modules.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.Map;

/**
 * 分配汇总统计
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocationSummaryDTO {

    // 金额汇总
    private BigDecimal totalAllocationAmount;     // 总分配金额
    private BigDecimal avgAllocationPerPerson;    // 人均分配金额
    private BigDecimal maxAllocationAmount;       // 最高分配金额
    private BigDecimal minAllocationAmount;       // 最低分配金额
    private BigDecimal stdDeviationAmount;        // 金额标准差

    // 人数统计
    private Integer totalEmployeeCount;           // 总员工数
    private Integer allocatedEmployeeCount;       // 已分配人数
    private BigDecimal allocationCoverage;        // 分配覆盖率

    // 金额分布
    private Map<String, Integer> amountDistribution; // 金额区间分布
    private Map<String, BigDecimal> typeDistribution; // 类型分布

    // 对比分析
    private BigDecimal vsLastPeriod;              // 与上期对比
    private BigDecimal vsPlan;                    // 与计划对比
    private BigDecimal vsAvg;                     // 与平均值对比

    // 异常情况
    private Integer abnormalCount;                // 异常分配数
    private BigDecimal abnormalAmount;            // 异常分配金额
    private String abnormalTypes;                 // 异常类型

    // 审核情况
    private Integer pendingApprovalCount;         // 待审核数
    private Integer approvedCount;                // 已审核数
    private Integer rejectedCount;                // 被驳回数

    // 时间统计
    private Double avgApprovalDays;               // 平均审核天数
    private Integer overdueAllocationCount;       // 超期分配数
}