package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.AccountingDeptKpi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 核算部门KPI绑定(AccountingDeptKpi) 数据访问接口
 * 对应表：accounting_dept_kpi
 */
@Repository
public interface AccountingDeptKpiRepository extends JpaRepository<AccountingDeptKpi, Integer>, JpaSpecificationExecutor<AccountingDeptKpi> {

    // ==================== 基于关联实体的查询 ====================

    /**
     * 根据核算部门ID查询所有KPI绑定记录
     * @param accountingDeptId 核算部门ID
     * @return 绑定记录列表
     */
    List<AccountingDeptKpi> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 根据KPI指标ID查询所有绑定记录
     * @param kpiId KPI指标ID
     * @return 绑定记录列表
     */
    List<AccountingDeptKpi> findByKpi_Id(Integer kpiId);

    /**
     * 根据创建者用户ID查询其创建的所有绑定记录
     * @param creatorId 创建者用户ID
     * @return 绑定记录列表
     */
    List<AccountingDeptKpi> findByCreator_Id(Integer creatorId);

    /**
     * 查询指定核算部门与KPI指标的绑定关系（精确匹配）
     * @param accountingDeptId 核算部门ID
     * @param kpiId KPI指标ID
     * @return 绑定关系（Optional包装）
     */
    Optional<AccountingDeptKpi> findByAccountingDept_IdAndKpi_Id(Integer accountingDeptId, Integer kpiId);

    /**
     * 检查指定的核算部门与KPI组合是否已存在绑定
     * @param accountingDeptId 核算部门ID
     * @param kpiId KPI指标ID
     * @return 是否存在绑定
     */
    boolean existsByAccountingDept_IdAndKpi_Id(Integer accountingDeptId, Integer kpiId);

    // ==================== 基于考核周期的查询 ====================

    /**
     * 查询指定考核年月的所有KPI绑定记录
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @return 绑定记录列表
     */
    List<AccountingDeptKpi> findByAssessmentYearAndAssessmentMonth(Integer assessmentYear, Integer assessmentMonth);

    /**
     * 查询指定核算部门在特定考核年月的KPI绑定
     * @param accountingDeptId 核算部门ID
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @return 绑定记录列表
     */
    List<AccountingDeptKpi> findByAccountingDept_IdAndAssessmentYearAndAssessmentMonth(Integer accountingDeptId, Integer assessmentYear, Integer assessmentMonth);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的KPI绑定记录（end_time为null）
     * @return 有效的绑定记录列表
     */
    List<AccountingDeptKpi> findByEndTimeIsNull();

    /**
     * 查询指定核算部门所有当前有效的KPI绑定
     * @param accountingDeptId 核算部门ID
     * @return 有效的KPI绑定列表
     */
    List<AccountingDeptKpi> findByAccountingDept_IdAndEndTimeIsNull(Integer accountingDeptId);

    /**
     * 查询指定核算部门、特定考核周期、且当前有效的KPI绑定
     * @param accountingDeptId 核算部门ID
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @return 绑定记录列表
     */
    List<AccountingDeptKpi> findByAccountingDept_IdAndAssessmentYearAndAssessmentMonthAndEndTimeIsNull(Integer accountingDeptId, Integer assessmentYear, Integer assessmentMonth);

    /**
     * 查询创建者创建的、当前仍有效的所有KPI绑定
     * @param creatorId 创建者用户ID
     * @return 绑定记录列表
     */
    List<AccountingDeptKpi> findByCreator_IdAndEndTimeIsNull(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点对指定部门有效的KPI绑定
     * 业务逻辑：绑定在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param deptId 核算部门ID
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的KPI绑定列表
     */
    @Query("SELECT ak FROM AccountingDeptKpi ak WHERE ak.accountingDept.id = :deptId AND ak.startTime <= :targetTime AND (ak.endTime IS NULL OR ak.endTime > :targetTime)")
    List<AccountingDeptKpi> findActiveBindingsForDeptAtTime(@Param("deptId") Integer deptId, @Param("targetTime") Instant targetTime);

    /**
     * 查询指定KPI指标在所有部门中的当前有效绑定
     * @param kpiId KPI指标ID
     * @return 有效的绑定记录列表
     */
    @Query("SELECT ak FROM AccountingDeptKpi ak WHERE ak.kpi.id = :kpiId AND ak.endTime IS NULL")
    List<AccountingDeptKpi> findActiveBindingsByKpiId(@Param("kpiId") Integer kpiId);


}