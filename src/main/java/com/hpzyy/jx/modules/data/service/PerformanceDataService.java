package com.hpzyy.jx.modules.data.service;

import com.hpzyy.jx.modules.dto.command.PerformanceDataSubmitCommand;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.query.PageResult;
import com.hpzyy.jx.modules.dto.query.PerformanceDataQuery;
import com.hpzyy.jx.service.Data.PerformanceDataDTO;

import java.util.List;

public interface PerformanceDataService {
    /**
     * 手工录入或导入绩效数据（如门诊量、满意度得分等KPI实际值）
     * 数据将进入 `performance_data` 表，状态为“待审核”。
     */
    PerformanceDataDTO submitPerformanceData(PerformanceDataSubmitCommand command);

    /**
     * 批量审核绩效数据
     * 财务科或医务科对上报的KPI数据进行批量审核操作。
     */
    void batchApprovePerformanceData(List<Integer> dataIds, Integer approverUserId, String comment, boolean isApproved);

    /**
     * 获取指定科室、指标、周期的已审核绩效数据
     * 用于KPI评分步骤（`usp_calc_kpi_score`）和前端看板。
     */
    PerformanceDataDTO getApprovedPerformanceData(Integer accountingDeptId, Integer kpiId, Integer year, Integer month);

    /**
     * 查询绩效数据
     */
    PageResult<PerformanceDataDTO> queryPerformanceData(PerformanceDataQuery query, PageParam pageParam);
}