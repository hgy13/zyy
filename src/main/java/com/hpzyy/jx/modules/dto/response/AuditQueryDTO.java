package com.hpzyy.jx.modules.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 审计日志查询参数
 */
@Data
public class AuditQueryDTO {
    /**
     * 操作模块
     */
    private String operationModule;
    /**
     * 操作类型
     */
    private String operationType;
    /**
     * 操作人ID
     */
    private Integer userId;
    /**
     * 操作结果
     */
    private String operationResult;
    /**
     * 关联的实体ID (从 operation_data JSON 中解析)
     */
    private Integer entityId;
    /**
     * 实体类型 (从 operation_data JSON 中解析)
     */
    private String entityType;
    /**
     * 操作时间范围 - 开始
     */
    private LocalDateTime operationTimeStart;
    /**
     * 操作时间范围 - 结束
     */
    private LocalDateTime operationTimeEnd;
}