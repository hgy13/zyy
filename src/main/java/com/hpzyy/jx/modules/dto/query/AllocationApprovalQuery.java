package com.hpzyy.jx.modules.dto.query;


import lombok.Data;
import java.time.LocalDate;

/**
 * 分配审核查询条件
 */
@Data
public class AllocationApprovalQuery {

    // 科室条件
    private Integer deptId;
    private String deptName;
    private String deptType;

    // 时间条件
    private Integer year;
    private Integer month;
    private LocalDate startDate;
    private LocalDate endDate;
    private String timeRangeType;         // 提交时间/审核时间/分配时间

    // 状态条件
    private String approvalStatus;        // 待审核/审核中/已审核/被驳回
    private String allocationStatus;      // 草稿/已提交/已审核/已发布

    // 人员条件
    private Integer allocatorId;
    private String allocatorName;
    private Integer approverId;
    private String approverName;

    // 金额条件
    private Double minAmount;
    private Double maxAmount;
    private Double amountRange;           // 金额区间

    // 分页排序
    private Integer page = 1;
    private Integer size = 20;
    private String sortField = "submitTime";
    private String sortOrder = "desc";

    // 扩展条件
    private Boolean includeDetails = false;   // 是否包含明细
    private Boolean urgentOnly = false;       // 仅查询紧急
    private Boolean overdueOnly = false;      // 仅查询超期
    private String searchKeyword;             // 关键词搜索

    // 权限过滤
    private Integer currentUserId;            // 当前用户ID
    private String currentUserRole;           // 当前用户角色
    private Boolean myApprovalOnly = false;   // 仅查询我的待审
    private Boolean mySubmitOnly = false;     // 仅查询我的提交
}