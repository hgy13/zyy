package com.hpzyy.jx.modules.data.service;

import com.hpzyy.jx.modules.dto.command.ExpenseSummaryUpsertCommand;
import com.hpzyy.jx.modules.dto.command.SetEffectiveVersionCommand;
import com.hpzyy.jx.modules.dto.query.ExpenseDataQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.response.DataImportResultDTO;
import com.hpzyy.jx.modules.dto.response.DeptExpenseDataDTO;
import com.hpzyy.jx.modules.dto.response.PageResult;
import org.springframework.web.multipart.MultipartFile;

public interface ExpenseDataService {
    // 方法与 com.hpzyy.jx.modules.data.service.IncomeDataService 类似，但对象为支出
    DeptExpenseDataDTO createOrUpdateExpenseSummary(ExpenseSummaryUpsertCommand command);
    DataImportResultDTO importExpenseDetail(MultipartFile file, Integer periodId, Integer operatorId);
    void submitExpenseDataForApproval(Integer expenseDataId, Integer submitterUserId);
    void approveExpenseData(Integer expenseDataId, Integer approverUserId, String comment, boolean isApproved);
    void setExpenseDataVersionEffective(SetEffectiveVersionCommand command);
    DeptExpenseDataDTO getEffectiveExpenseData(Integer accountingDeptId, Integer year, Integer month);
    PageResult<DeptExpenseDataDTO> queryExpenseData(ExpenseDataQuery query, PageParam pageParam);
}