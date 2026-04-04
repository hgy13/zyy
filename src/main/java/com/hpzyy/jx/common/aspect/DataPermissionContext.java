package com.hpzyy.jx.common.aspect;

import lombok.Data;

import java.util.List;

/**
 * 数据权限上下文
 * <p>
 * 用于存储当前用户的数据权限信息，包括用户角色、部门、可访问的数据范围等
 * 在数据权限切面中设置，在SQL拦截器或数据过滤器中读取
 * </p>
 *
 * @author 系统生成
 * @since 1.0
 */
@Data
public class DataPermissionContext {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 用户角色
     */
    private String role;

    /**
     * 部门ID
     */
    private Integer deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 数据权限范围
     */
    private DataScope dataScope;

    /**
     * 可见的部门ID列表
     * 为null表示所有部门
     */
    private List<Integer> visibleDeptIds;

    /**
     * 可见的员工ID列表
     * 为null表示所有员工
     */
    private List<Long> visibleEmployeeIds;

    /**
     * 是否只能查看自己的数据
     */
    private boolean onlySelf = false;

    /**
     * 是否包含子部门数据
     */
    private boolean includeChildren = false;

    /**
     * 自定义SQL条件
     */
    private String customSqlCondition;

    /**
     * 数据权限范围枚举
     */
    public enum DataScope {
        /**
         * 所有数据权限
         */
        ALL("all_data"),

        /**
         * 本部门及以下数据权限
         */
        DEPT_AND_CHILDREN("dept_and_children"),

        /**
         * 本部门数据权限
         */
        DEPT("dept_only"),

        /**
         * 仅本人数据权限
         */
        SELF("self_only"),

        /**
         * 财务数据权限
         */
        FINANCE("finance_data"),

        /**
         * 自定义数据权限
         */
        CUSTOM("custom_data");

        private final String value;

        DataScope(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        /**
         * 根据字符串值获取枚举
         */
        public static DataScope fromValue(String value) {
            for (DataScope scope : DataScope.values()) {
                if (scope.value.equals(value)) {
                    return scope;
                }
            }
            return SELF; // 默认返回仅本人权限
        }
    }

    /**
     * 检查是否有指定部门的权限
     */
    public boolean hasDeptPermission(Integer deptId) {
        if (deptId == null) {
            return false;
        }

        // 所有数据权限
        if (dataScope == DataScope.ALL) {
            return true;
        }

        // 本部门及以下权限
        if (dataScope == DataScope.DEPT_AND_CHILDREN) {
            if (this.deptId != null && this.deptId.equals(deptId)) {
                return true;
            }
            // TODO: 检查是否是子部门
            return false;
        }

        // 本部门权限
        if (dataScope == DataScope.DEPT) {
            return this.deptId != null && this.deptId.equals(deptId);
        }

        // 仅本人权限
        if (dataScope == DataScope.SELF) {
            return false; // 部门级别的权限对仅本人权限不可见
        }

        // 自定义权限
        if (dataScope == DataScope.CUSTOM) {
            if (visibleDeptIds != null) {
                return visibleDeptIds.contains(deptId);
            }
        }

        return false;
    }

    /**
     * 检查是否有指定员工的权限
     */
    public boolean hasEmployeePermission(Long employeeId) {
        if (employeeId == null) {
            return false;
        }

        // 所有数据权限
        if (dataScope == DataScope.ALL) {
            return true;
        }

        // 仅本人权限
        if (dataScope == DataScope.SELF) {
            return userId != null && userId.equals(employeeId);
        }

        // 自定义权限
        if (dataScope == DataScope.CUSTOM) {
            if (visibleEmployeeIds != null) {
                return visibleEmployeeIds.contains(employeeId);
            }
        }

        // 其他权限类型（部门级别）对员工数据默认有权限
        return true;
    }

    /**
     * 生成SQL过滤条件
     */
    public String toSqlCondition(String deptAlias, String employeeAlias) {
        StringBuilder condition = new StringBuilder();

        switch (dataScope) {
            case ALL:
                // 不需要添加条件
                break;

            case DEPT_AND_CHILDREN:
                if (deptId != null) {
                    condition.append(" AND (")
                            .append(deptAlias).append(" = ").append(deptId)
                            .append(" OR ").append(deptAlias)
                            .append(" IN (SELECT id FROM sys_dept WHERE FIND_IN_SET(")
                            .append(deptId).append(", ancestors)))");
                }
                break;

            case DEPT:
                if (deptId != null) {
                    condition.append(" AND ").append(deptAlias).append(" = ").append(deptId);
                }
                break;

            case SELF:
                if (userId != null && employeeAlias != null) {
                    condition.append(" AND ").append(employeeAlias).append(" = ").append(userId);
                }
                break;

            case FINANCE:
                // 财务数据权限：只能查看财务相关的字段
                condition.append(" AND (is_finance = 1 OR data_type = 'FINANCE')");
                break;

            case CUSTOM:
                if (customSqlCondition != null && !customSqlCondition.isEmpty()) {
                    condition.append(" AND ").append(customSqlCondition);
                } else if (visibleDeptIds != null && !visibleDeptIds.isEmpty()) {
                    condition.append(" AND ").append(deptAlias)
                            .append(" IN (").append(String.join(",", visibleDeptIds.stream()
                                    .map(String::valueOf)
                                    .toArray(String[]::new)))
                            .append(")");
                } else if (visibleEmployeeIds != null && !visibleEmployeeIds.isEmpty()) {
                    condition.append(" AND ").append(employeeAlias)
                            .append(" IN (").append(String.join(",", visibleEmployeeIds.stream()
                                    .map(String::valueOf)
                                    .toArray(String[]::new)))
                            .append(")");
                }
                break;
        }

        return condition.length() > 0 ? condition.substring(4) : "1=1";
    }

    /**
     * 生成简化的SQL条件（不带别名）
     */
    public String toSimpleSqlCondition() {
        return toSqlCondition("dept_id", "create_by");
    }

    /**
     * 获取数据范围描述
     */
    public String getScopeDescription() {
        switch (dataScope) {
            case ALL:
                return "所有数据权限";
            case DEPT_AND_CHILDREN:
                return "本部门及以下数据权限";
            case DEPT:
                return "本部门数据权限";
            case SELF:
                return "仅本人数据权限";
            case FINANCE:
                return "财务数据权限";
            case CUSTOM:
                return "自定义数据权限";
            default:
                return "未知数据权限";
        }
    }
}