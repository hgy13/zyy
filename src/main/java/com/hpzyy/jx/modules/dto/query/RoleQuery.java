// RoleQuery.java
package com.hpzyy.jx.modules.dto.query;

import lombok.Data;

/**
 * 角色查询条件
 */
@Data
public class RoleQuery {
    private String roleCode;
    private String roleName;
    private Boolean isEnabled;
    private String remarkKeyword; // 备注关键词搜索
}