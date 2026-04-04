package com.hpzyy.jx.common;



/**
 * 数据权限上下文持有器
 * <p>
 * 使用ThreadLocal存储数据权限上下文，确保线程安全
 * </p>
 *
 * @author 系统生成
 * @since 1.0
 */
public class DataPermissionContextHolder {

    private static final ThreadLocal<com.hpzyy.jx.common.aspect.DataPermissionContext> CONTEXT_HOLDER =
            new ThreadLocal<>();

    /**
     * 设置数据权限上下文
     */
    public static void setContext(com.hpzyy.jx.common.aspect.DataPermissionContext context) {
        CONTEXT_HOLDER.set(context);
    }

    /**
     * 获取数据权限上下文
     */
    public static com.hpzyy.jx.common.aspect.DataPermissionContext getContext() {
        return CONTEXT_HOLDER.get();
    }

    /**
     * 清理数据权限上下文
     */
    public static void clearContext() {
        CONTEXT_HOLDER.remove();
    }

    /**
     * 获取当前用户ID
     */
    public static Long getCurrentUserId() {
        com.hpzyy.jx.common.aspect.DataPermissionContext context = getContext();
        return context != null ? context.getUserId() : null;
    }

    /**
     * 获取当前用户部门ID
     */
    public static Integer getCurrentDeptId() {
        com.hpzyy.jx.common.aspect.DataPermissionContext context = getContext();
        return context != null ? context.getDeptId() : null;
    }

    /**
     * 获取当前用户角色
     */
    public static String getCurrentRole() {
        com.hpzyy.jx.common.aspect.DataPermissionContext context = getContext();
        return context != null ? context.getRole() : null;
    }

    /**
     * 获取数据权限范围
     */
    public static com.hpzyy.jx.common.aspect.DataPermissionContext.DataScope getDataScope() {
        com.hpzyy.jx.common.aspect.DataPermissionContext context = getContext();
        return context != null ? context.getDataScope() :
                com.hpzyy.jx.common.aspect.DataPermissionContext.DataScope.SELF;
    }

    /**
     * 获取SQL过滤条件
     */
    public static String getSqlCondition(String deptAlias, String employeeAlias) {
        com.hpzyy.jx.common.aspect.DataPermissionContext context = getContext();
        if (context != null) {
            return context.toSqlCondition(deptAlias, employeeAlias);
        }
        return "1=1";
    }
}