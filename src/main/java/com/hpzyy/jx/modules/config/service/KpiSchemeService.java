package com.hpzyy.jx.modules.config.service;

import com.hpzyy.jx.modules.dto.command.DeptKpiBindCommand;
import com.hpzyy.jx.modules.dto.command.KpiCalculationRuleUpsertCommand;
import com.hpzyy.jx.modules.dto.command.KpiUpsertCommand;
import com.hpzyy.jx.modules.dto.query.KpiQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.response.DeptKpiSchemeDTO;
import com.hpzyy.jx.modules.dto.response.KpiCalculationRuleDTO;
import com.hpzyy.jx.modules.dto.response.KpiDTO;
import com.hpzyy.jx.modules.dto.response.PageResult;

import java.math.BigDecimal;
import java.util.List;

public interface KpiSchemeService {
    // ================== 指标库管理 ==================
    /**
     * 创建/更新绩效指标
     */
    KpiDTO saveKpi(KpiUpsertCommand command);

    /**
     * 查询指标列表
     */
    PageResult<KpiDTO> queryKpis(KpiQuery query, PageParam pageParam);

    // ================== 指标计算规则 ==================
    /**
     * 为指标配置评分规则（线性赋值、阶梯区间等）
     * 对应 `kpi_calculation_rule` 表，为 `fn_calc_kpi_score` 函数提供计算逻辑。
     */
    KpiCalculationRuleDTO saveKpiCalculationRule(KpiCalculationRuleUpsertCommand command);

    // ================== 科室KPI方案绑定 ==================
    /**
     * 为核算部门绑定KPI指标，并设置权重、目标值
     * 对应 `accounting_dept_kpi` 表操作。这是生成科室绩效方案的核心。
     */
    void bindKpiToDept(DeptKpiBindCommand command);

    /**
     * 获取核算部门在指定周期的完整KPI考核方案
     * 用于前端方案展示和核算引擎中的KPI评分步骤（`usp_calc_kpi_score`）。
     */
    List<DeptKpiSchemeDTO> getDeptKpiScheme(Integer accountingDeptId, Integer year, Integer month);

    /**
     * 计算科室KPI总得分（聚合函数逻辑的服务层封装）
     */
    BigDecimal calculateDeptKpiTotalScore(Integer accountingDeptId, Integer year, Integer month);
}