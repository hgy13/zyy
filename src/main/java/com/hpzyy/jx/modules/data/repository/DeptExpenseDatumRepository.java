package com.hpzyy.jx.modules.data.repository;

import com.hpzyy.jx.modules.data.DeptExpenseDatum;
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
 * 部门费用数据(DeptExpenseDatum) 数据访问接口
 * 对应表：dept_expense_data
 */
@Repository
public interface DeptExpenseDatumRepository extends JpaRepository<DeptExpenseDatum, Integer>, JpaSpecificationExecutor<DeptExpenseDatum> {

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有费用数据
     * @param accountingDeptId 核算部门ID
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 根据核算部门ID查询，并按数据年月和数据版本排序
     * @param accountingDeptId 核算部门ID
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByAccountingDept_IdOrderByDataYearDescDataMonthDescDataVersionDesc(Integer accountingDeptId);

    // ==================== 基于数据年月(data_year, data_month)的查询 ====================

    /**
     * 查询指定年月的所有费用数据
     * @param dataYear 数据年份
     * @param dataMonth 数据月份
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByDataYearAndDataMonth(Integer dataYear, Integer dataMonth);

    /**
     * 查询指定核算部门、指定年月的费用数据
     * @param accountingDeptId 核算部门ID
     * @param dataYear 数据年份
     * @param dataMonth 数据月份
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByAccountingDept_IdAndDataYearAndDataMonth(Integer accountingDeptId, Integer dataYear, Integer dataMonth);

    /**
     * 查询指定年份的所有费用数据
     * @param dataYear 数据年份
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByDataYear(Integer dataYear);

    // ==================== 基于费用项目(expense_item)的查询 ====================

    /**
     * 根据费用项目查询费用数据
     * @param expenseItem 费用项目
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByExpenseItem(String expenseItem);

    /**
     * 根据费用项目进行模糊查询
     * @param expenseItemKeyword 费用项目关键词
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByExpenseItemContaining(String expenseItemKeyword);

    /**
     * 根据核算部门和费用项目查询
     * @param accountingDeptId 核算部门ID
     * @param expenseItem 费用项目
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByAccountingDept_IdAndExpenseItem(Integer accountingDeptId, String expenseItem);

    // ==================== 基于数据版本(data_version)的查询 ====================

    /**
     * 根据数据版本查询费用数据
     * @param dataVersion 数据版本
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByDataVersion(String dataVersion);

    /**
     * 查询指定核算部门、指定年月、指定版本的费用数据
     * @param accountingDeptId 核算部门ID
     * @param dataYear 数据年份
     * @param dataMonth 数据月份
     * @param dataVersion 数据版本
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByAccountingDept_IdAndDataYearAndDataMonthAndDataVersion(Integer accountingDeptId, Integer dataYear, Integer dataMonth, String dataVersion);

    // ==================== 基于有效版本(is_effective_version)的查询 ====================

    /**
     * 查询所有有效版本的费用数据
     * @return 有效版本费用数据列表
     */
    List<DeptExpenseDatum> findByIsEffectiveVersionTrue();

    /**
     * 查询指定核算部门的有效版本费用数据
     * @param accountingDeptId 核算部门ID
     * @return 有效版本费用数据列表
     */
    List<DeptExpenseDatum> findByAccountingDept_IdAndIsEffectiveVersionTrue(Integer accountingDeptId);

    /**
     * 查询指定核算部门、指定年月、且为有效版本的费用数据
     * @param accountingDeptId 核算部门ID
     * @param dataYear 数据年份
     * @param dataMonth 数据月份
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByAccountingDept_IdAndDataYearAndDataMonthAndIsEffectiveVersionTrue(Integer accountingDeptId, Integer dataYear, Integer dataMonth);

    // ==================== 基于数据有效期(version_effective_time, version_expiration_time)的查询 ====================

    /**
     * 查询在指定时间点有效的费用数据版本
     * 业务逻辑：该版本在指定时间点已生效(version_effective_time <= targetTime) 且 尚未失效(version_expiration_time > targetTime 或为 null)
     * @param targetTime 指定的时间点
     * @return 在该时间点有效的费用数据列表
     */
    @Query("SELECT ded FROM DeptExpenseDatum ded WHERE ded.versionEffectiveTime <= :targetTime AND (ded.versionExpirationTime IS NULL OR ded.versionExpirationTime > :targetTime)")
    List<DeptExpenseDatum> findEffectiveVersionsAtTime(@Param("targetTime") Instant targetTime);

    // ==================== 基于审核状态(approval_status)的查询 ====================

    /**
     * 根据审核状态查询费用数据
     * @param approvalStatus 审核状态
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByApprovalStatus(String approvalStatus);

    /**
     * 查询状态在给定列表中的所有费用数据
     * @param statusList 状态列表
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByApprovalStatusIn(List<String> statusList);

    /**
     * 查询指定核算部门特定状态的费用数据
     * @param accountingDeptId 核算部门ID
     * @param approvalStatus 审核状态
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByAccountingDept_IdAndApprovalStatus(Integer accountingDeptId, String approvalStatus);

    // ==================== 基于费用金额(expense_amount)的查询 ====================

    /**
     * 查询费用金额大于等于指定值的费用数据
     * @param minAmount 最低金额
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByExpenseAmountGreaterThanEqual(BigDecimal minAmount);

    /**
     * 查询费用金额小于等于指定值的费用数据
     * @param maxAmount 最高金额
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByExpenseAmountLessThanEqual(BigDecimal maxAmount);

    // ==================== 基于数据源(data_source)的查询 ====================

    /**
     * 根据数据源查询费用数据
     * @param dataSource 数据源
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByDataSource(String dataSource);

    // ==================== 基于导入批次(import_batch_number)的查询 ====================

    /**
     * 根据导入批次号查询费用数据
     * @param importBatchNumber 导入批次号
     * @return 费用数据列表
     */
    List<DeptExpenseDatum> findByImportBatchNumber(String importBatchNumber);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 统计指定核算部门在指定时间段内的总费用
     * @param accountingDeptId 核算部门ID
     * @param startYear 开始年份
     * @param startMonth 开始月份
     * @param endYear 结束年份
     * @param endMonth 结束月份
     * @return 总费用
     */
    @Query("SELECT SUM(ded.expenseAmount) FROM DeptExpenseDatum ded WHERE ded.accountingDept.id = :deptId " +
           "AND (ded.dataYear > :startYear OR (ded.dataYear = :startYear AND ded.dataMonth >= :startMonth)) " +
           "AND (ded.dataYear < :endYear OR (ded.dataYear = :endYear AND ded.dataMonth <= :endMonth)) " +
           "AND ded.isEffectiveVersion = true")
    BigDecimal sumExpenseByDeptAndPeriod(@Param("deptId") Integer accountingDeptId,
                                         @Param("startYear") Integer startYear,
                                         @Param("startMonth") Integer startMonth,
                                         @Param("endYear") Integer endYear,
                                         @Param("endMonth") Integer endMonth);

    /**
     * 查找指定核算部门、指定年月、且当前有效的费用数据版本
     * 用于获取某个部门在特定月份最终确认的费用数据
     * @param deptId 核算部门ID
     * @param year 年份
     * @param month 月份
     * @return 费用数据（Optional包装）
     */
    @Query("SELECT ded FROM DeptExpenseDatum ded WHERE ded.accountingDept.id = :deptId AND ded.dataYear = :year AND ded.dataMonth = :month AND ded.isEffectiveVersion = true")
    Optional<DeptExpenseDatum> findEffectiveVersionByDeptAndPeriod(@Param("deptId") Integer deptId,
                                                                   @Param("year") Integer year,
                                                                   @Param("month") Integer month);
}