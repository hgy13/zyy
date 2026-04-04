package com.hpzyy.jx.modules.dto.command;


import com.hpzyy.jx.modules.dto.response.PerformanceAllocationApprovalDTO;
import com.hpzyy.jx.enums.AuditEntityType;
import com.hpzyy.jx.enums.AuditOperationType;
import com.hpzyy.jx.enums.ApprovalResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 审核流程审计跟踪对象
 * 专门用于记录 com.hpzyy.jx.modules.allocation.service.ApprovalProcessService 相关操作的审计信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ApprovalAuditTrailObject extends BaseAuditTrailObject {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public ApprovalAuditTrailObject() {
        // 设置默认的操作模块
        this.setOperationModule("审核管理");
    }

    /**
     * 构建"处理审核任务"的审计对象
     * @param command 审核任务处理命令
     * @param beforeApproval 处理前的审核单信息
     * @param afterApproval 处理后的审核单信息
     * @param operatorId 操作人ID
     * @param operationResult 操作结果（成功/失败）
     * @param errorMessage 错误信息（操作失败时）
     * @return ApprovalAuditTrailObject
     */
    public static ApprovalAuditTrailObject buildForProcessApprovalTask(ApprovalTaskProcessCommand command,
                                                                       com.hpzyy.jx.modules.dto.command.PerformanceAllocationApprovalDTO beforeApproval,
                                                                       PerformanceAllocationApprovalDTO afterApproval,
                                                                       Integer operatorId,
                                                                       boolean operationResult,
                                                                       String errorMessage) {
        ApprovalAuditTrailObject ato = new ApprovalAuditTrailObject();

        // 根据审批结果设置操作类型
        String operationType = getOperationTypeByApprovalResult(command.getApprovalResult());
        ato.setOperationType(operationType);
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());
        ato.setOperationResult(operationResult ? "成功" : "失败");

        if (errorMessage != null && !errorMessage.isEmpty()) {
            ato.setErrorMessage(errorMessage);
        }

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.PERFORMANCE_ALLOCATION_APPROVAL.name());
        operationData.put("entityId", command.getApprovalId());
        operationData.put("currentLevel", command.getCurrentLevel());
        operationData.put("approvalResult", command.getApprovalResult().name());
        operationData.put("approvalComment", command.getApprovalComment());

        // 关联的业务ID
        if (beforeApproval != null) {
            operationData.put("allocationId", beforeApproval.getAllocationId());
            operationData.put("processId", beforeApproval.getProcessId());
        }

        // 处理前的审核单状态
        if (beforeApproval != null) {
            ObjectNode beforeNode = objectMapper.createObjectNode();
            beforeNode.put("approvalId", beforeApproval.getApprovalId());
            beforeNode.put("currentLevel", beforeApproval.getCurrentLevel());
            beforeNode.put("approvalStatus", beforeApproval.getApprovalStatus());
            beforeNode.put("submitTime", beforeApproval.getSubmitTime() != null ?
                    beforeApproval.getSubmitTime().toString() : null);
            operationData.set("beforeSnapshot", beforeNode);
        }

        // 处理后的审核单状态
        if (afterApproval != null) {
            ObjectNode afterNode = objectMapper.createObjectNode();
            afterNode.put("approvalId", afterApproval.getApprovalId());
            afterNode.put("currentLevel", afterApproval.getCurrentLevel());
            afterNode.put("approvalStatus", afterApproval.getApprovalStatus());
            afterNode.put("submitter", afterApproval.getSubmitter());
            afterNode.put("finalApprover", afterApproval.getFinalApprover());
            afterNode.put("finalApprovalTime", afterApproval.getFinalApprovalTime() != null ?
                    afterApproval.getFinalApprovalTime().toString() : null);
            operationData.set("afterSnapshot", afterNode);
        }

        // 记录存储过程调用信息
        ObjectNode procedureInfo = objectMapper.createObjectNode();
        procedureInfo.put("storedProcedure", "usp_approve_allocation");
        procedureInfo.put("callTime", LocalDateTime.now().toString());
        operationData.set("procedureInfo", procedureInfo);

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        String actionDesc = getActionDescription(command.getApprovalResult());
        String desc = String.format("%s审核任务，审核单ID: [%d]，审批结果: [%s]，处理人: [%d]",
                actionDesc, command.getApprovalId(), command.getApprovalResult(), operatorId);
        ato.setOperationDescription(desc);

        return ato;
    }

    /**
     * 构建"获取审核单详情"的审计对象
     * 用于记录查看审核详情的操作，特别是敏感信息的访问
     * @param approvalId 审核单ID
     * @param viewerId 查看人ID
     * @return ApprovalAuditTrailObject
     */
    public static ApprovalAuditTrailObject buildForViewApprovalDetail(Integer approvalId, Integer viewerId) {
        ApprovalAuditTrailObject ato = new ApprovalAuditTrailObject();
        ato.setOperationType(AuditOperationType.VIEW_APPROVAL_DETAIL.name());
        ato.setUserId(viewerId);
        ato.setOperationTime(LocalDateTime.now());

        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.PERFORMANCE_ALLOCATION_APPROVAL.name());
        operationData.put("entityId", approvalId);
        operationData.put("accessTime", LocalDateTime.now().toString());

        ato.setOperationData(operationData.toString());
        ato.setOperationDescription(String.format("查看审核单详情，审核单ID: [%d]", approvalId));
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建"查询审核单列表"的审计对象
     * 通常用于记录批量查询操作，特别是涉及敏感数据的查询
     * @param queryParams 查询参数
     * @param viewerId 查看人ID
     * @param resultCount 查询结果数量
     * @return ApprovalAuditTrailObject
     */
    public static ApprovalAuditTrailObject buildForQueryApprovals(Map<String, Object> queryParams,
                                                                  Integer viewerId, Integer resultCount) {
        ApprovalAuditTrailObject ato = new ApprovalAuditTrailObject();
        ato.setOperationType(AuditOperationType.QUERY_APPROVAL_LIST.name());
        ato.setUserId(viewerId);
        ato.setOperationTime(LocalDateTime.now());

        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.PERFORMANCE_ALLOCATION_APPROVAL.name());
        operationData.put("queryParams", objectMapper.valueToTree(queryParams));
        operationData.put("resultCount", resultCount);
        operationData.put("accessTime", LocalDateTime.now().toString());

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        StringBuilder descBuilder = new StringBuilder("查询审核单列表");
        if (!queryParams.isEmpty()) {
            descBuilder.append("，查询条件: ").append(queryParams.keySet());
        }
        descBuilder.append("，返回").append(resultCount).append("条记录");

        ato.setOperationDescription(descBuilder.toString());
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建"审核流程操作失败"的审计对象
     * 用于记录处理审核任务时的失败情况
     * @param command 审核任务处理命令
     * @param operatorId 操作人ID
     * @param errorMessage 错误信息
     * @param errorType 错误类型
     * @return ApprovalAuditTrailObject
     */
    public static ApprovalAuditTrailObject buildForApprovalProcessFailure(ApprovalTaskProcessCommand command,
                                                                          Integer operatorId,
                                                                          String errorMessage,
                                                                          String errorType) {
        ApprovalAuditTrailObject ato = new ApprovalAuditTrailObject();

        // 根据审批意图设置操作类型
        String operationType = getOperationTypeByApprovalResult(command.getApprovalResult());
        ato.setOperationType(operationType);
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());
        ato.setOperationResult("失败");
        ato.setErrorMessage(errorMessage);

        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.PERFORMANCE_ALLOCATION_APPROVAL.name());
        if (command.getApprovalId() != null) {
            operationData.put("entityId", command.getApprovalId());
        }
        operationData.put("approvalResult", command.getApprovalResult().name());
        operationData.put("errorType", errorType);
        operationData.put("errorTime", LocalDateTime.now().toString());

        ato.setOperationData(operationData.toString());

        String actionDesc = getActionDescription(command.getApprovalResult());
        String desc = String.format("%s审核任务失败，审核单ID: [%d]，错误原因: %s",
                actionDesc, command.getApprovalId(), errorMessage);
        ato.setOperationDescription(desc);

        return ato;
    }

    /**
     * 构建"审核流程异常"的审计对象
     * 用于记录审核流程中的系统异常
     * @param approvalId 审核单ID
     * @param operatorId 操作人ID
     * @param exceptionClass 异常类名
     * @param exceptionMessage 异常信息
     * @param stackTrace 异常堆栈
     * @return ApprovalAuditTrailObject
     */
    public static ApprovalAuditTrailObject buildForApprovalException(Integer approvalId, Integer operatorId,
                                                                     String exceptionClass, String exceptionMessage,
                                                                     String stackTrace) {
        ApprovalAuditTrailObject ato = new ApprovalAuditTrailObject();
        ato.setOperationType("AUDIT_EXCEPTION");
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());
        ato.setOperationResult("失败");
        ato.setErrorMessage(exceptionMessage);

        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.PERFORMANCE_ALLOCATION_APPROVAL.name());
        if (approvalId != null) {
            operationData.put("entityId", approvalId);
        }
        operationData.put("exceptionClass", exceptionClass);
        operationData.put("exceptionMessage", exceptionMessage);
        operationData.put("stackTrace", stackTrace);
        operationData.put("exceptionTime", LocalDateTime.now().toString());

        ato.setOperationData(operationData.toString());

        String desc = String.format("审核流程发生异常，审核单ID: [%d]，异常类型: [%s]，异常信息: %s",
                approvalId, exceptionClass, exceptionMessage);
        ato.setOperationDescription(desc);

        return ato;
    }

    /**
     * 根据审批结果获取操作类型
     * @param approvalResult 审批结果
     * @return 操作类型字符串
     */
    private static String getOperationTypeByApprovalResult(ApprovalResult approvalResult) {
        switch (approvalResult) {
            case 通过:
                return AuditOperationType.APPROVE_TASK.name();
            case 驳回:
                return AuditOperationType.REJECT_TASK.name();
            case 退回:
                return AuditOperationType.RETURN_TASK.name();
            case 转审:
                return AuditOperationType.TRANSFER_TASK.name();
            default:
                return AuditOperationType.PROCESS_APPROVAL_TASK.name();
        }
    }

    /**
     * 根据审批结果获取操作描述
     * @param approvalResult 审批结果
     * @return 操作描述
     */
    private static String getActionDescription(ApprovalResult approvalResult) {
        switch (approvalResult) {
            case 通过:
                return "审批通过";
            case 驳回:
                return "审批驳回";
            case 退回:
                return "审批退回";
            case 转审:
                return "审批转审";
            default:
                return "处理";
        }
    }
}