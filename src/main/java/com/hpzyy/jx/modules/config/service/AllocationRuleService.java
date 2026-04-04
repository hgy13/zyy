package com.hpzyy.jx.modules.config.service;

import com.hpzyy.jx.modules.dto.response.InterDeptAllocationRuleDTO;
import com.hpzyy.jx.modules.dto.command.ClinicalBusinessRuleUpsertCommand;
import com.hpzyy.jx.modules.dto.command.InterDeptAllocationRuleUpsertCommand;
import com.hpzyy.jx.modules.dto.command.ItemProfitRuleUpsertCommand;
import com.hpzyy.jx.modules.dto.response.ClinicalBusinessRuleDTO;
import com.hpzyy.jx.modules.dto.response.ItemProfitRuleDTO;

import java.time.LocalDate;

public interface AllocationRuleService {
    // ================== 科室间分拨规则 ==================
    /**
     * 配置科室间协作收入的分拨比例（如：手术费在麻醉科与手术科室间的分配）
     * 对应 `inter_dept_allocation_rule` 表，是收入分拨计算（`usp_calc_income_allocation`）的核心依据。
     */
    InterDeptAllocationRuleDTO saveInterDeptAllocationRule(InterDeptAllocationRuleUpsertCommand command);

    /**
     * 查询适用于某类项目、某执行科室的分拨规则
     */
    InterDeptAllocationRuleDTO getInterDeptRule(String sourceItemType, String executingDeptRole, LocalDate date);

    // ================== 项目利润提成规则 ==================
    /**
     * 配置项目利润的绩效提成比例（如：中草药利润的8%）
     * 对应 `item_profit_commission_rule` 表，为 `fn_calc_item_commission` 函数提供规则。
     */
    ItemProfitRuleDTO saveItemProfitRule(ItemProfitRuleUpsertCommand command);

    /**
     * 获取指定项目类别的生效提成规则
     */
    ItemProfitRuleDTO getEffectiveItemProfitRule(String itemCategory, LocalDate date);

    // ================== 临床业务绩效规则 ==================
    /**
     * 配置医生/护士的临床业务提成规则
     * 对应 `clinical_business_rule` 表，是个人“临床业务绩效”的计算依据。
     */
    ClinicalBusinessRuleDTO saveClinicalBusinessRule(ClinicalBusinessRuleUpsertCommand command);

    /**
     * 获取指定角色、项目类别的临床业务规则
     */
    ClinicalBusinessRuleDTO getEffectiveClinicalBusinessRule(String role, String itemCategory, LocalDate date);
}