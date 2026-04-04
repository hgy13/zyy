package com.hpzyy.jx.modules.config.service;

import com.hpzyy.jx.modules.dto.command.AccountingProcessUpsertCommand;
import com.hpzyy.jx.modules.dto.command.ApprovalProcessUpsertCommand;
import com.hpzyy.jx.modules.dto.response.AccountingProcessDefinitionDTO;
import com.hpzyy.jx.modules.dto.response.ApprovalProcessDefinitionDTO;

import java.util.List;

public interface ProcessConfigService {
    // ================== 核算流程引擎配置 ==================
    /**
     * 创建或更新一个完整的核算流程模板（如“临床科室月度核算”）
     * 涉及主表 `accounting_process_definition` 和关系表 `accounting_process_step_binding` 的更新。
     */
    AccountingProcessDefinitionDTO saveAccountingProcess(AccountingProcessUpsertCommand command);

    /**
     * 获取核算流程定义详情，包含其所有步骤
     */
    AccountingProcessDefinitionDTO getAccountingProcessDetail(String processCode);

    /**
     * 获取所有启用的核算流程模板（用于前端下拉框）
     */
    List<AccountingProcessDefinitionDTO> getEnabledAccountingProcesses();

    // ================== 审核流程配置 ==================
    /**
     * 创建或更新一个审核流程（如“绩效分配审核”）
     * 涉及主表 `approval_process_definition` 和子表 `approval_level_definition` 的更新。
     */
    ApprovalProcessDefinitionDTO saveApprovalProcess(ApprovalProcessUpsertCommand command);

    /**
     * 根据业务类型获取审核流程定义
     * 分配服务（`AllocationService`）提交审核时将调用此方法。
     */
    ApprovalProcessDefinitionDTO getApprovalProcessByType(String businessType);
}