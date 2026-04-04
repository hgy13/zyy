package com.hpzyy.jx.modules.allocation.enums;

import lombok.Getter;

@Getter
public enum AuditOperationType {
    // 员工管理操作
    CREATE_EMPLOYEE("CREATE_EMPLOYEE", "创建员工"),
    UPDATE_EMPLOYEE("UPDATE_EMPLOYEE", "更新员工"),
    DELETE_EMPLOYEE("DELETE_EMPLOYEE", "删除员工"),
    TERMINATE_EMPLOYEE("TERMINATE_EMPLOYEE", "设置离职"),
    REINSTATE_EMPLOYEE("REINSTATE_EMPLOYEE", "设置返岗"),
    TRANSFER_EMPLOYEE("TRANSFER_EMPLOYEE", "员工调科"),
    VIEW_SENSITIVE_INFO("VIEW_SENSITIVE_INFO", "查看敏感信息"),

    // 用户管理操作
    CREATE_USER("CREATE_USER", "创建用户"),
    UPDATE_USER("UPDATE_USER", "更新用户"),
    DISABLE_USER("DISABLE_USER", "禁用用户"),
    RESET_PASSWORD("RESET_PASSWORD", "重置密码"),

    // 绩效核算操作
    START_ACCOUNTING("START_ACCOUNTING", "启动核算"),
    EXECUTE_ACCOUNTING_STEP("EXECUTE_ACCOUNTING_STEP", "执行核算步骤"),
    PUBLISH_RESULTS("PUBLISH_RESULTS", "发布核算结果"),

    // 分配审核操作
    SUBMIT_ALLOCATION("SUBMIT_ALLOCATION", "提交分配"),
    APPROVE_ALLOCATION("APPROVE_ALLOCATION", "审核分配"),
    REJECT_ALLOCATION("REJECT_ALLOCATION", "驳回分配"),
    RETURN_ALLOCATION("RETURN_ALLOCATION", "退回分配");

    private final String code;
    private final String name;

    AuditOperationType(String code, String name) {

    }

    public class VIEW_APPROVAL_DETAIL {
        public static String name() {
        }
    }
}