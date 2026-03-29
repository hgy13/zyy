package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.AccountingDeptPerformanceResult;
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
 * 核算部门绩效考核结果(AccountingDeptPerformanceResult) 数据访问接口
 * 对应表：accounting_dept_performance_result
 */
@Repository
public interface AccountingDeptPerformanceResultRepository extends JpaRepository<AccountingDeptPerformanceResult, Integer>, JpaSpecificationExecutor<AccountingDeptPerformanceResult> {

    // ==================== 基础及关联查询 ====================

    /**
     * 根据核算部门ID查询所有绩效结果
     * @param accountingDeptId 核算部门ID
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 根据核算用户ID查询其核算的所有结果
     * @param accountingUserId 核算用户ID
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAccountingUser_Id(Integer accountingUserId);

    /**
     * 根据发布者用户ID查询其发布的所有结果
     * @param publisherId 发布者用户ID
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByPublisher_Id(Integer publisherId);

    // ==================== 基于考核周期的查询 ====================

    /**
     * 查询指定考核年月的所有绩效结果
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAssessmentYearAndAssessmentMonth(Integer assessmentYear, Integer assessmentMonth);

    /**
     * 查询指定核算部门在特定考核年月的绩效结果
     * @param accountingDeptId 核算部门ID
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @return 绩效结果（Optional包装，理论上一个部门每月最多一条结果）
     */
    Optional<AccountingDeptPerformanceResult> findByAccountingDept_IdAndAssessmentYearAndAssessmentMonth(Integer accountingDeptId, Integer assessmentYear, Integer assessmentMonth);

    /**
     * 查询指定年份的所有绩效结果
     * @param assessmentYear 考核年份
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAssessmentYear(Integer assessmentYear);

    // ==================== 基于核算状态(accounting_status)的查询 ====================

    /**
     * 根据核算状态查询绩效结果
     * @param accountingStatus 核算状态（如：草稿、已核算、已发布）
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAccountingStatus(String accountingStatus);

    /**
     * 查询指定核算部门特定状态的绩效结果
     * @param accountingDeptId 核算部门ID
     * @param accountingStatus 核算状态
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAccountingDept_IdAndAccountingStatus(Integer accountingDeptId, String accountingStatus);

    /**
     * 查询指定考核周期特定状态的绩效结果
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @param accountingStatus 核算状态
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAssessmentYearAndAssessmentMonthAndAccountingStatus(Integer assessmentYear, Integer assessmentMonth, String accountingStatus);

    /**
     * 查询状态在给定列表中的所有绩效结果（常用于批量操作）
     * @param statusList 状态列表
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAccountingStatusIn(List<String> statusList);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的绩效结果记录（end_time为null）
     * @return 有效的绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByEndTimeIsNull();

    /**
     * 查询指定核算部门当前有效的绩效结果
     * @param accountingDeptId 核算部门ID
     * @return 有效的绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByAccountingDept_IdAndEndTimeIsNull(Integer accountingDeptId);

    // ==================== 基于金额范围的查询 ====================

    /**
     * 查询总分数大于等于指定值的绩效结果
     * @param minScore 最低分数
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByTotalScoreGreaterThanEqual(BigDecimal minScore);

    /**
     * 查询总分数小于等于指定值的绩效结果
     * @param maxScore 最高分数
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByTotalScoreLessThanEqual(BigDecimal maxScore);

    /**
     * 查询总绩效金额大于等于指定值的绩效结果
     * @param minAmount 最低绩效金额
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByTotalPerformanceAmountGreaterThanEqual(BigDecimal minAmount);

    /**
     * 查询科室利润大于等于指定值的绩效结果
     * @param minProfit 最低利润
     * @return 绩效结果列表
     */
    List<AccountingDeptPerformanceResult> findByDeptProfitGreaterThanEqual(BigDecimal minProfit);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询某个核算部门在指定时间段内的所有绩效结果（用于趋势分析）
     * @param deptId 核算部门ID
     * @param startYear 开始年份
     * @param startMonth 开始月份
     * @param endYear 结束年份
     * @param endMonth 结束月份
     * @return 绩效结果列表（按时间倒序排列）
     */
    @Query("SELECT r FROM AccountingDeptPerformanceResult r WHERE r.accountingDept.id = :deptId " +
            "AND (r.assessmentYear > :startYear OR (r.assessmentYear = :startYear AND r.assessmentMonth >= :startMonth)) " +
            "AND (r.assessmentYear < :endYear OR (r.assessmentYear = :endYear AND r.assessmentMonth <= :endMonth)) " +
            "ORDER BY r.assessmentYear DESC, r.assessmentMonth DESC")
    List<AccountingDeptPerformanceResult> findByDeptAndPeriod(@Param("deptId") Integer deptId,
                                                              @Param("startYear") Integer startYear,
                                                              @Param("startMonth") Integer startMonth,
                                                              @Param("endYear") Integer endYear,
                                                              @Param("endMonth") Integer endMonth);

    /**
     * 查询已发布的、且总绩效金额最高的前N条记录（用于排行榜）
     * @param limit 返回记录数
     * @return 绩效结果列表
     */
    @Query("SELECT r FROM AccountingDeptPerformanceResult r WHERE r.accountingStatus = '已发布' ORDER BY r.totalPerformanceAmount DESC")
    List<AccountingDeptPerformanceResult> findTopPerformers(@Param("limit") int limit);

    /**
     * 查询指定考核周期内，状态为“已发布”的所有绩效结果
     * @param year 考核年份
     * @param month 考核月份
     * @return 绩效结果列表
     */
    @Query("SELECT r FROM AccountingDeptPerformanceResult r WHERE r.assessmentYear = :year AND r.assessmentMonth = :month AND r.accountingStatus = '已发布'")
    List<AccountingDeptPerformanceResult> findPublishedResultsByPeriod(@Param("year") Integer year, @Param("month") Integer month);

    /**
     * 统计指定核算部门的总绩效金额
     * @param deptId 核算部门ID
     * @return 总绩效金额
     */
    @Query("SELECT SUM(r.totalPerformanceAmount) FROM AccountingDeptPerformanceResult r WHERE r.accountingDept.id = :deptId AND r.accountingStatus = '已发布'")
    BigDecimal sumTotalPerformanceAmountByDept(@Param("deptId") Integer deptId);
}