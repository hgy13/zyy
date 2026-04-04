package com.hpzyy.jx.modules.allocation.service;

import com.hpzyy.jx.modules.dto.command.TodoTaskCreateCommand;
import com.hpzyy.jx.modules.dto.response.TodoTaskDTO;

import java.util.List;

public interface TodoTaskService {
    /**
     * 获取当前用户的待办任务列表
     * 基于 `todo_task` 表查询，关联业务数据，用于前端“我的待办”列表。
     */
    List<TodoTaskDTO> getCurrentUserTodoTasks();

    /**
     * 将任务标记为“已处理”
     * 通常在用户点击处理或审核完成后调用。
     */
    void markTaskAsProcessed(Integer todoId, Integer handlerId);

    /**
     * 【内部方法】创建待办事项
     * 供 `PerformanceAllocationService.submitGroupAllocation` 和 `com.hpzyy.jx.modules.allocation.service.ApprovalProcessService` 调用，根据审核级别定义自动生成待办。
     */
    Integer createTodoTask(TodoTaskCreateCommand command);

    class KpiAchievementQuery {
    }
}