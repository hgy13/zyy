import com.hpzyy.jx.dto.command.AccountingProcessLogVO;
import com.hpzyy.jx.dto.query.PageParam;

import java.util.List;

public interface AccountingTraceQueryService {
    /**
     * 查询核算流程执行日志
     * 直接查询视图 `v_accounting_process_log`，用于财务科监控核算任务执行详情和排查问题。
     */
    List<AccountingProcessLogVO> getAccountingProcessLog(Integer batchId);

    /**
     * 查询KPI实际值与目标值对比
     * 直接查询视图 `v_kpi_actual_vs_target`，用于质量分析与考核回顾。
     */
    PageResult<KpiAchievementVO> getKpiAchievement(KpiAchievementQuery query, PageParam pageParam);

    /**
     * （供审核模块）查询待审核分配单列表
     * 直接查询视图 `v_pending_approval_allocations`，供财务审核员使用。
     * 此方法也可放在 `AllocationService` 中，但数据来源于本视图。
     */
    PageResult<PendingApprovalAllocationVO> getPendingApprovalAllocations(ApprovalTaskQuery query, PageParam pageParam);
}