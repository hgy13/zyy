package com.hpzyy.jx.modules.admin.vo;

import com.hpzyy.jx.modules.admin.dto.OperationLogDTO;

/**
 * 系统日志服务接口
 */
public interface SystemLogService {

    /**
     * 记录操作日志
     */
    void logOperation(OperationLogDTO logDTO);
}