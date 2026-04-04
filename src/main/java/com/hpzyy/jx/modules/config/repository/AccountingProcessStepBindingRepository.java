package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.AccountingProcessStepBinding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 核算流程步骤绑定(AccountingProcessStepBinding) 数据访问接口
 * 对应表：accounting_process_step_binding
 * 描述流程定义(AccountingProcessDefinition)与步骤定义(AccountingStepDefinition)之间的关联及执行参数。
 */
@Repository
public interface AccountingProcessStepBindingRepository extends JpaRepository<AccountingProcessStepBinding, Integer>, JpaSpecificationExecutor<AccountingProcessStepBinding> {

    // ==================== 基于流程定义(process_def)的查询 ====================

    /**
     * 根据流程定义ID查询所有步骤绑定
     * @param processDefId 流程定义ID
     * @return 步骤绑定列表
     */
    List<AccountingProcessStepBinding> findByProcessDef_Id(Integer processDefId);

    /**
     * 根据流程定义ID查询，并按绑定顺序(binding_order)升序排列
     * 用于获取流程的步骤执行序列
     * @param processDefId 流程定义ID
     * @return 按顺序排列的步骤绑定列表
     */
    List<AccountingProcessStepBinding> findByProcessDef_IdOrderByBindingOrderAsc(Integer processDefId);

    // ==================== 基于步骤定义(step_def)的查询 ====================

    /**
     * 根据步骤定义ID查询所有绑定关系
     * @param stepDefId 步骤定义ID
     * @return 步骤绑定列表
     */
    List<AccountingProcessStepBinding> findByStepDef_Id(Integer stepDefId);

    // ==================== 基于流程与步骤组合的查询 ====================

    /**
     * 查询指定流程与步骤的绑定关系
     * @param processDefId 流程定义ID
     * @param stepDefId 步骤定义ID
     * @return 绑定关系（Optional包装）
     */
    Optional<AccountingProcessStepBinding> findByProcessDef_IdAndStepDef_Id(Integer processDefId, Integer stepDefId);

    /**
     * 检查指定的流程与步骤是否已存在绑定
     * @param processDefId 流程定义ID
     * @param stepDefId 步骤定义ID
     * @return 是否存在绑定
     */
    boolean existsByProcessDef_IdAndStepDef_Id(Integer processDefId, Integer stepDefId);

    // ==================== 基于绑定顺序(binding_order)的查询 ====================

    /**
     * 查询指定流程中，绑定顺序大于等于某值的步骤
     * @param processDefId 流程定义ID
     * @param minOrder 最小顺序值
     * @return 步骤绑定列表
     */
    List<AccountingProcessStepBinding> findByProcessDef_IdAndBindingOrderGreaterThanEqual(Integer processDefId, Integer minOrder);

    /**
     * 查询指定流程中，绑定顺序小于等于某值的步骤
     * @param processDefId 流程定义ID
     * @param maxOrder 最大顺序值
     * @return 步骤绑定列表
     */
    List<AccountingProcessStepBinding> findByProcessDef_IdAndBindingOrderLessThanEqual(Integer processDefId, Integer maxOrder);

    /**
     * 查询指定流程中，绑定顺序在指定范围内的步骤
     * @param processDefId 流程定义ID
     * @param minOrder 最小顺序值
     * @param maxOrder 最大顺序值
     * @return 步骤绑定列表
     */
    List<AccountingProcessStepBinding> findByProcessDef_IdAndBindingOrderBetween(Integer processDefId, Integer minOrder, Integer maxOrder);

    // ==================== 基于执行条件(execution_condition)的查询 ====================

    /**
     * 查询具有执行条件的步骤绑定（execution_condition不为空）
     * @param processDefId 流程定义ID
     * @return 步骤绑定列表
     */
    List<AccountingProcessStepBinding> findByProcessDef_IdAndExecutionConditionIsNotNull(Integer processDefId);

    /**
     * 根据执行条件内容进行模糊查询
     * @param conditionKeyword 条件关键词
     * @return 步骤绑定列表
     */
    List<AccountingProcessStepBinding> findByExecutionConditionContaining(String conditionKeyword);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定流程中下一个可用的绑定顺序号（最大值+1）
     * 用于在流程中插入新步骤时确定其顺序
     * @param processDefId 流程定义ID
     * @return 下一个顺序号
     */
    @Query("SELECT COALESCE(MAX(b.bindingOrder), 0) + 1 FROM AccountingProcessStepBinding b WHERE b.processDef.id = :processDefId")
    Integer findNextOrderByProcess(@Param("processDefId") Integer processDefId);

    /**
     * 查询JSON参数覆盖(step_parameter_override)字段中包含特定键值的绑定
     * 注意：此查询语法需要根据实际数据库调整（MySQL/PostgreSQL）
     */
    @Query(value = "SELECT * FROM accounting_process_step_binding WHERE JSON_CONTAINS(step_parameter_override, :value, :keyPath)", nativeQuery = true)
    List<AccountingProcessStepBinding> findByParameterOverrideContains(@Param("keyPath") String keyPath, @Param("value") String value);
}