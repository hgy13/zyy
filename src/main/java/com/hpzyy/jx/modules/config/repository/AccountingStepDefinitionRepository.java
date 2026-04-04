package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.AccountingStepDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 核算步骤定义(AccountingStepDefinition) 数据访问接口
 * 对应表：accounting_step_definition
 */
@Repository
public interface AccountingStepDefinitionRepository extends JpaRepository<AccountingStepDefinition, Integer>, JpaSpecificationExecutor<AccountingStepDefinition> {

    // ==================== 基于步骤代码(step_code)和名称(step_name)的查询 ====================

    /**
     * 根据步骤代码精确查询步骤定义
     * @param stepCode 步骤代码
     * @return 步骤定义（Optional包装）
     */
    Optional<AccountingStepDefinition> findByStepCode(String stepCode);

    /**
     * 检查指定的步骤代码是否已存在
     * @param stepCode 步骤代码
     * @return 是否存在
     */
    boolean existsByStepCode(String stepCode);

    /**
     * 根据步骤名称进行模糊查询
     * @param stepName 步骤名称关键词
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByStepNameContaining(String stepName);

    /**
     * 根据步骤代码和名称组合查询
     * @param stepCode 步骤代码
     * @param stepName 步骤名称
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByStepCodeAndStepName(String stepCode, String stepName);

    // ==================== 基于步骤类型(step_type)的查询 ====================

    /**
     * 根据步骤类型查询步骤定义
     * @param stepType 步骤类型
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByStepType(String stepType);

    /**
     * 根据步骤类型进行模糊查询
     * @param stepTypeKeyword 步骤类型关键词
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByStepTypeContaining(String stepTypeKeyword);

    // ==================== 基于执行顺序(execution_order)的查询 ====================

    /**
     * 查询所有步骤定义，并按执行顺序升序排列
     * @return 步骤定义列表（按执行顺序排序）
     */
    List<AccountingStepDefinition> findAllByOrderByExecutionOrderAsc();

    /**
     * 查询执行顺序大于等于指定值的步骤
     * @param minOrder 最小顺序值
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByExecutionOrderGreaterThanEqual(Integer minOrder);

    /**
     * 查询执行顺序小于等于指定值的步骤
     * @param maxOrder 最大顺序值
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByExecutionOrderLessThanEqual(Integer maxOrder);

    /**
     * 查询执行顺序在指定范围内的步骤
     * @param minOrder 最小顺序值
     * @param maxOrder 最大顺序值
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByExecutionOrderBetween(Integer minOrder, Integer maxOrder);

    // ==================== 基于存储过程(related_stored_procedure)的查询 ====================

    /**
     * 根据关联的存储过程名称查询步骤定义
     * @param procedureName 存储过程名称
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByRelatedStoredProcedure(String procedureName);

    /**
     * 根据存储过程名称进行模糊查询
     * @param procedureKeyword 存储过程名称关键词
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByRelatedStoredProcedureContaining(String procedureKeyword);

    // ==================== 基于启用状态(is_enabled)的查询 ====================

    /**
     * 查询所有已启用的步骤定义
     * @return 已启用的步骤定义列表
     */
    List<AccountingStepDefinition> findByIsEnabledTrue();

    /**
     * 查询所有已禁用的步骤定义
     * @return 已禁用的步骤定义列表
     */
    List<AccountingStepDefinition> findByIsEnabledFalse();

    /**
     * 查询指定步骤类型下已启用的步骤定义
     * @param stepType 步骤类型
     * @return 步骤定义列表
     */
    List<AccountingStepDefinition> findByStepTypeAndIsEnabledTrue(String stepType);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询所有已启用的步骤定义，并按执行顺序升序排列
     * 用于获取可用的步骤执行序列
     * @return 已启用且排序的步骤定义列表
     */
    @Query("SELECT asd FROM AccountingStepDefinition asd WHERE asd.isEnabled = true ORDER BY asd.executionOrder ASC")
    List<AccountingStepDefinition> findEnabledStepsOrdered();

    /**
     * 根据描述信息模糊查询步骤定义
     * @param keyword 描述关键词
     * @return 步骤定义列表
     */
    @Query("SELECT asd FROM AccountingStepDefinition asd WHERE asd.stepDescription LIKE %:keyword%")
    List<AccountingStepDefinition> findByDescriptionContaining(@Param("keyword") String keyword);

    /**
     * 查询JSON输入参数定义(input_parameter_definition)中包含特定键值的步骤
     * 注意：此查询语法需要根据实际数据库调整（MySQL/PostgreSQL）
     * 此处以MySQL为例
     */
    @Query(value = "SELECT * FROM accounting_step_definition WHERE JSON_CONTAINS(input_parameter_definition, :value, :keyPath)", nativeQuery = true)
    List<AccountingStepDefinition> findByInputParamContains(@Param("keyPath") String keyPath, @Param("value") String value);

    /**
     * 查询JSON输出结果定义(output_result_definition)中包含特定键值的步骤
     * 注意：此查询语法需要根据实际数据库调整
     */
    @Query(value = "SELECT * FROM accounting_step_definition WHERE JSON_CONTAINS(output_result_definition, :value, :keyPath)", nativeQuery = true)
    List<AccountingStepDefinition> findByOutputResultContains(@Param("keyPath") String keyPath, @Param("value") String value);
}