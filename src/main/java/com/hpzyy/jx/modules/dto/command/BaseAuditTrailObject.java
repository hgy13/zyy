package com.hpzyy.jx.modules.dto.command;


import lombok.Data;
import java.time.LocalDateTime;

/**
 * 审计跟踪对象 (Audit Trail Object) 基类
 * 对应数据库表 `operation_log`
 */
@Data
public class BaseAuditTrailObject {
    /**
     * 审计记录ID (对应 operation_log.log_id)
     */
    private Long logId;

    /**
     * 操作人ID (对应 user_id，关联 user.user_id)
     */
    private Integer userId;

    /**
     * 操作模块 (对应 operation_module)
     */
    private String operationModule;

    /**
     * 操作类型 (对应 operation_type，如“CREATE_USER”)
     * 建议与 AuditOperationType 枚举配合使用
     */
    private String operationType;

    /**
     * 操作描述 (对应 operation_description)
     */
    private String operationDescription;

    /**
     * 操作相关的数据快照 (对应 operation_data, JSON格式)
     * 通常包含变更前后的数据、关联ID等信息
     */
    private String operationData;

    /**
     * 客户端IP地址 (对应 ip_address)
     */
    private String ipAddress;

    /**
     * 操作时间 (对应 operation_time)
     */
    private LocalDateTime operationTime;

    /**
     * 操作结果 (对应 operation_result)
     */
    private String operationResult; // 例如: "成功", "失败"

    /**
     * 失败时的错误信息 (对应 error_message)
     */
    private String errorMessage;
}