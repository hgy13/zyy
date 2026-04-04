package com.hpzyy.jx.modules.engine.service;

import com.hpzyy.jx.modules.dto.command.StepExecutionResult;
import com.hpzyy.jx.modules.dto.response.StepExecutionContext;

public interface AccountingStepExecutor {
    /**
     * 执行指定的核算步骤
     * 1. 根据步骤代码（如 `STEP_02_INCOME_ALLOC`）解析出对应的存储过程名。
     * 2. 组装存储过程调用参数（从步骤实例参数、批次上下文、中间结果表获取）。
     * 3. 调用存储过程，捕获数据库异常。
     * 4. 处理存储过程的输出参数（如 `p_message`）。
     * 5. 将需要传递的结果写入 `accounting_intermediate_result` 表。
     */
    StepExecutionResult executeStep(StepExecutionContext context);
}