package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.ApprovalLevelDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 审批级别定义(ApprovalLevelDefinition) 数据访问接口
 * 对应表：approval_level_definition
 */
@Repository
public interface ApprovalLevelDefinitionRepository extends JpaRepository<ApprovalLevelDefinition, Integer>, JpaSpecificationExecutor<ApprovalLevelDefinition> {

    // ==================== 基于流程(process)的查询 ====================

    /**
     * 根据审批流程ID查询所有级别定义
     * @param processId 审批流程ID
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_Id(Integer processId);

    /**
     * 根据审批流程ID查询，并按级别顺序(level_sequence)升序排列
     * 用于获取流程内的审批级别顺序
     * @param processId 审批流程ID
     * @return 按顺序排列的级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdOrderByLevelSequenceAsc(Integer processId);

    // ==================== 基于审批角色(approval_role)的查询 ====================

    /**
     * 根据审批角色ID查询所有关联的级别定义
     * @param roleId 审批角色ID
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByApprovalRole_Id(Integer roleId);

    /**
     * 查询指定审批流程中，由特定角色审批的级别定义
     * @param processId 审批流程ID
     * @param roleId 审批角色ID
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdAndApprovalRole_Id(Integer processId, Integer roleId);

    // ==================== 基于指定审批人(designated_approver)的查询 ====================

    /**
     * 根据指定审批人用户ID查询所有关联的级别定义
     * @param userId 用户ID
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByDesignatedApprover_Id(Integer userId);

    /**
     * 查询指定审批流程中，由特定用户审批的级别定义
     * @param processId 审批流程ID
     * @param userId 用户ID
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdAndDesignatedApprover_Id(Integer processId, Integer userId);

    // ==================== 基于级别顺序(level_sequence)的查询 ====================

    /**
     * 查询指定流程中，级别顺序大于等于某值的审批级别
     * @param processId 流程ID
     * @param minSequence 最小顺序值
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdAndLevelSequenceGreaterThanEqual(Integer processId, Integer minSequence);

    /**
     * 查询指定流程中，级别顺序小于等于某值的审批级别
     * @param processId 流程ID
     * @param maxSequence 最大顺序值
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdAndLevelSequenceLessThanEqual(Integer processId, Integer maxSequence);

    /**
     * 查询指定流程中，级别顺序在指定范围内的审批级别
     * @param processId 流程ID
     * @param minSequence 最小顺序值
     * @param maxSequence 最大顺序值
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdAndLevelSequenceBetween(Integer processId, Integer minSequence, Integer maxSequence);

    // ==================== 基于强制审批(is_mandatory)的查询 ====================

    /**
     * 查询所有强制审批的级别定义
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByIsMandatoryTrue();

    /**
     * 查询所有非强制审批的级别定义
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByIsMandatoryFalse();

    /**
     * 查询指定流程中，强制审批的级别定义
     * @param processId 流程ID
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdAndIsMandatoryTrue(Integer processId);

    // ==================== 基于级别名称(level_name)的查询 ====================

    /**
     * 根据级别名称精确查询
     * @param levelName 级别名称
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByLevelName(String levelName);

    /**
     * 根据级别名称模糊查询
     * @param levelNameKeyword 级别名称关键词
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByLevelNameContaining(String levelNameKeyword);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的级别定义（end_time为null）
     * @return 当前有效的级别定义列表
     */
    List<ApprovalLevelDefinition> findByEndTimeIsNull();

    /**
     * 查询指定流程中所有当前有效的级别定义
     * @param processId 流程ID
     * @return 当前有效的级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdAndEndTimeIsNull(Integer processId);

    /**
     * 查询指定流程中，当前有效且按顺序排列的级别定义
     * @param processId 流程ID
     * @return 级别定义列表
     */
    List<ApprovalLevelDefinition> findByProcess_IdAndEndTimeIsNullOrderByLevelSequenceAsc(Integer processId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点对指定流程有效的审批级别定义
     * 业务逻辑：级别在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param processId 审批流程ID
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的级别定义列表（按顺序排列）
     */
    @Query("SELECT ald FROM ApprovalLevelDefinition ald WHERE ald.process.id = :processId AND ald.startTime <= :targetTime AND (ald.endTime IS NULL OR ald.endTime > :targetTime) ORDER BY ald.levelSequence ASC")
    List<ApprovalLevelDefinition> findActiveLevelsForProcessAtTime(@Param("processId") Integer processId, @Param("targetTime") Instant targetTime);

    /**
     * 查询指定流程的下一个审批级别（按顺序的下一个有效级别）
     * 用于审批流程流转
     * @param processId 流程ID
     * @param currentSequence 当前级别顺序
     * @return 下一个级别定义（Optional包装）
     */
    @Query("SELECT ald FROM ApprovalLevelDefinition ald WHERE ald.process.id = :processId AND ald.levelSequence > :currentSequence AND ald.endTime IS NULL ORDER BY ald.levelSequence ASC")
    Optional<ApprovalLevelDefinition> findNextLevelByProcessAndSequence(@Param("processId") Integer processId, @Param("currentSequence") Integer currentSequence);

    /**
     * 查询有审批时限(approval_time_limit)设置的级别定义
     * @return 级别定义列表
     */
    @Query("SELECT ald FROM ApprovalLevelDefinition ald WHERE ald.approvalTimeLimit IS NOT NULL AND ald.approvalTimeLimit > 0")
    List<ApprovalLevelDefinition> findLevelsWithTimeLimit();

    /**
     * 查询指定流程中，由角色或指定人员审批的当前有效级别
     * @param processId 流程ID
     * @param roleId 角色ID（可为null）
     * @param userId 用户ID（可为null）
     * @return 级别定义列表
     */
    @Query("SELECT ald FROM ApprovalLevelDefinition ald WHERE ald.process.id = :processId AND ald.endTime IS NULL AND (ald.approvalRole.id = :roleId OR ald.designatedApprover.id = :userId)")
    List<ApprovalLevelDefinition> findActiveLevelsByApprover(@Param("processId") Integer processId, @Param("roleId") Integer roleId, @Param("userId") Integer userId);
}