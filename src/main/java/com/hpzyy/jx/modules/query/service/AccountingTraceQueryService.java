package com.hpzyy.jx.modules.query.service;

import com.hpzyy.jx.modules.dto.command.AccountingProcessLogVO;
import com.hpzyy.jx.modules.dto.query.ApprovalTaskQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.query.PageResult;
import com.hpzyy.jx.modules.dto.query.PendingApprovalAllocationVO;

import java.util.List;

public interface AccountingTraceQueryService {
    /**
     * 查询核算流程执行日志
     * 直接查询视图 `v_accounting_process_log`，用于财务科监控核算任务执行详情和排查问题。
     */
    List<AccountingProcessLogVO> getAccountingProcessLog(Integer batchId);

      /**
     * （供审核模块）查询待审核分配单列表
     * 直接查询视图 `v_pending_approval_allocations`，供财务审核员使用。
     * 此方法也可放在 `AllocationService` 中，但数据来源于本视图。
     */
    PageResult<PendingApprovalAllocationVO> getPendingApprovalAllocations(ApprovalTaskQuery query, PageParam pageParam);
}