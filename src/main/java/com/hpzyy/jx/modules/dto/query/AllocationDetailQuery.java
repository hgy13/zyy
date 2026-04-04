package com.hpzyy.jx.modules.dto.query;


import lombok.Data;
import java.math.BigDecimal;

/**
 * 分配明细查询条件
 */
@Data
public class AllocationDetailQuery {

    // 基本条件
    private Integer accountingDeptId;
    private Integer year;
    private Integer month;
    private Integer periodId;

    // 人员条件
    private String employeeRole;          // DOCTOR/NURSE/ADMIN
    private Integer employeeId;
    private String employeeName;
    private String employeeNumber;
    private String jobTitle;              // 职务

    // 金额条件
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private String amountCompare;         // 大于/小于/等于/区间

    // 分配类型
    private String allocationType;        // 基本绩效/奖励绩效/扣款
    private String performanceComponent;  // 绩效构成
    private String calculationMethod;     // 计算方法

    // 状态条件
    private String approvalStatus;        // 审核状态
    private Boolean isEffective;          // 是否生效
    private Boolean isPublished;          // 是否已发布

    // 时间条件
    private String allocationDateStart;
    private String allocationDateEnd;
    private String approvalDateStart;
    private String approvalDateEnd;

    // 排序分页
    private String sortBy = "amount";
    private String sortDirection = "desc";
    private Integer pageNumber = 0;
    private Integer pageSize = 50;

    // 特殊条件
    private Boolean abnormalOnly = false;     // 仅查询异常
    private Boolean adjustedOnly = false;     // 仅查询调整过的
    private String dataSource;                // 数据来源
    private String remarkKeyword;             // 备注关键词
}