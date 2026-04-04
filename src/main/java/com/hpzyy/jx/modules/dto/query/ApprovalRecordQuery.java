package com.hpzyy.jx.modules.dto.query;

import lombok.Data;
import java.time.LocalDate;

/**
 * 审核记录查询条件
 */
@Data
public class ApprovalRecordQuery {

    // 审核人条件
    private Integer approverId;
    private String approverName;
    private String approverRole;

    // 分配条件
    private Integer allocationId;
    private String allocationNo;
    private String deptName;
    private String deptType;

    // 结果条件
    private String approvalResult;        // 通过/驳回/退回
    private String handlingMethod;        // 处理方式
    private Boolean hasAttachment;        // 是否有附件
    private Boolean hasSignature;         // 是否有签名

    // 时间条件
    private LocalDate approvalStartDate;
    private LocalDate approvalEndDate;
    private Integer approvalYear;
    private Integer approvalMonth;
    private String timePeriod;            // 本周/本月/本季/本年

    // 效率条件
    private Integer minProcessingMinutes; // 最短处理时间
    private Integer maxProcessingMinutes; // 最长处理时间
    private Boolean overtimeOnly;         // 仅查询超时
    private String efficiencyLevel;       // 效率等级

    // 金额条件
    private Double minAllocationAmount;
    private Double maxAllocationAmount;

    // 分页排序
    private Integer page = 1;
    private Integer size = 20;
    private String orderBy = "approvalTime";
    private String orderDirection = "desc";

    // 统计条件
    private Boolean forStatistics = false;    // 是否用于统计
    private String groupBy;                   // 分组字段
    private String aggregateField;            // 聚合字段
}