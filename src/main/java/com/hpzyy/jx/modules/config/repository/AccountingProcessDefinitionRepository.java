package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.AccountingProcessDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 核算流程定义(AccountingProcessDefinition) 数据访问接口
 * 对应表：accounting_process_definition
 */
@Repository
public interface AccountingProcessDefinitionRepository extends JpaRepository<AccountingProcessDefinition, Integer>, JpaSpecificationExecutor<AccountingProcessDefinition> {

    // ==================== 基于流程代码和名称的查询 ====================

    /**
     * 根据流程代码精确查询流程定义
     * @param processCode 流程代码
     * @return 流程定义（Optional包装）
     */
    Optional<AccountingProcessDefinition> findByProcessCode(String processCode);

    /**
     * 检查指定的流程代码是否已存在
     * @param processCode 流程代码
     * @return 是否存在
     */
    boolean existsByProcessCode(String processCode);

    /**
     * 根据流程名称进行模糊查询
     * @param processName 流程名称关键词
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByProcessNameContaining(String processName);

    /**
     * 根据流程代码和名称组合查询
     * @param processCode 流程代码
     * @param processName 流程名称
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByProcessCodeAndProcessName(String processCode, String processName);

    // ==================== 基于适用性和周期的查询 ====================

    /**
     * 根据适用部门类型查询流程定义
     * @param applicableDeptType 适用部门类型
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByApplicableDeptType(String applicableDeptType);

    /**
     * 根据核算周期类型查询流程定义
     * @param accountingCycleType 核算周期类型
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByAccountingCycleType(String accountingCycleType);

    /**
     * 根据适用部门类型和核算周期类型组合查询
     * @param applicableDeptType 适用部门类型
     * @param accountingCycleType 核算周期类型
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByApplicableDeptTypeAndAccountingCycleType(String applicableDeptType, String accountingCycleType);

    // ==================== 基于启用状态(is_enabled)的查询 ====================

    /**
     * 查询所有已启用的流程定义
     * @return 已启用的流程定义列表
     */
    List<AccountingProcessDefinition> findByIsEnabledTrue();

    /**
     * 查询所有已禁用的流程定义
     * @return 已禁用的流程定义列表
     */
    List<AccountingProcessDefinition> findByIsEnabledFalse();

    /**
     * 查询指定适用部门类型下已启用的流程定义
     * @param applicableDeptType 适用部门类型
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByApplicableDeptTypeAndIsEnabledTrue(String applicableDeptType);

    /**
     * 查询指定核算周期类型下已启用的流程定义
     * @param accountingCycleType 核算周期类型
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByAccountingCycleTypeAndIsEnabledTrue(String accountingCycleType);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的流程定义（end_time为null）
     * @return 当前有效的流程定义列表
     */
    List<AccountingProcessDefinition> findByEndTimeIsNull();

    /**
     * 查询当前有效且已启用的流程定义
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByEndTimeIsNullAndIsEnabledTrue();

    /**
     * 查询指定适用部门类型下，当前有效且已启用的流程定义
     * @param applicableDeptType 适用部门类型
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByApplicableDeptTypeAndEndTimeIsNullAndIsEnabledTrue(String applicableDeptType);

    // ==================== 基于创建者的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有流程定义
     * @param creatorId 创建者用户ID
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByCreator_Id(Integer creatorId);

    /**
     * 查询创建者创建的、当前有效的流程定义
     * @param creatorId 创建者用户ID
     * @return 流程定义列表
     */
    List<AccountingProcessDefinition> findByCreator_IdAndEndTimeIsNull(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点有效的流程定义
     * 业务逻辑：流程在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的流程定义列表
     */
    @Query("SELECT apd FROM AccountingProcessDefinition apd WHERE apd.startTime <= :targetTime AND (apd.endTime IS NULL OR apd.endTime > :targetTime)")
    List<AccountingProcessDefinition> findActiveDefinitionsAtTime(@Param("targetTime") Instant targetTime);

    /**
     * 查询当前可用的流程定义（按适用性和启用状态筛选）
     * 返回：当前有效、已启用、且按流程代码排序的列表
     * @return 可用流程定义列表
     */
    @Query("SELECT apd FROM AccountingProcessDefinition apd WHERE apd.endTime IS NULL AND apd.isEnabled = true ORDER BY apd.processCode ASC")
    List<AccountingProcessDefinition> findAvailableDefinitions();

    /**
     * 查询指定适用部门类型和核算周期类型的当前可用流程定义
     * @param deptType 适用部门类型
     * @param cycleType 核算周期类型
     * @return 流程定义列表
     */
    @Query("SELECT apd FROM AccountingProcessDefinition apd WHERE apd.applicableDeptType = :deptType AND apd.accountingCycleType = :cycleType AND apd.endTime IS NULL AND apd.isEnabled = true")
    List<AccountingProcessDefinition> findAvailableDefinitionsByType(@Param("deptType") String deptType, @Param("cycleType") String cycleType);

    /**
     * 根据描述信息模糊查询流程定义
     * @param keyword 描述关键词
     * @return 流程定义列表
     */
    @Query("SELECT apd FROM AccountingProcessDefinition apd WHERE apd.description LIKE %:keyword%")
    List<AccountingProcessDefinition> findByDescriptionContaining(@Param("keyword") String keyword);
}