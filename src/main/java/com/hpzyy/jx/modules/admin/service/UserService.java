package com.hpzyy.jx.modules.admin.service;

import com.hpzyy.jx.modules.dto.command.UserCreateCommand;
import com.hpzyy.jx.modules.dto.command.UserUpdateCommand;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.query.UserQuery;
import com.hpzyy.jx.modules.dto.response.AuthenticatedUserDTO;
import com.hpzyy.jx.modules.dto.response.PageResult;
import com.hpzyy.jx.modules.dto.response.UserDTO;

public interface UserService {
    /**
     * 创建用户账户
     * @param command 包含用户名、密码、关联员工ID、角色ID等信息
     */
    UserDTO createUser(UserCreateCommand command);

    /**
     * 更新用户信息（如角色、有效期）
     */
    void updateUser(UserUpdateCommand command);

    /**
     * 启用/禁用用户账户
     */
    void toggleUserStatus(Integer userId, boolean isActive, String reason);

    /**
     * 重置用户密码
     */
    void resetPassword(Integer userId, String newPasswordHash);

    /**
     * 分页查询用户列表
     */
    PageResult<UserDTO> queryUsers(UserQuery query, PageParam pageParam);

    /**
     * 用户登录认证
     * @return 认证成功的用户信息（包含角色、权限等）
     */
    AuthenticatedUserDTO authenticate(String username, String password);
}