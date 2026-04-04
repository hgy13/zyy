package com.hpzyy.jx.modules.data.service;

import com.hpzyy.jx.modules.dto.command.AccountingPeriodCreateCommand;
import com.hpzyy.jx.modules.dto.response.AccountingPeriodDTO;

import java.util.List;

public interface AccountingPeriodService {
    /**
     * 创建核算周期（如 2025年3月）
     */
    AccountingPeriodDTO createPeriod(AccountingPeriodCreateCommand command);

    /**
     * 【关键】锁定核算周期
     * 1. 将 `period_status` 更新为“已锁定”。
     * 2. 对关联的收入、支出数据生效版本进行快照，存入 `income_data_version_snapshot` 等字段。
     * 3. 锁定后，该周期的生效数据版本将不可更改，保证核算基础数据稳定。
     * 此操作通常在数据准备完成后、启动核算前执行。
     */
    void lockAccountingPeriod(Integer periodId, Integer operatorId);

    /**
     * 解锁核算周期（谨慎操作）
     */
    void unlockAccountingPeriod(Integer periodId, Integer operatorId, String reason);

    /**
     * 获取当前或指定位月的周期信息
     */
    AccountingPeriodDTO getPeriod(Integer year, Integer month);
    List<AccountingPeriodDTO> getRecentPeriods(int count);
}