package com.hpzyy.jx.modules.admin.enums;

/**
 * 操作类型枚举
 */
public enum OperationType {
    CREATE,     // 创建
    UPDATE,     // 更新
    DELETE,     // 删除 (逻辑删除或物理删除)
    ENABLE,     // 启用
    DISABLE,    // 禁用
    LOCK,       // 锁定
    UNLOCK,     // 解锁
    RESET_PASSWORD, // 重置密码
    ASSIGN_ROLE,    // 分配角色
    // ... 可根据业务扩展
}
