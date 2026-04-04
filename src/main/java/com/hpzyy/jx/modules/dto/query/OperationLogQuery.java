// OperationLogQuery.java
package com.hpzyy.jx.modules.dto.query;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 操作日志查询条件
 * 对应数据库表：operation_log
 */
@Data
public class OperationLogQuery {
    // 基础查询条件
    private Long logId;
    private Integer userId;
    private String username; // 用户名称（需关联查询user表和employee表）

    // 操作模块和类型筛选
    private String operationModule;
    private String operationType;
    private String operationDescription; // 操作描述关键词

    // 时间范围查询
    private LocalDateTime operationTimeStart;
    private LocalDateTime operationTimeEnd;

    // 操作结果筛选
    private String operationResult; // ENUM('成功', '失败')

    // IP地址筛选
    private String ipAddress;

    // 错误信息筛选
    private String errorMessageKeyword; // 错误信息关键词（仅当operationResult='失败'时有效）

    // 排序相关
    private String orderBy = "operation_time"; // 默认按操作时间排序
    private Boolean asc = false; // 默认按时间倒序（最新在前）
}