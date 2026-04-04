package com.hpzyy.jx.common.exception;

/**
 * 权限不足异常
 * <p>
 * 当用户没有权限访问数据时抛出此异常
 * </p>
 *
 * @author 系统生成
 * @since 1.0
 */
public class PermissionDeniedException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * 错误码
     */
    private final String code;

    /**
     * 构造方法
     *
     * @param message 错误信息
     */
    public PermissionDeniedException(String message) {
        super(message);
        this.code = "403";
    }

    /**
     * 构造方法
     *
     * @param code 错误码
     * @param message 错误信息
     */
    public PermissionDeniedException(String code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 构造方法
     *
     * @param message 错误信息
     * @param cause 原因异常
     */
    public PermissionDeniedException(String message, Throwable cause) {
        super(message, cause);
        this.code = "403";
    }

    /**
     * 构造方法
     *
     * @param code 错误码
     * @param message 错误信息
     * @param cause 原因异常
     */
    public PermissionDeniedException(String code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }

    /**
     * 获取错误码
     *
     * @return 错误码
     */
    public String getCode() {
        return code;
    }

    /**
     * 创建院领导权限不足异常
     */
    public static PermissionDeniedException hospitalLeaderPermissionDenied() {
        return new PermissionDeniedException("PERMISSION_DENIED_001", "您没有院领导权限，无法查看全院数据");
    }

    /**
     * 创建科室负责人权限不足异常
     */
    public static PermissionDeniedException deptLeaderPermissionDenied() {
        return new PermissionDeniedException("PERMISSION_DENIED_002", "您没有科室负责人权限，无法查看该科室数据");
    }

    /**
     * 创建护士长权限不足异常
     */
    public static PermissionDeniedException nurseLeaderPermissionDenied() {
        return new PermissionDeniedException("PERMISSION_DENIED_003", "您没有护士长权限，无法查看护理组数据");
    }

    /**
     * 创建普通员工权限不足异常
     */
    public static PermissionDeniedException employeePermissionDenied() {
        return new PermissionDeniedException("PERMISSION_DENIED_004", "您只能查看自己的个人数据");
    }

    /**
     * 创建财务人员权限不足异常
     */
    public static PermissionDeniedException financePermissionDenied() {
        return new PermissionDeniedException("PERMISSION_DENIED_005", "您没有财务权限，无法查看财务数据");
    }

    /**
     * 创建指定部门权限不足异常
     */
    public static PermissionDeniedException specificDeptPermissionDenied(Integer deptId) {
        return new PermissionDeniedException("PERMISSION_DENIED_006",
                String.format("您没有权限访问核算部门ID为%d的数据", deptId));
    }

    /**
     * 创建通用权限不足异常
     */
    public static PermissionDeniedException commonPermissionDenied(String resource) {
        return new PermissionDeniedException("PERMISSION_DENIED_007",
                String.format("您没有权限访问%s", resource));
    }
}