package com.hpzyy.jx.common.utils;

import java.util.ArrayList;
import java.util.List;

/**
 * 安全工具类 - 简化版
 * <p>
 * 提供与安全相关的工具方法，不依赖Spring Security
 * </p>
 */
public class SecurityUtils {

    /**
     * 获取当前登录用户的用户名
     * 简化实现：从ThreadLocal或Session中获取
     *
     * @return 用户名，如果未登录返回null
     */
    public static String getCurrentUsername() {
        // 简化实现：这里应该从ThreadLocal、Session或其他上下文获取用户名
        // 实际项目中需要根据具体实现来修改
        return "admin"; // 默认返回admin
    }

    /**
     * 检查当前用户是否已认证
     * 简化实现：检查是否有用户名
     *
     * @return 是否已认证
     */
    public static boolean isAuthenticated() {
        String username = getCurrentUsername();
        return username != null && !username.isEmpty();
    }

    /**
     * 检查当前用户是否具有指定角色
     * 简化实现：固定返回true或根据配置判断
     *
     * @param role 角色标识
     * @return 是否具有角色
     */
    public static boolean hasRole(String role) {
        // 简化实现：默认返回true
        // 实际项目中需要根据用户实际角色判断
        return true;
    }

    /**
     * 获取当前用户ID
     * 简化实现：从用户名解析或从Session获取
     *
     * @return 用户ID，如果无法获取返回null
     */
    public static Long getCurrentUserId() {
        // 简化实现：默认返回1
        return 1L;
    }

    /**
     * 获取当前用户部门ID
     * 简化实现：固定返回默认部门
     *
     * @return 部门ID
     */
    public static Integer getCurrentDeptId() {
        // 简化实现：默认返回信息科
        return 1;
    }

    /**
     * 检查当前用户是否是管理员
     * 简化实现：通过角色判断
     *
     * @return 是否是管理员
     */
    public static boolean isAdmin() {
        return hasRole("ADMIN");
    }

    /**
     * 检查当前用户是否是院领导
     *
     * @return 是否是院领导
     */
    public static boolean isHospitalLeader() {
        return hasRole("HOSPITAL_LEADER");
    }

    /**
     * 检查当前用户是否是科主任
     *
     * @return 是否是科主任
     */
    public static boolean isDeptLeader() {
        return hasRole("DEPT_LEADER");
    }

    /**
     * 获取当前用户的角色列表
     * 简化实现：返回默认角色
     *
     * @return 角色列表
     */
    public static List<String> getCurrentRoles() {
        List<String> roles = new ArrayList<>();
        roles.add("DEPT_LEADER"); // 默认角色
        return roles;
    }

    /**
     * 获取当前用户的主要角色
     *
     * @return 主要角色
     */
    public static String getPrimaryRole() {
        List<String> roles = getCurrentRoles();
        if (roles.isEmpty()) {
            return "EMPLOYEE";
        }
        return roles.get(0);
    }

    /**
     * 模拟设置当前用户（用于测试）
     *
     * @param username 用户名
     * @param role 角色
     */
    public static void setCurrentUserForTest(String username, String role) {
        // 这个方法仅用于测试
        // 实际项目中不应该有这个方法
    }
}