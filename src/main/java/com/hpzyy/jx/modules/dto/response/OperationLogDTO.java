// OperationLogDTO.java
package com.hpzyy.jx.modules.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 操作日志信息DTO
 * 对应数据库表：operation_log
 */
@Data
public class OperationLogDTO {
    private Long logId;
    private Integer userId;
    private String username; // 关联查询的员工姓名
    private String operationModule;
    private String operationType;
    private String operationDescription;
    private String operationData; // JSON格式的操作数据快照
    private String ipAddress;
    private LocalDateTime operationTime;
    private String operationResult; // '成功' 或 '失败'
    private String errorMessage;
}