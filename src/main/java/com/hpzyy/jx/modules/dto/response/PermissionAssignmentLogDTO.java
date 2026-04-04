// PermissionAssignmentLogDTO.java
package com.hpzyy.jx.modules.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 权限分配记录DTO
 * 用于记录权限分配/回收的操作历史
 */
@Data
public class PermissionAssignmentLogDTO {
    private Integer logId;
    private Integer roleId;
    private String permissionCode;
    private String operationType;  // "ASSIGN" 或 "REVOKE"
    private Integer operatorId;
    private String operatorName;
    private LocalDateTime operationTime;
    private String remark;
}