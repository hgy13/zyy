// RoleDetailDTO.java
package com.hpzyy.jx.modules.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 角色详情DTO（包含权限配置）
 * 对应数据库表：system_role_dict 及相关权限配置
 */
@Data
public class RoleDetailDTO {
    private Integer roleId;
    private String roleCode;
    private String roleName;
    private String roleDescription;
    private Integer displayOrder;
    private Boolean isEnabled;
    private LocalDateTime createdAt;
    private String remark;

    /**
     * 权限配置列表
     * 文档中提到：权限可能关联其他表或硬编码规则
     * 这里用字符串列表表示权限代码，如：["USER:CREATE", "USER:READ", "PERFORMANCE:APPROVE"]
     */
    private List<String> permissions;

    /**
     * 使用此角色的用户数量（关联查询统计）
     * 可选字段，便于前端展示角色使用情况
     */
    private Long userCount = 0L;
}