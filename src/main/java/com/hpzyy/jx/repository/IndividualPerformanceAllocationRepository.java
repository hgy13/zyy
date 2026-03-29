package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.IndividualPerformanceAllocation;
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
 * 个人绩效分配(IndividualPerformanceAllocation) 数据访问接口
 * 对应表：individual_performance_allocation
 */
@Repository
public interface IndividualPerformanceAllocationRepository extends JpaRepository<IndividualPerformanceAllocation, Integer>, JpaSpecificationExecutor<IndividualPerformanceAllocation> {

    // ==================== 基于关联的部门绩效结果(accounting_dept_result)的查询 ====================

    /**
     * 根据部门绩效结果ID查询所有个人分配明细
     * @param accountingDeptResultId 部门绩效结果ID
     * @return 个人分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAccountingDeptResult_Id(Integer accountingDeptResultId);

    /**
     * 根据部门绩效结果ID查询，并按实际分配金额倒序排列
     * @param accountingDeptResultId 部门绩效结果ID
     * @return 个人分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAccountingDeptResult_IdOrderByActualAllocatedAmountDesc(Integer accountingDeptResultId);

    // ==================== 基于员工(employee)的查询 ====================

    /**
     * 根据员工ID查询其所有绩效分配记录
     * @param employeeId 员工ID
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByEmployee_Id(Integer employeeId);

    /**
     * 根据员工ID查询，并按创建时间倒序排列
     * @param employeeId 员工ID
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByEmployee_IdOrderByCreatedAtDesc(Integer employeeId);

    // ==================== 基于核算期间(period)的查询 ====================

    /**
     * 根据核算期间ID查询所有个人分配记录
     * @param periodId 核算期间ID
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByPeriod_Id(Integer periodId);

    // ==================== 基于分配部门(assigned_accounting_dept)的查询 ====================

    /**
     * 根据分配部门ID查询所有个人分配记录
     * @param assignedAccountingDeptId 分配部门ID
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAssignedAccountingDept_Id(Integer assignedAccountingDeptId);

    // ==================== 基于多关联的组合查询 ====================

    /**
     * 根据员工ID和核算期间ID查询绩效分配记录
     * @param employeeId 员工ID
     * @param periodId 核算期间ID
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByEmployee_IdAndPeriod_Id(Integer employeeId, Integer periodId);

    /**
     * 根据分配部门ID和核算期间ID查询绩效分配记录
     * @param assignedAccountingDeptId 分配部门ID
     * @param periodId 核算期间ID
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAssignedAccountingDept_IdAndPeriod_Id(Integer assignedAccountingDeptId, Integer periodId);

    /**
     * 根据员工、期间、分配部门三要素精确查询分配记录
     * @param employeeId 员工ID
     * @param periodId 核算期间ID
     * @param assignedAccountingDeptId 分配部门ID
     * @return 分配记录（Optional包装）
     */
    Optional<IndividualPerformanceAllocation> findByEmployee_IdAndPeriod_IdAndAssignedAccountingDept_Id(Integer employeeId, Integer periodId, Integer assignedAccountingDeptId);

    // ==================== 基于金额的查询 ====================

    /**
     * 查询部门分配金额大于等于指定值的记录
     * @param minAmount 最小金额
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByDeptAllocatedAmountGreaterThanEqual(BigDecimal minAmount);

    /**
     * 查询部门分配金额小于等于指定值的记录
     * @param maxAmount 最大金额
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByDeptAllocatedAmountLessThanEqual(BigDecimal maxAmount);

    /**
     * 查询实际分配金额大于等于指定值的记录
     * @param minAmount 最小金额
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByActualAllocatedAmountGreaterThanEqual(BigDecimal minAmount);

    /**
     * 查询实际分配金额小于等于指定值的记录
     * @param maxAmount 最大金额
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByActualAllocatedAmountLessThanEqual(BigDecimal maxAmount);

    // ==================== 基于分配权重(allocation_weight)的查询 ====================

    /**
     * 查询分配权重大于等于指定值的记录
     * @param minWeight 最小权重
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAllocationWeightGreaterThanEqual(BigDecimal minWeight);

    /**
     * 查询分配权重小于等于指定值的记录
     * @param maxWeight 最大权重
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAllocationWeightLessThanEqual(BigDecimal maxWeight);

    // ==================== 基于文本字段的查询 ====================

    /**
     * 根据分配者角色查询记录
     * @param allocatorRole 分配者角色
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAllocatorRole(String allocatorRole);

    /**
     * 根据分配阶段查询记录
     * @param allocationStage 分配阶段
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAllocationStage(String allocationStage);

    /**
     * 根据绩效成分进行模糊查询
     * @param performanceComponentKeyword 绩效成分关键词
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByPerformanceComponentContaining(String performanceComponentKeyword);

    /**
     * 根据分配描述进行模糊查询
     * @param allocationDescriptionKeyword 分配描述关键词
     * @return 绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAllocationDescriptionContaining(String allocationDescriptionKeyword);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的绩效分配记录（end_time为null）
     * @return 当前有效的绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByEndTimeIsNull();

    /**
     * 查询指定员工当前有效的绩效分配记录
     * @param employeeId 员工ID
     * @return 当前有效的绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByEmployee_IdAndEndTimeIsNull(Integer employeeId);

    /**
     * 查询指定部门当前有效的绩效分配记录
     * @param assignedAccountingDeptId 分配部门ID
     * @return 当前有效的绩效分配明细列表
     */
    List<IndividualPerformanceAllocation> findByAssignedAccountingDept_IdAndEndTimeIsNull(Integer assignedAccountingDeptId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 统计指定员工在指定期间内的总实际分配金额
     * @param employeeId 员工ID
     * @param periodId 核算期间ID
     * @return 总实际分配金额
     */
    @Query("SELECT SUM(ipa.actualAllocatedAmount) FROM IndividualPerformanceAllocation ipa WHERE ipa.employee.id = :employeeId AND ipa.period.id = :periodId")
    BigDecimal sumActualAllocatedAmountByEmployeeAndPeriod(@Param("employeeId") Integer employeeId, @Param("periodId") Integer periodId);

    /**
     * 统计指定部门在指定期间内的总分配金额（按员工汇总）
     * @param deptId 分配部门ID
     * @param periodId 核算期间ID
     * @return 包含员工ID和总金额的列表
     */
    @Query("SELECT ipa.employee.id, SUM(ipa.actualAllocatedAmount) FROM IndividualPerformanceAllocation ipa WHERE ipa.assignedAccountingDept.id = :deptId AND ipa.period.id = :periodId GROUP BY ipa.employee.id")
    List<Object[]> sumAmountByEmployeeForDeptAndPeriod(@Param("deptId") Integer deptId, @Param("periodId") Integer periodId);

    /**
     * 查找指定期间内，实际分配金额排名前N的员工
     * @param periodId 核算期间ID
     * @param limit 返回记录数
     * @return 绩效分配明细列表
     */
    @Query("SELECT ipa FROM IndividualPerformanceAllocation ipa WHERE ipa.period.id = :periodId ORDER BY ipa.actualAllocatedAmount DESC")
    List<IndividualPerformanceAllocation> findTopByPeriodOrderByAmount(@Param("periodId") Integer periodId, @Param("limit") int limit);
}