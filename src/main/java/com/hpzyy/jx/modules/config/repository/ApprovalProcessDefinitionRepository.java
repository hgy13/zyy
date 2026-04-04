package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.ApprovalProcessDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 审批流程定义(ApprovalProcessDefinition) 数据访问接口
 * 对应表：approval_process_definition
 */
@Repository
public interface ApprovalProcessDefinitionRepository extends JpaRepository<ApprovalProcessDefinition, Integer>, JpaSpecificationExecutor<ApprovalProcessDefinition> {

    // ==================== 基于流程名称(process_name)的查询 ====================

    /**
     * 根据流程名称精确查询流程定义
     * @param processName 流程名称
     * @return 流程定义（Optional包装）
     */
    Optional<ApprovalProcessDefinition> findByProcessName(String processName);

    /**
     * 检查指定的流程名称是否已存在
     * @param processName 流程名称
     * @return 是否存在
     */
    boolean existsByProcessName(String processName);

    /**
     * 根据流程名称进行模糊查询
     * @param processNameKeyword 流程名称关键词
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByProcessNameContaining(String processNameKeyword);

    // ==================== 基于流程类型(process_type)的查询 ====================

    /**
     * 根据流程类型查询流程定义
     * @param processType 流程类型
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByProcessType(String processType);

    /**
     * 根据流程类型进行模糊查询
     * @param processTypeKeyword 流程类型关键词
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByProcessTypeContaining(String processTypeKeyword);

    /**
     * 根据流程名称和类型组合查询
     * @param processName 流程名称
     * @param processType 流程类型
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByProcessNameAndProcessType(String processName, String processType);

    // ==================== 基于启用状态(is_enabled)的查询 ====================

    /**
     * 查询所有已启用的流程定义
     * @return 已启用的流程定义列表
     */
    List<ApprovalProcessDefinition> findByIsEnabledTrue();

    /**
     * 查询所有已禁用的流程定义
     * @return 已禁用的流程定义列表
     */
    List<ApprovalProcessDefinition> findByIsEnabledFalse();

    /**
     * 查询指定流程类型下已启用的流程定义
     * @param processType 流程类型
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByProcessTypeAndIsEnabledTrue(String processType);

    // ==================== 基于审批级别数量(approval_level_count)的查询 ====================

    /**
     * 查询审批级别数量大于等于指定值的流程定义
     * @param minLevelCount 最小级别数量
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByApprovalLevelCountGreaterThanEqual(Integer minLevelCount);

    /**
     * 查询审批级别数量小于等于指定值的流程定义
     * @param maxLevelCount 最大级别数量
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByApprovalLevelCountLessThanEqual(Integer maxLevelCount);

    /**
     * 查询审批级别数量在指定范围内的流程定义
     * @param minLevelCount 最小级别数量
     * @param maxLevelCount 最大级别数量
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByApprovalLevelCountBetween(Integer minLevelCount, Integer maxLevelCount);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的流程定义（end_time为null）
     * @return 当前有效的流程定义列表
     */
    List<ApprovalProcessDefinition> findByEndTimeIsNull();

    /**
     * 查询当前有效且已启用的流程定义
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByEndTimeIsNullAndIsEnabledTrue();

    /**
     * 查询指定流程类型下，当前有效且已启用的流程定义
     * @param processType 流程类型
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByProcessTypeAndEndTimeIsNullAndIsEnabledTrue(String processType);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有流程定义
     * @param creatorId 创建者用户ID
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByCreator_Id(Integer creatorId);

    /**
     * 查询创建者创建的、当前有效的流程定义
     * @param creatorId 创建者用户ID
     * @return 流程定义列表
     */
    List<ApprovalProcessDefinition> findByCreator_IdAndEndTimeIsNull(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点有效的流程定义
     * 业务逻辑：流程在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的流程定义列表
     */
    @Query("SELECT apd FROM ApprovalProcessDefinition apd WHERE apd.startTime <= :targetTime AND (apd.endTime IS NULL OR apd.endTime > :targetTime)")
    List<ApprovalProcessDefinition> findActiveDefinitionsAtTime(@Param("targetTime") Instant targetTime);

    /**
     * 查询当前可用的流程定义（按流程类型排序）
     * 返回：当前有效、已启用、且按流程类型和名称排序的列表
     * @return 可用流程定义列表
     */
    @Query("SELECT apd FROM ApprovalProcessDefinition apd WHERE apd.endTime IS NULL AND apd.isEnabled = true ORDER BY apd.processType ASC, apd.processName ASC")
    List<ApprovalProcessDefinition> findAvailableDefinitions();

    /**
     * 查找指定流程类型的下一个可用顺序号（用于在相同类型下排序）
     * 可以基于某种业务规则，例如查找最大的 approvalLevelCount
     * @param processType 流程类型
     * @return 建议的下一个顺序号或级别数
     */
    @Query("SELECT COALESCE(MAX(apd.approvalLevelCount), 0) FROM ApprovalProcessDefinition apd WHERE apd.processType = :processType")
    Integer findMaxLevelCountByType(@Param("processType") String processType);

    /**
     * 根据描述信息(remark)模糊查询流程定义
     * @param keyword 描述关键词
     * @return 流程定义列表
     */
    @Query("SELECT apd FROM ApprovalProcessDefinition apd WHERE apd.remark LIKE %:keyword%")
    List<ApprovalProcessDefinition> findByRemarkContaining(@Param("keyword") String keyword);
}