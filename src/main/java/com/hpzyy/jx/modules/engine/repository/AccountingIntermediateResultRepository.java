package com.hpzyy.jx.modules.engine.repository;
import com.hpzyy.jx.entity.AccountingIntermediateResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 核算中间结果(AccountingIntermediateResult) 数据访问接口
 * 对应表：accounting_intermediate_result
 */
@Repository
public interface AccountingIntermediateResultRepository extends JpaRepository<AccountingIntermediateResult, Integer>, JpaSpecificationExecutor<AccountingIntermediateResult> {

    // ==================== 基于批次(batch)的查询 ====================

    /**
     * 根据批次ID查询所有中间结果
     * @param batchId 核算批次ID
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByBatch_Id(Integer batchId);

    /**
     * 根据批次ID和步骤代码查询中间结果
     * @param batchId 核算批次ID
     * @param stepCode 步骤代码
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByBatch_IdAndStepCode(Integer batchId, String stepCode);

    /**
     * 根据批次ID、步骤代码和核算部门ID查询中间结果
     * @param batchId 核算批次ID
     * @param stepCode 步骤代码
     * @param accountingDeptId 核算部门ID
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByBatch_IdAndStepCodeAndAccountingDeptId(Integer batchId, String stepCode, Integer accountingDeptId);

    // ==================== 基于步骤(step_code)的查询 ====================

    /**
     * 根据步骤代码查询所有中间结果
     * @param stepCode 步骤代码
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByStepCode(String stepCode);

    /**
     * 根据步骤代码模糊查询
     * @param stepCodeKeyword 步骤代码关键词
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByStepCodeContaining(String stepCodeKeyword);

    // ==================== 基于核算部门(accounting_dept_id)的查询 ====================

    /**
     * 根据核算部门ID查询所有中间结果
     * @param accountingDeptId 核算部门ID
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByAccountingDeptId(Integer accountingDeptId);

    /**
     * 根据核算部门ID和步骤代码查询中间结果
     * @param accountingDeptId 核算部门ID
     * @param stepCode 步骤代码
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByAccountingDeptIdAndStepCode(Integer accountingDeptId, String stepCode);

    // ==================== 基于结果类型(result_type)的查询 ====================

    /**
     * 根据结果类型查询中间结果
     * @param resultType 结果类型
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByResultType(String resultType);

    /**
     * 根据结果类型模糊查询
     * @param resultTypeKeyword 结果类型关键词
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByResultTypeContaining(String resultTypeKeyword);

    /**
     * 根据批次ID和结果类型查询中间结果
     * @param batchId 批次ID
     * @param resultType 结果类型
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByBatch_IdAndResultType(Integer batchId, String resultType);

    // ==================== 基于结果值(result_value)的查询 ====================

    /**
     * 查询结果值大于等于指定值的中间结果
     * @param minValue 最小值
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByResultValueGreaterThanEqual(BigDecimal minValue);

    /**
     * 查询结果值小于等于指定值的中间结果
     * @param maxValue 最大值
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByResultValueLessThanEqual(BigDecimal maxValue);

    /**
     * 查询结果值在指定范围内的中间结果
     * @param minValue 最小值
     * @param maxValue 最大值
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByResultValueBetween(BigDecimal minValue, BigDecimal maxValue);

    // ==================== 基于生成时间(generation_time)的查询 ====================

    /**
     * 查询生成时间晚于指定时间的中间结果
     * @param afterTime 时间点
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByGenerationTimeAfter(Instant afterTime);

    /**
     * 查询生成时间早于指定时间的中间结果
     * @param beforeTime 时间点
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByGenerationTimeBefore(Instant beforeTime);

    /**
     * 查询生成时间在指定时间范围内的中间结果
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 中间结果列表
     */
    List<AccountingIntermediateResult> findByGenerationTimeBetween(Instant startTime, Instant endTime);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定批次中，特定步骤的最新中间结果（按生成时间倒序）
     * @param batchId 批次ID
     * @param stepCode 步骤代码
     * @return 最新的中间结果（Optional包装）
     */
    @Query("SELECT r FROM AccountingIntermediateResult r WHERE r.batch.id = :batchId AND r.stepCode = :stepCode ORDER BY r.generationTime DESC")
    Optional<AccountingIntermediateResult> findLatestByBatchAndStep(@Param("batchId") Integer batchId, @Param("stepCode") String stepCode);

    /**
     * 查询指定批次中，所有不同步骤的代码列表
     * @param batchId 批次ID
     * @return 步骤代码列表
     */
    @Query("SELECT DISTINCT r.stepCode FROM AccountingIntermediateResult r WHERE r.batch.id = :batchId")
    List<String> findDistinctStepCodesByBatch(@Param("batchId") Integer batchId);

    /**
     * 查询指定批次和部门的所有中间结果，按步骤代码分组并求和结果值
     * @param batchId 批次ID
     * @param deptId 部门ID
     * @return 分组求和结果列表
     */
    @Query("SELECT r.stepCode, SUM(r.resultValue) FROM AccountingIntermediateResult r WHERE r.batch.id = :batchId AND r.accountingDeptId = :deptId GROUP BY r.stepCode")
    List<Object[]> sumResultValueByStepForBatchAndDept(@Param("batchId") Integer batchId, @Param("deptId") Integer deptId);

    /**
     * 查询JSON详情(result_detail)中包含特定键值的中间结果
     * 注意：此查询语法可能因数据库而异（MySQL的JSON_CONTAINS或PostgreSQL的@>运算符）
     * 此处以MySQL为例
     */
    @Query(value = "SELECT * FROM accounting_intermediate_result WHERE JSON_CONTAINS(result_detail, :value, :keyPath)", nativeQuery = true)
    List<AccountingIntermediateResult> findByJsonDetailContains(@Param("keyPath") String keyPath, @Param("value") String value);
}