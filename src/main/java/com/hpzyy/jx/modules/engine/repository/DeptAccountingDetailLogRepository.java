package com.hpzyy.jx.modules.engine.repository;

import com.hpzyy.jx.entity.DeptAccountingDetailLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 * 部门核算明细日志(DeptAccountingDetailLog) 数据访问接口
 * 对应表：dept_accounting_detail_log
 * 用于记录核算过程中每一步的详细计算日志，便于审计和问题排查。
 */
@Repository
public interface DeptAccountingDetailLogRepository extends JpaRepository<DeptAccountingDetailLog, Integer>, JpaSpecificationExecutor<DeptAccountingDetailLog> {

    // ==================== 基于批次(batch)的查询 ====================

    /**
     * 根据核算批次ID查询所有明细日志
     * @param batchId 核算批次ID
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByBatch_Id(Integer batchId);

    /**
     * 根据核算批次ID查询，并按日志时间(log_time)升序排列
     * 用于按时间顺序查看批次的完整计算过程
     * @param batchId 核算批次ID
     * @return 按时间排序的明细日志列表
     */
    List<DeptAccountingDetailLog> findByBatch_IdOrderByLogTimeAsc(Integer batchId);

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有明细日志
     * @param accountingDeptId 核算部门ID
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 根据核算部门ID查询，并按日志时间倒序排列
     * 用于查看部门最新的核算日志
     * @param accountingDeptId 核算部门ID
     * @return 按时间倒序排列的明细日志列表
     */
    List<DeptAccountingDetailLog> findByAccountingDept_IdOrderByLogTimeDesc(Integer accountingDeptId);

    // ==================== 基于批次和部门的组合查询 ====================

    /**
     * 根据批次ID和部门ID查询明细日志
     * @param batchId 批次ID
     * @param deptId 部门ID
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByBatch_IdAndAccountingDept_Id(Integer batchId, Integer deptId);

    /**
     * 根据批次ID、部门ID查询，并按计算步骤(calculation_step)分组
     * 用于分析特定批次和部门的各计算步骤详情
     * @param batchId 批次ID
     * @param deptId 部门ID
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByBatch_IdAndAccountingDept_IdOrderByCalculationStepAsc(Integer batchId, Integer deptId);

    // ==================== 基于计算步骤(calculation_step)的查询 ====================

    /**
     * 根据计算步骤查询明细日志
     * @param calculationStep 计算步骤代码
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByCalculationStep(String calculationStep);

    /**
     * 根据计算步骤进行模糊查询
     * @param stepKeyword 计算步骤关键词
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByCalculationStepContaining(String stepKeyword);

    /**
     * 查询指定批次的特定计算步骤日志
     * @param batchId 批次ID
     * @param calculationStep 计算步骤
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByBatch_IdAndCalculationStep(Integer batchId, String calculationStep);

    // ==================== 基于规则ID(rule_id)的查询 ====================

    /**
     * 根据规则ID查询明细日志
     * @param ruleId 业务规则ID
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByRuleId(Integer ruleId);

    /**
     * 查询使用了任何规则的明细日志（rule_id不为null）
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByRuleIdIsNotNull();

    // ==================== 基于计算值(calculated_value)的查询 ====================

    /**
     * 查询计算值大于等于指定值的明细日志
     * @param minValue 最小值
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByCalculatedValueGreaterThanEqual(BigDecimal minValue);

    /**
     * 查询计算值小于等于指定值的明细日志
     * @param maxValue 最大值
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByCalculatedValueLessThanEqual(BigDecimal maxValue);

    /**
     * 查询计算值在指定范围内的明细日志
     * @param minValue 最小值
     * @param maxValue 最大值
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByCalculatedValueBetween(BigDecimal minValue, BigDecimal maxValue);

    // ==================== 基于日志时间(log_time)的查询 ====================

    /**
     * 查询日志时间晚于指定时间的明细日志
     * @param afterTime 时间点
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByLogTimeAfter(Instant afterTime);

    /**
     * 查询日志时间早于指定时间的明细日志
     * @param beforeTime 时间点
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByLogTimeBefore(Instant beforeTime);

    /**
     * 查询日志时间在指定时间范围内的明细日志
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 明细日志列表
     */
    List<DeptAccountingDetailLog> findByLogTimeBetween(Instant startTime, Instant endTime);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 统计指定批次的总计算值
     * @param batchId 批次ID
     * @return 总计算值
     */
    @Query("SELECT SUM(d.calculatedValue) FROM DeptAccountingDetailLog d WHERE d.batch.id = :batchId")
    BigDecimal sumCalculatedValueByBatch(@Param("batchId") Integer batchId);

    /**
     * 统计指定批次中各部门的计算值总和
     * @param batchId 批次ID
     * @return 包含部门ID和计算值总和的列表
     */
    @Query("SELECT d.accountingDept.id, SUM(d.calculatedValue) FROM DeptAccountingDetailLog d WHERE d.batch.id = :batchId GROUP BY d.accountingDept.id")
    List<Object[]> sumCalculatedValueByDeptInBatch(@Param("batchId") Integer batchId);

    /**
     * 查询指定批次中，各计算步骤的执行次数
     * @param batchId 批次ID
     * @return 包含计算步骤和执行次数的列表
     */
    @Query("SELECT d.calculationStep, COUNT(d) FROM DeptAccountingDetailLog d WHERE d.batch.id = :batchId GROUP BY d.calculationStep")
    List<Object[]> countStepsByBatch(@Param("batchId") Integer batchId);

    /**
     * 查找计算值异常（如为负数）的明细日志
     * 用于数据质量检查
     * @return 明细日志列表
     */
    @Query("SELECT d FROM DeptAccountingDetailLog d WHERE d.calculatedValue < 0")
    List<DeptAccountingDetailLog> findNegativeCalculatedValues();
}