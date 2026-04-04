package com.hpzyy.jx.modules.config.service;

import com.hpzyy.jx.modules.dto.command.ClinicalGroupRatioUpsertCommand;
import com.hpzyy.jx.modules.dto.command.DeptTypeCoefficientUpsertCommand;
import com.hpzyy.jx.modules.dto.command.HospitalCoefficientUpsertCommand;
import com.hpzyy.jx.modules.dto.command.LeaderCoefficientUpsertCommand;
import com.hpzyy.jx.modules.dto.response.ClinicalGroupRatioDTO;
import com.hpzyy.jx.modules.dto.response.DeptTypeCoefficientDTO;
import com.hpzyy.jx.modules.dto.response.HospitalCoefficientDTO;
import com.hpzyy.jx.modules.dto.response.LeaderCoefficientDTO;

import java.util.List;

public interface CoefficientRuleService {
    // ================== 院级分配系数 ==================
    /**
     * 设置院级分配系数
     * 对应 `hospital_allocation_coefficient` 表操作
     */
    HospitalCoefficientDTO setHospitalCoefficient(HospitalCoefficientUpsertCommand command);

    /**
     * 获取指定核算周期生效的院级分配系数
     * 核算引擎核心方法，将被 `fn_calc_hospital_pool_total` 函数逻辑调用
     */
    HospitalCoefficientDTO getEffectiveHospitalCoefficient(Integer year, Integer month);

    // ================== 科室类型系数 ==================
    /**
     * 配置科室类型系数（临床、医技、行政、后勤）
     * 对应 `dept_type_coefficient` 表操作
     */
    DeptTypeCoefficientDTO setDeptTypeCoefficient(DeptTypeCoefficientUpsertCommand command);

    /**
     * 获取所有科室类型在当前周期的生效系数
     */
    List<DeptTypeCoefficientDTO> getEffectiveDeptTypeCoefficients(Integer year, Integer month);

    // ================== 临床科室分组比例 ==================
    /**
     * 配置临床科室内医生组与护理组的绩效池划分比例
     * 对应 `clinical_dept_group_ratio` 表，为 `fn_split_clinical_group_pool` 函数提供数据
     */
    ClinicalGroupRatioDTO setClinicalGroupRatio(ClinicalGroupRatioUpsertCommand command);

    /**
     * 获取指定临床科室在当前周期的分组比例
     */
    ClinicalGroupRatioDTO getEffectiveClinicalGroupRatio(Integer accountingDeptId, Integer year, Integer month);

    // ================== 负责人绩效系数 ==================
    /**
     * 配置负责人（科主任/护士长/院领导）的绩效上浮比例
     * 对应 `leader_performance_coefficient` 表，为 `fn_calc_leader_quota` 函数提供规则
     */
    LeaderCoefficientDTO setLeaderCoefficient(LeaderCoefficientUpsertCommand command);

    /**
     * 获取指定角色负责人的生效系数配置
     */
    LeaderCoefficientDTO getEffectiveLeaderCoefficient(String roleType, Integer year, Integer month);
}