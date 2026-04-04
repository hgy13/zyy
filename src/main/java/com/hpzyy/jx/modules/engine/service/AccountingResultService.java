package com.hpzyy.jx.modules.engine.service;

import com.hpzyy.jx.modules.dto.response.AccountingIntermediateResultDTO;
import com.hpzyy.jx.modules.dto.response.DeptPerformanceResultDTO;

import java.util.List;

public interface AccountingResultService {
    /**
     * 获取全院或指定科室的核算结果
     * 基于 `accounting_dept_performance_result` 表查询，可关联视图 `v_dept_performance_overview`。
     */
    List<DeptPerformanceResultDTO> getDeptPerformanceResults(Integer batchId);
    DeptPerformanceResultDTO getDeptPerformanceResult(Integer deptId, Integer year, Integer month);

    /**
     * 【关键】发布核算结果
     * 1. 将科室结果状态更新为“已发布”。
     * 2. 生成全院汇总报告。
     * 3. 发布后，科室负责人可查看并进行二次分配。
     * 此操作使核算结果对下游环节（分配模块）生效。
     */
    void publishAccountingResults(Integer batchId, Integer publisherId);

    /**
     * 获取核算的中间结果，用于调试和审计
     * 查询 `accounting_intermediate_result` 表，展示分拨后收入、科室利润、系数计提金额等。
     */
    List<AccountingIntermediateResultDTO> getIntermediateResults(Integer batchId, String stepCode);
}