package com.hpzyy.jx.modules.dto.command;

import com.hpzyy.jx.modules.admin.EntityType;
import com.hpzyy.jx.modules.admin.OperationType;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 审计跟踪对象 (Audit Trail Object) 基类
 * 记录数据创建、更新、状态变更等操作的完整信息。
 */
@Data
public class AuditTrailObject {
    /**
     * 审计记录ID (对应 operation_log.log_id 或自增主键)
     */
    private Long auditId;

    /**
     * 操作类型
     * @see OperationType
     */
    private OperationType operationType;

    /**
     * 操作目标实体类型
     * @see EntityType
     */
    private EntityType entityType;

    /**
     * 目标实体的业务主键 (例如: user_id, employee_id, role_id)
     */
    private Integer entityId;

    /**
     * 变更前的数据快照 (JSON格式)
     */
    private String beforeSnapshot;

    /**
     * 变更后的数据快照 (JSON格式)
     */
    private String afterSnapshot;

    /**
     * 操作人ID (关联 user.user_id)
     */
    private Integer operatorId;

    /**
     * 操作人姓名 (冗余，避免频繁连表查询)
     */
    private String operatorName;

    /**
     * 操作时间
     */
    private LocalDateTime operationTime;

    /**
     * 操作描述
     */
    private String operationDescription;

    /**
     * 操作结果
     */
    private String operationResult; // 例如: "成功", "失败"

    /**
     * 关联的业务ID (例如: 触发此次数据变更的审批单ID、核算批次ID等，可选)
     */
    private String relatedBusinessId;

    /**
     * 客户端IP地址
     */
    private String ipAddress;
}