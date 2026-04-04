package com.hpzyy.jx.modules.admin.service;

import com.hpzyy.jx.common.SystemLogService;
import com.hpzyy.jx.modules.admin.dto.OperationLogDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 系统日志服务实现
 */
@Service
@Slf4j
public class SystemLogServiceImpl implements SystemLogService {

    @Override
    public void logOperation(OperationLogDTO logDTO) {
        // 这里可以将日志保存到数据库
        // 暂时先打印到控制台
        log.info("操作日志: {}", logDTO);

        // 实际的保存逻辑：
        // 1. 创建OperationLog实体对象
        // 2. 设置属性值
        // 3. 调用DAO层保存到数据库
    }
}