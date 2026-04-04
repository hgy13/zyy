package com.hpzyy.jx.modules.engine.repository;

import com.hpzyy.jx.entity.AccountingStepInstance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 核算步骤实例(AccountingStepInstance) 数据访问接口
 * 对应表：accounting_step_instance
 * 记录核算流程中每个步骤在具体批次中的执行状态、输入输出及日志。
 */
@Repository
public interface AccountingStepInstanceRepository extends JpaRepository<AccountingStepInstance, Integer>, JpaSpecificationExecutor<AccountingStepInstance> {

    // ==================== 基于批次(batch)的查询 ====================

    /**
     * 根据核算批次ID查询所有步骤实例
     * @param batchId 核算批次ID
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByBatch_Id(Integer batchId);

    /**
     * 根据批次ID查询，并按绑定顺序(binding_order)升序排列
     * 用于按顺序查看批次内的步骤执行流
     * @param batchId 核算批次ID
     * @return 按顺序排列的步骤实例列表
     */
    List<AccountingStepInstance> findByBatch_IdOrderByBindingOrderAsc(Integer batchId);

    // ==================== 基于步骤定义(step_def)的查询 ====================

    /**
     * 根据步骤定义ID查询所有执行实例
     * @param stepDefId 步骤定义ID
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByStepDef_Id(Integer stepDefId);

    // ==================== 基于步骤状态(step_status)的查询 ====================

    /**
     * 根据步骤状态查询实例
     * @param stepStatus 步骤状态（如：未开始、执行中、成功、失败）
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByStepStatus(String stepStatus);

    /**
     * 查询指定批次中特定状态的步骤实例
     * @param batchId 批次ID
     * @param stepStatus 步骤状态
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByBatch_IdAndStepStatus(Integer batchId, String stepStatus);

    /**
     * 查询状态在给定列表中的所有步骤实例
     * @param statusList 状态列表
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByStepStatusIn(List<String> statusList);

    // ==================== 基于绑定顺序(binding_order)的查询 ====================

    /**
     * 查询指定批次中，绑定顺序大于等于某值的步骤实例
     * @param batchId 批次ID
     * @param minOrder 最小顺序值
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByBatch_IdAndBindingOrderGreaterThanEqual(Integer batchId, Integer minOrder);

    /**
     * 查询指定批次中，绑定顺序在指定范围内的步骤实例
     * @param batchId 批次ID
     * @param minOrder 最小顺序值
     * @param maxOrder 最大顺序值
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByBatch_IdAndBindingOrderBetween(Integer batchId, Integer minOrder, Integer maxOrder);

    // ==================== 基于执行时间的查询 ====================

    /**
     * 查询开始时间晚于指定时间的步骤实例
     * @param afterTime 时间点
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByStartTimeAfter(Instant afterTime);

    /**
     * 查询结束时间早于指定时间的步骤实例
     * @param beforeTime 时间点
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByEndTimeBefore(Instant beforeTime);

    /**
     * 查询执行时间在指定时间范围内的步骤实例
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByStartTimeBetween(Instant startTime, Instant endTime);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定批次中，下一个待执行的步骤实例（状态为“未开始”，按顺序取第一个）
     * @param batchId 批次ID
     * @return 步骤实例（Optional包装）
     */
    @Query("SELECT asi FROM AccountingStepInstance asi WHERE asi.batch.id = :batchId AND asi.stepStatus = '未开始' ORDER BY asi.bindingOrder ASC")
    Optional<AccountingStepInstance> findNextPendingStepByBatch(@Param("batchId") Integer batchId);

    /**
     * 查询指定批次中，所有已失败的步骤实例
     * @param batchId 批次ID
     * @return 步骤实例列表
     */
    @Query("SELECT asi FROM AccountingStepInstance asi WHERE asi.batch.id = :batchId AND asi.stepStatus = '失败'")
    List<AccountingStepInstance> findFailedStepsByBatch(@Param("batchId") Integer batchId);

    /**
     * 查询执行时间最长的N个步骤实例（用于性能分析）
     * @param limit 返回记录数
     * @return 步骤实例列表
     */
    @Query("SELECT asi FROM AccountingStepInstance asi WHERE asi.startTime IS NOT NULL AND asi.endTime IS NOT NULL ORDER BY (asi.endTime - asi.startTime) DESC")
    List<AccountingStepInstance> findTopLongestRunningSteps(@Param("limit") int limit);

    /**
     * 查询JSON输入参数(step_input_parameters)中包含特定键值的步骤实例
     * 注意：此查询语法需要根据实际数据库调整（MySQL/PostgreSQL）
     * 此处以MySQL为例
     */
    @Query(value = "SELECT * FROM accounting_step_instance WHERE JSON_CONTAINS(step_input_parameters, :value, :keyPath)", nativeQuery = true)
    List<AccountingStepInstance> findByInputParametersContains(@Param("keyPath") String keyPath, @Param("value") String value);

    /**
     * 查询错误信息(error_message)不为空的步骤实例
     * @return 步骤实例列表
     */
    List<AccountingStepInstance> findByErrorMessageIsNotNull();
}