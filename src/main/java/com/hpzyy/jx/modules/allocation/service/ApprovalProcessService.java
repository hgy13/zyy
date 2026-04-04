package com.hpzyy.jx.modules.allocation.service;

import com.hpzyy.jx.modules.dto.command.ApprovalTaskProcessCommand;
import com.hpzyy.jx.modules.dto.query.ApprovalQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.response.PageResult;
import com.hpzyy.jx.modules.dto.response.PerformanceAllocationApprovalDTO;

public interface ApprovalProcessService {
    /**
     * 【核心】处理审核任务（通过/驳回/退回）
     * 1. 校验当前用户是否有权处理此审核任务。
     * 2. 调用存储过程 `usp_approve_allocation`，完成：
     *    - 记录审核操作 (`approval_record`)。
     *    - 更新审核单状态，并流转至下一级或结束。
     *    - 若终审通过，更新科室结果表的已分配金额 (`doctor_group_allocated_amount`)。
     *    - 更新待办任务状态。
     * 对应前端审核详情页的“通过”、“驳回”操作。
     */
    void processApprovalTask(ApprovalTaskProcessCommand command);

    /**
     * 获取审核单详情，包含所有审核记录
     */
    PerformanceAllocationApprovalDTO getApprovalDetail(Integer approvalId);

    /**
     * 查询（当前用户）相关的所有审核单
     */
    PageResult<PerformanceAllocationApprovalDTO> queryMyApprovals(ApprovalQuery query, PageParam pageParam);
}