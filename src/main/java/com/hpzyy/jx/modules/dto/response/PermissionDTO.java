// PermissionDTO.java
package com.hpzyy.jx.modules.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 权限定义DTO
 * 用于表示具体的权限项
 */
@Data
public class PermissionDTO {
    private String permissionCode;  // 权限代码，如 "USER:CREATE"
    private String permissionName;  // 权限名称，如 "创建用户"
    private String module;          // 所属模块，如 "用户管理"
    private String description;     // 权限描述
    private Integer displayOrder;   // 显示顺序
    private Boolean isEnabled;      // 是否启用
    private LocalDateTime createdAt;
}