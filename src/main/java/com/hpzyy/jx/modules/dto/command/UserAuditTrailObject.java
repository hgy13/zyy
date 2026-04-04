package com.hpzyy.jx.modules.dto.command;



//import com.hpzyy.jx.dto.UserCreateCommand;
//import com.hpzyy.jx.dto.UserDTO;
//import com.hpzyy.jx.dto.UserUpdateCommand;
import com.hpzyy.jx.modules.dto.response.UserDTO;
import com.hpzyy.jx.enums.AuditEntityType;
import com.hpzyy.jx.enums.AuditOperationType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户管理审计跟踪对象
 * 专门用于记录 UserService 相关操作的审计信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserAuditTrailObject extends BaseAuditTrailObject {
    // 可以使用静态的 ObjectMapper 实例，也可以从Spring上下文注入
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public UserAuditTrailObject() {
        // 设置默认的操作模块
        this.setOperationModule("用户管理");
    }

    /**
     * 构建“创建用户”的审计对象
     * @param command 创建命令
     * @param createdUser 创建成功的用户DTO
     * @param operatorId 操作人ID
     * @return UserAuditTrailObject
     */
    public static UserAuditTrailObject buildForCreate(UserCreateCommand command, UserDTO createdUser, Integer operatorId) {
        UserAuditTrailObject ato = new UserAuditTrailObject();
        ato.setOperationType(AuditOperationType.CREATE_USER.name());
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.USER.name());
        operationData.put("entityId", createdUser.getUserId());
        // 创建操作，变更前为空
        operationData.putNull("beforeSnapshot");
        // 变更后的数据（注意排除密码等敏感信息）
        ObjectNode afterNode = objectMapper.valueToTree(createdUser);
        afterNode.remove("passwordHash"); // 确保不记录密码哈希
        operationData.set("afterSnapshot", afterNode);

        // 记录关联的元数据
        ObjectNode metadata = objectMapper.createObjectNode();
        metadata.put("关联员工ID", command.getEmployeeId());
        metadata.put("关联角色ID", command.getRoleId());
        operationData.set("metadata", metadata);

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        String desc = String.format("创建用户账户，用户名: [%s]，关联员工: [%s]",
                createdUser.getUsername(), createdUser.getEmployeeName());
        ato.setOperationDescription(desc);
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建“更新用户”的审计对象
     * @param userId 被更新的用户ID
     * @param command 更新命令
     * @param beforeUser 更新前的用户信息快照
     * @param afterUser 更新后的用户信息快照
     * @param operatorId 操作人ID
     * @return UserAuditTrailObject
     */
    public static UserAuditTrailObject buildForUpdate(Integer userId, UserUpdateCommand command, UserDTO beforeUser, UserDTO afterUser, Integer operatorId) {
        UserAuditTrailObject ato = new UserAuditTrailObject();
        ato.setOperationType(AuditOperationType.UPDATE_USER.name());
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.USER.name());
        operationData.put("entityId", userId);

        // 变更前的数据
        ObjectNode beforeNode = objectMapper.valueToTree(beforeUser);
        beforeNode.remove("passwordHash");
        operationData.set("beforeSnapshot", beforeNode);

        // 变更后的数据
        ObjectNode afterNode = objectMapper.valueToTree(afterUser);
        afterNode.remove("passwordHash");
        operationData.set("afterSnapshot", afterNode);

        // 记录变更的字段
        Map<String, Object> changedFields = new HashMap<>();
        if (command.getRoleId() != null && !command.getRoleId().equals(beforeUser.getRoleId())) {
            changedFields.put("roleId", Map.of("from", beforeUser.getRoleId(), "to", command.getRoleId()));
        }
        if (command.getEndTime() != null && !command.getEndTime().equals(beforeUser.getEndTime())) {
            changedFields.put("endTime", Map.of("from", beforeUser.getEndTime(), "to", command.getEndTime()));
        }
        operationData.set("changedFields", objectMapper.valueToTree(changedFields));

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        StringBuilder descBuilder = new StringBuilder("更新用户信息");
        if (!changedFields.isEmpty()) {
            descBuilder.append("，变更字段: ").append(changedFields.keySet());
        }
        ato.setOperationDescription(descBuilder.toString());
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建“启用/禁用用户”的审计对象
     * @param userId 用户ID
     * @param targetActiveStatus 目标状态 (true:启用, false:禁用)
     * @param reason 原因
     * @param beforeUser 操作前的用户信息（用于快照）
     * @param afterUser 操作后的用户信息（用于快照）
     * @param operatorId 操作人ID
     * @return UserAuditTrailObject
     */
    public static UserAuditTrailObject buildForStatusChange(Integer userId, boolean targetActiveStatus, String reason, UserDTO beforeUser, UserDTO afterUser, Integer operatorId) {
        UserAuditTrailObject ato = new UserAuditTrailObject();
        AuditOperationType opType = targetActiveStatus ? AuditOperationType.ENABLE_USER : AuditOperationType.DISABLE_USER;
        ato.setOperationType(opType.name());
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.USER.name());
        operationData.put("entityId", userId);

        ObjectNode beforeNode = objectMapper.valueToTree(beforeUser);
        beforeNode.remove("passwordHash");
        operationData.set("beforeSnapshot", beforeNode);

        ObjectNode afterNode = objectMapper.valueToTree(afterUser);
        afterNode.remove("passwordHash");
        operationData.set("afterSnapshot", afterNode);

        operationData.put("reason", reason); // 记录操作原因

        ato.setOperationData(operationData.toString());

        // 构建操作描述
        String desc = String.format("%s用户账户，用户ID: [%d]，原因: %s",
                targetActiveStatus ? "启用" : "禁用", userId, reason);
        ato.setOperationDescription(desc);
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建“重置密码”的审计对象
     * 注意：审计日志中不记录新密码哈希本身
     * @param userId 用户ID
     * @param operatorId 操作人ID
     * @return UserAuditTrailObject
     */
    public static UserAuditTrailObject buildForPasswordReset(Integer userId, Integer operatorId) {
        UserAuditTrailObject ato = new UserAuditTrailObject();
        ato.setOperationType(AuditOperationType.RESET_PASSWORD.name());
        ato.setUserId(operatorId);
        ato.setOperationTime(LocalDateTime.now());

        // 构建操作数据快照
        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("entityType", AuditEntityType.USER.name());
        operationData.put("entityId", userId);
        // 明确表示密码已被重置，但不记录密码值
        operationData.put("action", "PASSWORD_RESET");
        operationData.put("note", "密码哈希已更新，出于安全考虑，具体值不记录于日志。");

        ato.setOperationData(operationData.toString());
        ato.setOperationDescription(String.format("管理员重置用户[ID: %d]的登录密码", userId));
        ato.setOperationResult("成功");

        return ato;
    }

    /**
     * 构建“用户登录”的审计对象
     * @param username 登录用户名
     * @param userId 登录成功的用户ID
     * @param ipAddress 登录IP
     * @return UserAuditTrailObject
     */
    public static UserAuditTrailObject buildForLogin(String username, Integer userId, String ipAddress) {
        UserAuditTrailObject ato = new UserAuditTrailObject();
        ato.setOperationType(AuditOperationType.USER_LOGIN.name());
        ato.setUserId(userId);
        ato.setIpAddress(ipAddress);
        ato.setOperationTime(LocalDateTime.now());

        ObjectNode operationData = objectMapper.createObjectNode();
        operationData.put("username", username);
        operationData.put("entityType", AuditEntityType.USER.name());
        operationData.put("entityId", userId);
        ato.setOperationData(operationData.toString());

        ato.setOperationDescription(String.format("用户[%s]登录系统", username));
        ato.setOperationResult("成功");
        return ato;
    }
}