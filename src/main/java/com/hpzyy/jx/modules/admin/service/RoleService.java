package com.hpzyy.jx.modules.admin.service;

import com.hpzyy.jx.modules.dto.command.RoleUpsertCommand;
import com.hpzyy.jx.modules.dto.response.RoleDetailDTO;
import com.hpzyy.jx.modules.dto.response.SystemRoleDTO;

import java.util.List;

public interface RoleService {
    /**
     * 获取所有系统角色（用于下拉框）
     */
    List<SystemRoleDTO> getAllRoles();

    /**
     * 创建或更新角色定义
     */
    SystemRoleDTO saveRole(RoleUpsertCommand command);

    /**
     * 获取角色详情及其权限配置（权限可能关联其他表或硬编码规则）
     */
    RoleDetailDTO getRoleDetail(Integer roleId);
}