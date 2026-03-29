package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.PerformanceDatum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 绩效数据(PerformanceDatum) 数据访问接口
 * 对应表：performance_data
 * 存储核算部门的KPI实际完成值及相关元数据。
 */
@Repository
public interface PerformanceDatumRepository extends JpaRepository<PerformanceDatum, Integer>, JpaSpecificationExecutor<PerformanceDatum> {

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有绩效数据
     * @param accountingDeptId 核算部门ID
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 根据核算部门ID查询，并按数据日期倒序排列
     * @param accountingDeptId 核算部门ID
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByAccountingDept_IdOrderByDataDateDesc(Integer accountingDeptId);

    // ==================== 基于KPI指标(kpi)的查询 ====================

    /**
     * 根据KPI指标ID查询所有绩效数据
     * @param kpiId KPI指标ID
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByKpi_Id(Integer kpiId);

    /**
     * 根据KPI指标ID查询，并按数据日期倒序排列
     * @param kpiId KPI指标ID
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByKpi_IdOrderByDataDateDesc(Integer kpiId);

    // ==================== 基于组合关联的查询 ====================

    /**
     * 根据核算部门ID和KPI指标ID查询绩效数据
     * @param accountingDeptId 核算部门ID
     * @param kpiId KPI指标ID
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByAccountingDept_IdAndKpi_Id(Integer accountingDeptId, Integer kpiId);

    /**
     * 根据核算部门、KPI、数据日期精确查询绩效数据
     * @param accountingDeptId 核算部门ID
     * @param kpiId KPI指标ID
     * @param dataDate 数据日期
     * @return 绩效数据（Optional包装，一个部门一个KPI一天通常只有一条数据）
     */
    Optional<PerformanceDatum> findByAccountingDept_IdAndKpi_IdAndDataDate(Integer accountingDeptId, Integer kpiId, LocalDate dataDate);

    /**
     * 检查指定的核算部门、KPI、数据日期组合是否已存在绩效数据
     * @param accountingDeptId 核算部门ID
     * @param kpiId KPI指标ID
     * @param dataDate 数据日期
     * @return 是否存在
     */
    boolean existsByAccountingDept_IdAndKpi_IdAndDataDate(Integer accountingDeptId, Integer kpiId, LocalDate dataDate);

    // ==================== 基于数据日期(data_date)的查询 ====================

    /**
     * 查询指定日期的所有绩效数据
     * @param dataDate 数据日期
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByDataDate(LocalDate dataDate);

    /**
     * 查询数据日期在指定日期之后的绩效数据
     * @param afterDate 日期
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByDataDateAfter(LocalDate afterDate);

    /**
     * 查询数据日期在指定日期之前的绩效数据
     * @param beforeDate 日期
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByDataDateBefore(LocalDate beforeDate);

    /**
     * 查询数据日期在指定时间范围内的绩效数据
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByDataDateBetween(LocalDate startDate, LocalDate endDate);

    // ==================== 基于实际值(actual_value)的查询 ====================

    /**
     * 查询实际值大于等于指定值的绩效数据
     * @param minValue 最小值
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByActualValueGreaterThanEqual(BigDecimal minValue);

    /**
     * 查询实际值小于等于指定值的绩效数据
     * @param maxValue 最大值
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByActualValueLessThanEqual(BigDecimal maxValue);

    /**
     * 查询实际值在指定范围内的绩效数据
     * @param minValue 最小值
     * @param maxValue 最大值
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByActualValueBetween(BigDecimal minValue, BigDecimal maxValue);

    // ==================== 基于数据周期类型(data_cycle_type)的查询 ====================

    /**
     * 根据数据周期类型查询绩效数据
     * @param dataCycleType 数据周期类型
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByDataCycleType(String dataCycleType);

    // ==================== 基于导入批次(import_batch_number)的查询 ====================

    /**
     * 根据导入批次号查询绩效数据
     * @param importBatchNumber 导入批次号
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByImportBatchNumber(String importBatchNumber);

    // ==================== 基于数据源(data_source)的查询 ====================

    /**
     * 根据数据源查询绩效数据
     * @param dataSource 数据源
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByDataSource(String dataSource);

    // ==================== 基于审核状态(approval_status)的查询 ====================

    /**
     * 根据审核状态查询绩效数据
     * @param approvalStatus 审核状态
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByApprovalStatus(String approvalStatus);

    /**
     * 查询状态在给定列表中的所有绩效数据
     * @param statusList 状态列表
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByApprovalStatusIn(List<String> statusList);

    /**
     * 查询指定核算部门特定状态的绩效数据
     * @param accountingDeptId 核算部门ID
     * @param approvalStatus 审核状态
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByAccountingDept_IdAndApprovalStatus(Integer accountingDeptId, String approvalStatus);

    // ==================== 基于审批人(approver)的查询 ====================

    /**
     * 根据审批人用户ID查询其审批的所有绩效数据
     * @param approverId 审批人用户ID
     * @return 绩效数据列表
     */
    List<PerformanceDatum> findByApprover_Id(Integer approverId);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的绩效数据（end_time为null）
     * @return 当前有效的绩效数据列表
     */
    List<PerformanceDatum> findByEndTimeIsNull();

    /**
     * 查询指定核算部门当前有效的绩效数据
     * @param accountingDeptId 核算部门ID
     * @return 当前有效的绩效数据列表
     */
    List<PerformanceDatum> findByAccountingDept_IdAndEndTimeIsNull(Integer accountingDeptId);

    /**
     * 查询指定KPI当前有效的绩效数据
     * @param kpiId KPI指标ID
     * @return 当前有效的绩效数据列表
     */
    List<PerformanceDatum> findByKpi_IdAndEndTimeIsNull(Integer kpiId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定核算部门、指定KPI、指定日期、且当前有效的绩效数据
     * 用于获取某个部门某个KPI在某一天最终确认的数据
     * @param deptId 核算部门ID
     * @param kpiId KPI指标ID
     * @param date 数据日期
     * @return 绩效数据（Optional包装）
     */
    @Query("SELECT pd FROM PerformanceDatum pd WHERE pd.accountingDept.id = :deptId AND pd.kpi.id = :kpiId AND pd.dataDate = :date AND pd.endTime IS NULL")
    Optional<PerformanceDatum> findActiveDataByDeptKpiAndDate(@Param("deptId") Integer deptId, @Param("kpiId") Integer kpiId, @Param("date") LocalDate date);

    /**
     * 统计指定核算部门在指定时间段内，特定KPI的实际值总和
     * @param deptId 核算部门ID
     * @param kpiId KPI指标ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 实际值总和
     */
    @Query("SELECT SUM(pd.actualValue) FROM PerformanceDatum pd WHERE pd.accountingDept.id = :deptId AND pd.kpi.id = :kpiId AND pd.dataDate BETWEEN :startDate AND :endDate AND pd.endTime IS NULL")
    BigDecimal sumActualValueByDeptKpiAndPeriod(@Param("deptId") Integer deptId, @Param("kpiId") Integer kpiId, @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    /**
     * 查找实际值为空（null）的绩效数据
     * 用于数据完整性检查
     * @return 绩效数据列表
     */
    @Query("SELECT pd FROM PerformanceDatum pd WHERE pd.actualValue IS NULL")
    List<PerformanceDatum> findDataWithNullActualValue();

    /**
     * 根据描述信息(remark)模糊查询绩效数据
     * @param keyword 描述关键词
     * @return 绩效数据列表
     */
    @Query("SELECT pd FROM PerformanceDatum pd WHERE pd.remark LIKE %:keyword%")
    List<PerformanceDatum> findByRemarkContaining(@Param("keyword") String keyword);
}