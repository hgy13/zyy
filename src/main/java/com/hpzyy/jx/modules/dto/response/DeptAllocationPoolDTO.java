package com.hpzyy.jx.modules.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

/**
 * 科室分配池信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeptAllocationPoolDTO {

    // 基础信息
    private Integer accountingDeptResultId;
    private Integer accountingDeptId;
    private String deptName;
    private String deptType;

    // 周期信息
    private Integer periodYear;
    private Integer periodMonth;
    private LocalDate periodStart;
    private LocalDate periodEnd;

    // 金额信息
    private BigDecimal totalPoolAmount;           // 总池金额
    private BigDecimal allocatedAmount;           // 已分配金额
    private BigDecimal leaderQuotaAmount;         // 负责人额度
    private BigDecimal pendingAllocationAmount;   // 待分配金额
    private BigDecimal availableAmount;           // 可分配金额

    // 负责人信息
    private String leaderName;
    private String leaderRole;
    private BigDecimal leaderBasicQuota;          // 负责人基本额度
    private BigDecimal leaderAdditionalQuota;     // 负责人附加额度

    // 统计信息
    private Integer totalEmployeeCount;           // 总员工数
    private Integer allocatedEmployeeCount;       // 已分配员工数
    private Integer pendingEmployeeCount;         // 待分配员工数

    // 比例信息
    private BigDecimal allocationRatio;           // 已分配比例
    private BigDecimal leaderQuotaRatio;          // 负责人额度比例
    private BigDecimal availableRatio;            // 可分配比例

    // 构成明细
    private Map<String, BigDecimal> poolComponents; // 池构成：门诊绩效、住院绩效等
    private Map<String, BigDecimal> allocatedComponents; // 已分配构成

    // 状态信息
    private String poolStatus;                    // 池状态：未分配/部分分配/已分配
    private Boolean isLocked;                     // 是否已锁定
    private LocalDate lockTime;                   // 锁定时间
    private String lockOperator;                  // 锁定人

    // 历史参考
    private BigDecimal lastPeriodAmount;          // 上期金额
    private BigDecimal avgAllocationPerEmployee;  // 人均分配金额
    private BigDecimal maxAllocationLimit;        // 单笔分配上限
}