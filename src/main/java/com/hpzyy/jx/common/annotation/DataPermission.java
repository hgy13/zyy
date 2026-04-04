package com.hpzyy.jx.common.annotation;

import java.lang.annotation.*;

/**
 * 数据权限注解
 * <p>
 * 用于在Controller方法或Service方法上标注需要进行数据权限控制。
 * 系统将根据用户的角色（如院领导、科主任等）自动过滤用户可访问的数据范围。
 * </p>
 *
 * <p><b>使用示例：</b></p>
 * <pre>{@code
 * // 在Controller方法上使用
 * @DataPermission(type = DataPermissionType.DEPT_LEADER)
 * @GetMapping("/performance/overview")
 * public ApiResponse<List<DeptPerformanceOverviewVO>> queryDeptOverview(DeptPerfQuery query) {
 *     // 该方法将自动过滤，科主任只能看到本核算部门的数据
 *     return performanceQueryService.queryDeptOverview(query);
 * }
 *
 * // 在Service方法上使用
 * @DataPermission(type = DataPermissionType.HOSPITAL_LEADER)
 * public PageResult<DeptPerformanceOverviewVO> queryDeptOverview(DeptPerfQuery query, PageParam pageParam) {
 *     // 该方法将自动过滤，院领导可查看全院数据
 *     return performanceQueryService.queryDeptOverview(query, pageParam);
 * }
 * }</pre>
 *
 * @see com.hpzyy.jx.interceptor.DataPermissionInterceptor
 * @see com.hpzyy.jx.common.aspect.DataPermissionAspect
 * @since 1.0
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DataPermission {

    /**
     * 数据权限类型
     * <p>
     * 指定当前方法或类中所有方法的数据权限控制级别。
     * 系统将根据此类型决定如何过滤数据。
     * </p>
     *
     * @return 数据权限类型，默认为按用户角色自动判断
     */
    DataPermissionType type() default DataPermissionType.AUTO;

    /**
     * 指定核算部门ID参数名称
     * <p>
     * 当数据权限控制需要基于特定核算部门时，可以指定方法参数中代表核算部门ID的参数名。
     * 系统将从该方法参数中提取核算部门ID进行权限校验。
     * </p>
     *
     * <p><b>使用示例：</b></p>
     * <pre>{@code
     * @DataPermission(type = DataPermissionType.SPECIFIC_DEPT, deptIdParam = "deptId")
     * public DeptPerformanceDetailVO getDeptPerformanceDetail(Integer deptId) {
     *     // 系统将校验当前用户是否有权限访问指定的deptId对应的数据
     *     return performanceQueryService.getDeptPerformanceDetail(deptId);
     * }
     * }</pre>
     *
     * @return 核算部门ID参数名称，默认为空字符串
     */
    String deptIdParam() default "";

    /**
     * 是否启用数据权限控制
     * <p>
     * 某些特殊情况下可能需要临时禁用数据权限控制，可以通过此属性设置。
     * 默认为true，即启用数据权限控制。
     * </p>
     *
     * @return 是否启用数据权限控制
     */
    boolean enabled() default true;

    /**
     * 数据权限控制策略
     * <p>
     * 指定数据权限的过滤策略，支持SQL拼接、内存过滤等多种方式。
     * 默认为SQL拼接，性能更优。
     * </p>
     *
     * @return 数据权限控制策略
     */
    DataPermissionStrategy strategy() default DataPermissionStrategy.SQL;

    /**
     * 权限不足时的处理方式
     * <p>
     * 指定当用户没有权限访问数据时的处理方式。
     * - THROW_EXCEPTION: 抛出权限不足异常（默认）
     * - RETURN_EMPTY: 返回空数据（如空列表、null等）
     * - RETURN_DEFAULT: 返回默认值
     * </p>
     *
     * @return 权限不足时的处理方式
     */
    PermissionDeniedAction onDenied() default PermissionDeniedAction.THROW_EXCEPTION;
}

/**
 * 数据权限类型枚举
 * <p>
 * 定义系统中支持的各种数据权限级别。
 * </p>
 */
enum DataPermissionType {

    /**
     * 自动判断（默认）
     * <p>
     * 系统根据当前用户的角色自动选择合适的数据权限级别：
     * - 院领导: HOSPITAL_LEADER
     * - 科主任: DEPT_LEADER
     * - 护士长: NURSE_LEADER
     * - 普通员工: EMPLOYEE
     * - 财务人员: FINANCE
     * - 管理员: ADMIN
     * </p>
     */
    AUTO,

    /**
     * 院领导权限
     * <p>
     * 可以查看全院所有科室的数据，无数据范围限制。
     * 对应角色：院领导
     * </p>
     */
    HOSPITAL_LEADER,

    /**
     * 科室负责人权限
     * <p>
     * 只能查看自己负责的核算部门及其子部门的数据。
     * 对应角色：科主任
     * </p>
     */
    DEPT_LEADER,

    /**
     * 护士长权限
     * <p>
     * 只能查看自己负责的护理组的数据。
     * 对应角色：护士长
     * </p>
     */
    NURSE_LEADER,

    /**
     * 普通员工权限
     * <p>
     * 只能查看自己的个人绩效数据。
     * 对应角色：医生、护士、医技、行政、后勤等普通员工
     * </p>
     */
    EMPLOYEE,

    /**
     * 财务人员权限
     * <p>
     * 可以查看所有科室的财务相关数据，但不能查看个人分配明细。
     * 对应角色：财务科
     * </p>
     */
    FINANCE,

    /**
     * 管理员权限
     * <p>
     * 可以查看所有数据，无任何限制。
     * 对应角色：系统管理员
     * </p>
     */
    ADMIN,

    /**
     * 指定部门权限
     * <p>
     * 只能查看指定的核算部门数据，需要配合{@link DataPermission#deptIdParam()}使用。
     * 适用于需要精确控制数据范围的特殊场景。
     * </p>
     */
    SPECIFIC_DEPT,

    /**
     * 自定义权限
     * <p>
     * 通过自定义的权限处理器来实现特殊的数据权限逻辑。
     * 需要实现{@link com.hpzyy.jx.common.permission.DataPermissionHandler}接口。
     * </p>
     */
    CUSTOM
}

/**
 * 数据权限控制策略枚举
 * <p>
 * 定义数据权限控制的实现方式。
 * </p>
 */
enum DataPermissionStrategy {

    /**
     * SQL拼接方式（默认）
     * <p>
     * 在数据查询时，通过拦截器修改SQL语句，添加数据权限过滤条件。
     * 优点：性能好，在数据库层面过滤
     * 缺点：实现复杂，需要解析SQL
     * </p>
     */
    SQL,

    /**
     * 内存过滤方式
     * <p>
     * 先查询出所有数据，然后在内存中进行权限过滤。
     * 优点：实现简单，不依赖SQL解析
     * 缺点：性能较差，数据量大时可能内存溢出
     * </p>
     */
    MEMORY,

    /**
     * 混合方式
     * <p>
     * 结合SQL和内存两种方式，根据数据量动态选择。
     * 小数据量使用内存过滤，大数据量使用SQL过滤。
     * </p>
     */
    HYBRID
}

/**
 * 权限不足时的处理方式枚举
 */
enum PermissionDeniedAction {

    /**
     * 抛出权限不足异常（默认）
     * <p>
     * 当用户没有权限访问数据时，抛出{@link com.hpzyy.jx.common.exception.PermissionDeniedException}
     * 前端会收到403状态码和相应的错误信息。
     * </p>
     */
    THROW_EXCEPTION,

    /**
     * 返回空数据
     * <p>
     * 当用户没有权限访问数据时，返回空数据：
     * - 列表查询：返回空列表
     * - 单条查询：返回null
     * - 分页查询：返回空分页结果
     * </p>
     */
    RETURN_EMPTY,

    /**
     * 返回默认值
     * <p>
     * 当用户没有权限访问数据时，返回预设的默认值。
     * 需要配合其他配置使用。
     * </p>
     */
    RETURN_DEFAULT
}