// RolePermissionAssignmentDTO.java
package com.hpzyy.jx.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 角色权限分配详情DTO
 * 包含角色信息和详细的权限分配情况
 */
@Data
public class RolePermissionAssignmentDTO {
    private Integer roleId;
    private String roleCode;
    private String roleName;

    /**
     * 已分配的权限列表
     */
    private List<PermissionDTO> assignedPermissions;

    /**
     * 可用的权限列表（系统中所有可分配的权限）
     */
    private List<PermissionDTO> availablePermissions;

    /**
     * 权限分配/回收记录
     */
    private List<PermissionAssignmentLogDTO> assignmentLogs;
}