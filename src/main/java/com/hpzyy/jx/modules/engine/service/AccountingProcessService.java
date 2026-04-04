package com.hpzyy.jx.modules.engine.service;

import com.hpzyy.jx.modules.dto.command.AccountingProcessStartCommand;
import com.hpzyy.jx.modules.dto.query.AccountingBatchQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.response.AccountingBatchDTO;
import com.hpzyy.jx.modules.dto.response.AccountingBatchDetailDTO;
import com.hpzyy.jx.modules.dto.response.PageResult;

public interface AccountingProcessService {
    /**
     * 【核心】启动一个核算流程实例
     * 1. 校验核算周期是否可锁定、数据是否就绪。
     * 2. 调用存储过程 `usp_prepare_calc_data`，创建核算批次，锁定数据版本。
     * 3. 根据流程定义，生成初始步骤实例。
     * 4. 提交异步任务执行后续步骤。
     * 对应前端“发起全院核算”。
     */
    Integer startAccountingProcess(AccountingProcessStartCommand command);

    /**
     * 执行下一个（或指定）核算步骤
     * 【内部方法，通常由异步执行器调用】
     * 1. 从批次中获取状态为“未开始”或“失败”的下一步骤实例。
     * 2. 根据 `step_def_id` 找到对应的存储过程名（如 `usp_calc_income_allocation`）。
     * 3. 通过 JdbcTemplate 调用存储过程，传入批次ID等参数。
     * 4. 更新步骤实例状态（成功/失败）、记录输出和错误信息。
     * 5. 若成功，触发后续步骤；若失败，更新批次状态，并发出告警。
     */
    void executeNextStep(Integer batchId);

    /**
     * 手动重试失败的步骤
     * 前端监控界面提供“重试”按钮，调用此方法。
     */
    void retryStep(Integer stepInstanceId, Integer operatorId);

    /**
     * 取消进行中的核算任务
     */
    void cancelAccountingBatch(Integer batchId, Integer operatorId, String reason);

    /**
     * 查询核算批次详情
     * 返回批次信息、关联的步骤实例列表、关键中间结果。
     */
    AccountingBatchDetailDTO getAccountingBatchDetail(Integer batchId);

    /**
     * 分页查询核算历史
     */
    PageResult<AccountingBatchDTO> queryAccountingBatches(AccountingBatchQuery query, PageParam pageParam);
}