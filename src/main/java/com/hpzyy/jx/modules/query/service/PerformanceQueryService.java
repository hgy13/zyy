package com.hpzyy.jx.modules.query.service;

import com.hpzyy.jx.modules.dto.command.*;
import com.hpzyy.jx.modules.dto.query.DateRangeQuery;
import com.hpzyy.jx.modules.dto.query.DeptOverviewQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.query.PerformanceHistoryQuery;
import com.hpzyy.jx.modules.dto.response.PageResult;

public interface PerformanceQueryService {
    // ================== 院领导视图 ==================
    /**
     * 院领导全景仪表盘：查询全院及各科室绩效概览
     * 直接查询视图 `v_dept_performance_overview`，可按科室类型、核算状态筛选。
     * 返回数据用于前端综合看板，支持穿透查询。
     */
    PageResult<DeptPerformanceOverviewVO> getDeptOverviewForLeader(DeptOverviewQuery query, PageParam pageParam);

    /**
     * 院领导穿透查询：查看指定科室的详细绩效构成与个人分配明细
     * 1. 调用 `getDeptPerformanceDetail`。
     * 2. 调用 `getDeptDoctorAllocations` 和 `getDeptNurseAllocations`。
     */
    DeptDrillDownVO drillDownDeptPerformance(Integer accountingDeptId, Integer year, Integer month);

    // ================== 科室负责人视图 ==================
    /**
     * 科室负责人视图：查看本科室历史绩效趋势与构成分析
     * 1. 基于当前用户身份，确定其管理的核算科室。
     * 2. 查询 `v_dept_performance_overview` 中该科室的历史数据，用于生成趋势图。
     * 3. 关联 `v_kpi_actual_vs_target` 查看KPI完成情况。
     */
    DeptTrendAnalysisVO getDeptTrendAnalysis(Integer accountingDeptId, DateRangeQuery query);

    // ================== 个人绩效查询 ==================
    /**
     * 员工个人绩效查询：查询本人历史各期绩效明细
     * 直接查询视图 `v_individual_performance_summary`，按员工ID和周期筛选。
     * 返回“绩效构成”字段的解析列表（职务绩效、临床业务绩效等）。
     */
    PageResult<IndividualPerformanceVO> getIndividualPerformanceHistory(Integer employeeId, PerformanceHistoryQuery query, PageParam pageParam);

    /**
     * 获取个人单期绩效发放详情
     * 更详细的查询，可能关联 `individual_performance_allocation` 表获取每条分配记录。
     */
    IndividualPerformanceDetailVO getIndividualPerformanceDetail(Integer employeeId, Integer year, Integer month);
}