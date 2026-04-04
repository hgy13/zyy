// OperationLogCreateParam.java
package com.hpzyy.jx.modules.dto.command;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotNull;

/**
 * 操作日志创建参数
 * 用于SystemLogService.logOperation方法
 */
@Data
public class OperationLogCreateParam {
    @NotNull(message = "用户ID不能为空")
    private Integer userId;

    @NotNull(message = "操作模块不能为空")
    private String operationModule;

    @NotNull(message = "操作类型不能为空")
    private String operationType;

    private String operationDescription;
    private String operationData; // JSON格式
    private String ipAddress;
    private String operationResult = "成功"; // 默认成功
    private String errorMessage;
}