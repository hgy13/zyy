// OperationLogDetailDTO.java
package com.hpzyy.jx.modules.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 操作日志详情DTO（包含更多关联信息）
 */
@Data
public class OperationLogDetailDTO {
    private Long logId;
    private Integer userId;
    private String username;
    private String employeeNumber; // 员工工号
    private String departmentName; // 所属部门
    private String roleName; // 用户角色
    private String operationModule;
    private String operationType;
    private String operationDescription;
    private String operationData;
    private String ipAddress;
    private LocalDateTime operationTime;
    private String operationResult;
    private String errorMessage;

    // 格式化后的操作数据（便于前端展示）
    private Object parsedOperationData;
}