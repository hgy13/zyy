package com.hpzyy.jx.dto.command;

import com.hpzyy.jx.dto.command.*;
import com.hpzyy.jx.dto.response.EmployeeDTO;
import com.hpzyy.jx.dto.response.EmployeeDetailDTO;
import com.hpzyy.jx.enums.AuditEntityType;
import com.hpzyy.jx.enums.AuditOperationType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理审计跟踪对象
 * 专门用于记录 EmployeeService 相关操作的审计信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class EmployeeAuditTrailObject extends BaseAuditTrailObject {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public EmployeeAuditTrailObject() {
        // 设置默认的操作模块
        this.setOperationModule("员工管理");
    }

    /**
     * 构建“创建员工”的审计对象
     * @param command 创建命令
     * @param createdEmployee 创建成功的员工DTO
     * @param operatorId 操作人ID
     * @return EmployeeAuditTrailObject
     */
    public static EmployeeAuditTrailObject buildForCreate(EmployeeCreateCommand command, EmployeeDTO createdEmployee, Integer operatorId) {
        EmployeeAuditTrailObject ato = new EmployeeAuditTrailObject();
        ato.setOperationType(AuditOperationType.CREATE_EMPLOYEE.name());
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.EMPLOYEE.name());
        operationData.put("entityId", createdEmployee.getEmployeeId());

        // 创建操作，变更前为空
        operationData.putNull("beforeSnapshot");

        // 变更后的数据
        ObjectNode afterNode = objectMapper.valueToTree(createdEmployee);
        operationData.set("afterSnapshot", afterNode);

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        String desc = String.format("创建员工档案，工号: [%s]，姓名: [%s]，岗位类别: [%s]",
                createdEmployee.getEmployeeNumber(),
                createdEmployee.getName(),
                createdEmployee.getPositionCategory());
        ato.setOperationDescription(desc);
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建“更新员工基本信息”的审计对象
     * @param employeeId 被更新的员工ID
     * @param command 更新命令
     * @param beforeEmployee 更新前的员工信息快照
     * @param afterEmployee 更新后的员工信息快照
     * @param operatorId 操作人ID
     * @return EmployeeAuditTrailObject
     */
    public static EmployeeAuditTrailObject buildForUpdate(Integer employeeId, EmployeeUpdateCommand command,
                                                          EmployeeDTO beforeEmployee, EmployeeDTO afterEmployee,
                                                          Integer operatorId) {
        EmployeeAuditTrailObject ato = new EmployeeAuditTrailObject();
        ato.setOperationType(AuditOperationType.UPDATE_EMPLOYEE.name());
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.EMPLOYEE.name());
        operationData.put("entityId", employeeId);

        // 变更前的数据
        ObjectNode beforeNode = objectMapper.valueToTree(beforeEmployee);
        operationData.set("beforeSnapshot", beforeNode);

        // 变更后的数据
        ObjectNode afterNode = objectMapper.valueToTree(afterEmployee);
        operationData.set("afterSnapshot", afterNode);

        // 记录变更的字段
        Map<String, Object> changedFields = new HashMap<>();
        if (command.getName() != null && !command.getName().equals(beforeEmployee.getName())) {
            changedFields.put("name", Map.of("from", beforeEmployee.getName(), "to", command.getName()));
        }
        if (command.getGender() != null && command.getGender() != beforeEmployee.getGender()) {
            changedFields.put("gender", Map.of("from", beforeEmployee.getGender(), "to", command.getGender()));
        }
        if (command.getPositionCategory() != null && command.getPositionCategory() != beforeEmployee.getPositionCategory()) {
            changedFields.put("positionCategory", Map.of("from", beforeEmployee.getPositionCategory(), "to", command.getPositionCategory()));
        }
        if (command.getHireDate() != null && !command.getHireDate().equals(beforeEmployee.getHireDate())) {
            changedFields.put("hireDate", Map.of("from", beforeEmployee.getHireDate(), "to", command.getHireDate()));
        }

        operationData.set("changedFields", objectMapper.valueToTree(changedFields));

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        StringBuilder descBuilder = new StringBuilder("更新员工基本信息");
        if (!changedFields.isEmpty()) {
            descBuilder.append("，变更字段: ").append(changedFields.keySet());
        }
        ato.setOperationDescription(descBuilder.toString());
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建“设置员工离职/返岗”的审计对象
     * @param employeeId 员工ID
     * @param terminationTime 离职时间（null表示返岗）
     * @param remark 备注
     * @param beforeEmployee 操作前的员工信息
     * @param afterEmployee 操作后的员工信息
     * @param operatorId 操作人ID
     * @return EmployeeAuditTrailObject
     */
    public static EmployeeAuditTrailObject buildForTerminationStatus(Integer employeeId, LocalDateTime terminationTime,
                                                                     String remark, EmployeeDTO beforeEmployee,
                                                                     EmployeeDTO afterEmployee, Integer operatorId) {
        EmployeeAuditTrailObject ato = new EmployeeAuditTrailObject();

        // 根据terminationTime判断是离职还是返岗
        AuditOperationType opType = (terminationTime == null) ?
                AuditOperationType.REINSTATE_EMPLOYEE : AuditOperationType.TERMINATE_EMPLOYEE;

        ato.setOperationType(opType.name());
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.EMPLOYEE.name());
        operationData.put("entityId", employeeId);

        ObjectNode beforeNode = objectMapper.valueToTree(beforeEmployee);
        operationData.set("beforeSnapshot", beforeNode);

        ObjectNode afterNode = objectMapper.valueToTree(afterEmployee);
        operationData.set("afterSnapshot", afterNode);

        // 记录操作详情
        operationData.put("terminationTime", terminationTime != null ? terminationTime.toString() : null);
        operationData.put("remark", remark);
        operationData.put("newStatus", afterEmployee.getIsActive() ? "在职" : "离职");

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        String action = (terminationTime == null) ? "返岗" : "离职";
        String desc = String.format("设置员工%s，员工ID: [%d]，工号: [%s]，姓名: [%s]，备注: %s",
                action, employeeId, beforeEmployee.getEmployeeNumber(), beforeEmployee.getName(), remark);
        ato.setOperationDescription(desc);
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建“员工调科”的审计对象
     * @param command 调科命令
     * @param beforeDetail 调科前的员工详情（包含科室归属）
     * @param afterDetail 调科后的员工详情（包含科室归属）
     * @param operatorId 操作人ID
     * @return EmployeeAuditTrailObject
     */
    public static EmployeeAuditTrailObject buildForTransfer(EmployeeTransferCommand command,
                                                            EmployeeDetailDTO beforeDetail,
                                                            EmployeeDetailDTO afterDetail,
                                                            Integer operatorId) {
        EmployeeAuditTrailObject ato = new EmployeeAuditTrailObject();
        ato.setOperationType(AuditOperationType.TRANSFER_EMPLOYEE.name());
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.EMPLOYEE.name());
        operationData.put("entityId", command.getEmployeeId());

        // 记录调科详情
        operationData.put("transferDate", command.getTransferDate().toString());
        operationData.put("effectiveDate", command.getEffectiveDate().toString());
        operationData.put("transferType", command.getTransferType().name());
        operationData.put("newAccountingDeptId", command.getNewAccountingDeptId());
        operationData.put("transferDocumentNumber", command.getTransferDocumentNumber());
        operationData.put("remark", command.getRemark());

        // 记录调科前后的科室归属变化
        ObjectNode transferDetail = objectMapper.createObjectNode();

        // 调出科室（从beforeDetail中获取当前有效的科室）
        if (beforeDetail.getCurrentDeptAssignments() != null && !beforeDetail.getCurrentDeptAssignments().isEmpty()) {
            transferDetail.set("fromDepartments", objectMapper.valueToTree(beforeDetail.getCurrentDeptAssignments()));
        }

        // 调入科室（从afterDetail中获取当前有效的科室）
        if (afterDetail.getCurrentDeptAssignments() != null && !afterDetail.getCurrentDeptAssignments().isEmpty()) {
            transferDetail.set("toDepartments", objectMapper.valueToTree(afterDetail.getCurrentDeptAssignments()));
        }

        operationData.set("transferDetail", transferDetail);

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        String desc = String.format("员工调科，员工ID: [%d]，调科类型: [%s]，生效日期: [%s]",
                command.getEmployeeId(), command.getTransferType(), command.getEffectiveDate());
        ato.setOperationDescription(desc);
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建“查看员工敏感信息”的审计对象
     * 用于审计查看员工详情、薪资等敏感信息的操作
     * @param employeeId 被查看的员工ID
     * @param viewerId 查看人ID
     * @param viewType 查看类型（如：详情、薪资记录、考核结果等）
     * @return EmployeeAuditTrailObject
     */
    public static EmployeeAuditTrailObject buildForSensitiveView(Integer employeeId, Integer viewerId, String viewType) {
        EmployeeAuditTrailObject ato = new EmployeeAuditTrailObject();
        ato.setOperationType(AuditOperationType.VIEW_SENSITIVE_INFO.name());
        ato.setUserId(viewerId);
        ato.setOperationTime(LocalDateTime.now());

        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.EMPLOYEE.name());
        operationData.put("entityId", employeeId);
        operationData.put("viewType", viewType);
        operationData.put("accessTime", LocalDateTime.now().toString());

        ato.setOperationData(operationData.toString());
        ato.setOperationDescription(String.format("查看员工[ID: %d]的%s信息", employeeId, viewType));
        ato.setOperationResult("成功");

        return ato;
    }
}