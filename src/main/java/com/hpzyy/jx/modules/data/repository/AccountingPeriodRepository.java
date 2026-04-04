package com.hpzyy.jx.modules.data.repository;

import com.hpzyy.jx.entity.AccountingPeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 核算期间(AccountingPeriod) 数据访问接口
 * 对应表：accounting_period
 */
@Repository
public interface AccountingPeriodRepository extends JpaRepository<AccountingPeriod, Integer>, JpaSpecificationExecutor<AccountingPeriod> {

    // ==================== 基于考核周期的精确查询 ====================

    /**
     * 根据考核年份和月份精确查询核算期间
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @return 核算期间（Optional包装）
     */
    Optional<AccountingPeriod> findByAssessmentYearAndAssessmentMonth(Integer assessmentYear, Integer assessmentMonth);

    /**
     * 检查指定的考核年份和月份是否已存在核算期间
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @return 是否存在
     */
    boolean existsByAssessmentYearAndAssessmentMonth(Integer assessmentYear, Integer assessmentMonth);

    /**
     * 根据考核年份查询所有期间
     * @param assessmentYear 考核年份
     * @return 期间列表
     */
    List<AccountingPeriod> findByAssessmentYear(Integer assessmentYear);

    // ==================== 基于期间状态(period_status)的查询 ====================

    /**
     * 根据期间状态查询
     * @param periodStatus 期间状态（如：未开始、进行中、已结束、已锁定）
     * @return 期间列表
     */
    List<AccountingPeriod> findByPeriodStatus(String periodStatus);

    /**
     * 根据考核年份和期间状态查询
     * @param assessmentYear 考核年份
     * @param periodStatus 期间状态
     * @return 期间列表
     */
    List<AccountingPeriod> findByAssessmentYearAndPeriodStatus(Integer assessmentYear, String periodStatus);

    /**
     * 查询状态在给定列表中的所有期间
     * @param statusList 状态列表
     * @return 期间列表
     */
    List<AccountingPeriod> findByPeriodStatusIn(List<String> statusList);

    // ==================== 基于数据锁定状态的查询 ====================

    /**
     * 查询所有已锁定的期间（lock_data_version = true）
     * @return 已锁定期间列表
     */
    List<AccountingPeriod> findByLockDataVersionTrue();

    /**
     * 查询所有未锁定的期间（lock_data_version = false 或 null）
     * @return 未锁定期间列表
     */
    List<AccountingPeriod> findByLockDataVersionFalse();

    /**
     * 根据锁定用户查询其锁定的所有期间
     * @param lockUserId 锁定用户ID
     * @return 期间列表
     */
    List<AccountingPeriod> findByLockUser_Id(Integer lockUserId);

    // ==================== 基于日期范围的查询 ====================

    /**
     * 查询开始日期在指定日期之后的期间
     * @param afterDate 日期
     * @return 期间列表
     */
    List<AccountingPeriod> findByPeriodStartDateAfter(LocalDate afterDate);

    /**
     * 查询结束日期在指定日期之前的期间
     * @param beforeDate 日期
     * @return 期间列表
     */
    List<AccountingPeriod> findByPeriodEndDateBefore(LocalDate beforeDate);

    /**
     * 查询包含指定日期的期间（即 startDate <= targetDate <= endDate）
     * @param targetDate 目标日期
     * @return 期间列表
     */
    List<AccountingPeriod> findByPeriodStartDateLessThanEqualAndPeriodEndDateGreaterThanEqual(LocalDate targetDate, LocalDate targetDate2);

    /**
     * 查询开始日期在指定时间范围内的期间
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 期间列表
     */
    List<AccountingPeriod> findByPeriodStartDateBetween(LocalDate startDate, LocalDate endDate);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定年份的所有期间，按月份升序排列
     * @param assessmentYear 考核年份
     * @return 期间列表（按月份排序）
     */
    @Query("SELECT ap FROM AccountingPeriod ap WHERE ap.assessmentYear = :year ORDER BY ap.assessmentMonth ASC")
    List<AccountingPeriod> findByYearOrderByMonth(@Param("year") Integer assessmentYear);

    /**
     * 查找当前应该处于"进行中"状态的期间（基于当前系统日期）
     * 业务逻辑：当前日期在期间的开始日期和结束日期之间
     * @param currentDate 当前日期
     * @return 期间（Optional包装，理论上同一时间只应有一个进行中的期间）
     */
    @Query("SELECT ap FROM AccountingPeriod ap WHERE ap.periodStartDate <= :currentDate AND ap.periodEndDate >= :currentDate")
    Optional<AccountingPeriod> findCurrentPeriod(@Param("currentDate") LocalDate currentDate);

    /**
     * 查找下一个待开始的期间（按开始日期排序的第一个未来期间）
     * @param currentDate 当前日期
     * @return 期间（Optional包装）
     */
    @Query("SELECT ap FROM AccountingPeriod ap WHERE ap.periodStartDate > :currentDate AND ap.periodStatus = '未开始' ORDER BY ap.periodStartDate ASC")
    Optional<AccountingPeriod> findNextPendingPeriod(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询JSON快照字段中包含特定键值的期间
     * 注意：此查询语法需要根据实际数据库调整（MySQL/PostgreSQL）
     * 此处以查询收入快照为例
     */
    @Query(value = "SELECT * FROM accounting_period WHERE JSON_CONTAINS(income_data_version_snapshot, :value, :keyPath)", nativeQuery = true)
    List<AccountingPeriod> findByIncomeSnapshotContains(@Param("keyPath") String keyPath, @Param("value") String value);
}