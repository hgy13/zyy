package com.hpzyy.jx.modules.dto.response;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 认证用户信息DTO
 */
@Data
public class AuthenticatedUserDTO {
    private Integer userId;
    private String username;
    private String token;
    private LocalDateTime loginTime;
    private LocalDateTime tokenExpireTime;

    // 员工信息
    private Integer employeeId;
    private String employeeName;
    private String employeeNumber;
    private String departmentName;

    // 角色和权限
    private Integer roleId;
    private String roleName;
    private List<String> permissions;

    // 用户状态
    private Boolean isActive;
    private Boolean isLocked;
    private Integer loginFailCount;

    // 登录信息
    private String loginIp;
    private String browser;
    private String os;
}