package com.hpzyy.jx.modules.data.service;

import com.hpzyy.jx.modules.dto.command.IncomeSummaryUpsertCommand;
import com.hpzyy.jx.modules.dto.command.SetEffectiveVersionCommand;
import com.hpzyy.jx.modules.dto.query.IncomeDataQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.response.DataImportResultDTO;
import com.hpzyy.jx.modules.dto.response.DeptIncomeDataDTO;
import com.hpzyy.jx.modules.dto.response.DeptIncomeDetailDTO;
import com.hpzyy.jx.modules.dto.response.PageResult;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IncomeDataService {
    /**
     * 方式1：手工创建或更新科室收入汇总数据
     * 对应前端“手工汇总录入”。操作 `dept_income_data` 表。
     */
    DeptIncomeDataDTO createOrUpdateIncomeSummary(IncomeSummaryUpsertCommand command);

    /**
     * 方式2：导入收入明细Excel文件
     * 【关键】 对应前端“导入Excel明细”。
     * 1. 解析Excel，生成 `dept_income_detail` 记录。
     * 2. 按科室、项目类别聚合，生成或更新 `dept_income_data` 汇总记录。
     * 3. 自动生成版本号（如：`IMPORT_20250320_V1`）。
     */
    DataImportResultDTO importIncomeDetail(MultipartFile file, Integer periodId, Integer operatorId);

    /**
     * 提交收入数据版本进行审核
     * 将 `dept_income_data.approval_status` 更新为“待审核”。
     */
    void submitIncomeDataForApproval(Integer incomeDataId, Integer submitterUserId);

    /**
     * 审核收入数据（通过/驳回）
     * 财务科审核操作。更新状态，并记录审核人和意见。
     */
    void approveIncomeData(Integer incomeDataId, Integer approverUserId, String comment, boolean isApproved);

    /**
     * 【关键】设置指定收入数据版本为生效版本
     * 调用存储过程 `usp_set_data_version_effective`，确保同一科室同期只有一个生效版本。
     * 此操作权限较高，通常由财务科高级别人员执行。
     */
    void setIncomeDataVersionEffective(SetEffectiveVersionCommand command);

    /**
     * 查询科室在某个核算周期的生效收入数据
     * 核算引擎（`EngineService`）在准备数据时将调用此方法。
     */
    DeptIncomeDataDTO getEffectiveIncomeData(Integer accountingDeptId, Integer year, Integer month);

    /**
     * 查询收入数据版本列表
     */
    PageResult<DeptIncomeDataDTO> queryIncomeData(IncomeDataQuery query, PageParam pageParam);

    /**
     * 查看收入明细
     */
    List<DeptIncomeDetailDTO> getIncomeDetails(Integer incomeDataId);
}