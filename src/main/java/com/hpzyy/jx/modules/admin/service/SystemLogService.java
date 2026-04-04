package com.hpzyy.jx.modules.admin.service;

import com.hpzyy.jx.modules.dto.query.OperationLogQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.response.PageResult;

public interface SystemLogService {
    /**
     * 分页查询系统操作日志
     */
    PageResult<OperationLogDTO> queryOperationLogs(OperationLogQuery query, PageParam pageParam);

    /**
     * （内部方法）供其他Service调用的日志记录方法
     * 通常在切面或工具类中调用，记录关键操作。
     */
    void logOperation(Integer userId, String module, String type, String description, Object data);

    class OperationLogDTO {
    }
}