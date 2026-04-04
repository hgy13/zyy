package com.hpzyy.jx.modules.admin.repository;

import com.hpzyy.jx.entity.EmployeePeriodAssignment;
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
 * 员工期间分配(EmployeePeriodAssignment) 数据访问接口
 * 对应表：employee_period_assignment
 * 记录员工在特定核算周期内，分配到具体核算部门的天数、权重等信息。
 */
@Repository
public interface EmployeePeriodAssignmentRepository extends JpaRepository<EmployeePeriodAssignment, Integer>, JpaSpecificationExecutor<EmployeePeriodAssignment> {

    // ==================== 基于员工(employee)的查询 ====================

    /**
     * 根据员工ID查询其所有期间分配记录
     * @param employeeId 员工ID
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByEmployee_Id(Integer employeeId);

    /**
     * 根据员工ID查询，并按创建时间倒序排列
     * 注意：此处按创建时间排序，如需按期间排序需关联查询
     * @param employeeId 员工ID
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByEmployee_IdOrderByCreatedAtDesc(Integer employeeId);

    // ==================== 基于核算期间(period)的查询 ====================

    /**
     * 根据核算期间ID查询所有员工分配记录
     * @param periodId 核算期间ID
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByPeriod_Id(Integer periodId);

    /**
     * 根据核算期间ID查询，并按员工ID排序
     * @param periodId 核算期间ID
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByPeriod_IdOrderByEmployee_IdAsc(Integer periodId);

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有期间分配记录
     * @param accountingDeptId 核算部门ID
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByAccountingDept_Id(Integer accountingDeptId);

    // ==================== 基于组合关联的查询 ====================

    /**
     * 根据员工ID和核算期间ID查询分配记录
     * @param employeeId 员工ID
     * @param periodId 核算期间ID
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByEmployee_IdAndPeriod_Id(Integer employeeId, Integer periodId);

    /**
     * 根据核算期间ID和核算部门ID查询分配记录
     * @param periodId 核算期间ID
     * @param accountingDeptId 核算部门ID
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByPeriod_IdAndAccountingDept_Id(Integer periodId, Integer accountingDeptId);

    /**
     * 根据员工、期间、部门三要素精确查询分配记录
     * @param employeeId 员工ID
     * @param periodId 核算期间ID
     * @param accountingDeptId 核算部门ID
     * @return 分配记录（Optional包装，一个员工在一个期间的一个部门应只有一条记录）
     */
    Optional<EmployeePeriodAssignment> findByEmployee_IdAndPeriod_IdAndAccountingDept_Id(Integer employeeId, Integer periodId, Integer accountingDeptId);

    /**
     * 检查指定的员工、期间、部门组合是否已存在分配记录
     * @param employeeId 员工ID
     * @param periodId 核算期间ID
     * @param accountingDeptId 核算部门ID
     * @return 是否存在
     */
    boolean existsByEmployee_IdAndPeriod_IdAndAccountingDept_Id(Integer employeeId, Integer periodId, Integer accountingDeptId);

    // ==================== 基于主部门标识(is_primary_dept)的查询 ====================

    /**
     * 查询所有主部门分配记录
     * @return 主部门分配记录列表
     */
    List<EmployeePeriodAssignment> findByIsPrimaryDeptTrue();

    /**
     * 查询指定员工的主部门分配记录
     * @param employeeId 员工ID
     * @return 主部门分配记录列表
     */
    List<EmployeePeriodAssignment> findByEmployee_IdAndIsPrimaryDeptTrue(Integer employeeId);

    /**
     * 查询指定期间内，员工的主部门分配记录
     * @param periodId 核算期间ID
     * @return 主部门分配记录列表
     */
    List<EmployeePeriodAssignment> findByPeriod_IdAndIsPrimaryDeptTrue(Integer periodId);

    // ==================== 基于实际工作天数(actual_assignment_days)的查询 ====================

    /**
     * 查询实际工作天数大于等于指定值的分配记录
     * @param minDays 最小天数
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByActualAssignmentDaysGreaterThanEqual(Integer minDays);

    /**
     * 查询实际工作天数小于等于指定值的分配记录
     * @param maxDays 最大天数
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByActualAssignmentDaysLessThanEqual(Integer maxDays);

    /**
     * 查询实际工作天数在指定范围内的分配记录
     * @param minDays 最小天数
     * @param maxDays 最大天数
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByActualAssignmentDaysBetween(Integer minDays, Integer maxDays);

    // ==================== 基于分配权重(allocation_weight)的查询 ====================

    /**
     * 查询分配权重大于等于指定值的记录
     * @param minWeight 最小权重
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByAllocationWeightGreaterThanEqual(BigDecimal minWeight);

    /**
     * 查询分配权重小于等于指定值的记录
     * @param maxWeight 最大权重
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByAllocationWeightLessThanEqual(BigDecimal maxWeight);

    // ==================== 基于计算时间(calculation_time)的查询 ====================

    /**
     * 查询计算时间晚于指定时间的记录
     * @param afterTime 时间点
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByCalculationTimeAfter(Instant afterTime);

    /**
     * 查询计算时间早于指定时间的记录
     * @param beforeTime 时间点
     * @return 期间分配记录列表
     */
    List<EmployeePeriodAssignment> findByCalculationTimeBefore(Instant beforeTime);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 统计指定员工在指定期间内的总分配权重（通常应等于1）
     * @param employeeId 员工ID
     * @param periodId 核算期间ID
     * @return 总分配权重
     */
    @Query("SELECT SUM(epa.allocationWeight) FROM EmployeePeriodAssignment epa WHERE epa.employee.id = :employeeId AND epa.period.id = :periodId")
    BigDecimal sumAllocationWeightByEmployeeAndPeriod(@Param("employeeId") Integer employeeId, @Param("periodId") Integer periodId);

    /**
     * 统计指定部门在指定期间内的总人力（按实际工作天数加权）
     * @param deptId 核算部门ID
     * @param periodId 核算期间ID
     * @return 总人力（人天）
     */
    @Query("SELECT SUM(epa.actualAssignmentDays) FROM EmployeePeriodAssignment epa WHERE epa.accountingDept.id = :deptId AND epa.period.id = :periodId")
    Integer sumActualDaysByDeptAndPeriod(@Param("deptId") Integer deptId, @Param("periodId") Integer periodId);

    /**
     * 查找指定期间内，分配权重异常的记录（例如：权重为0、大于1或为负数）
     * 用于数据质量检查
     * @return 期间分配记录列表
     */
    @Query("SELECT epa FROM EmployeePeriodAssignment epa WHERE epa.allocationWeight <= 0 OR epa.allocationWeight > 1")
    List<EmployeePeriodAssignment> findAbnormalAllocationWeights();

    /**
     * 查找指定员工最近一次（按计算时间）的期间分配记录
     * @param employeeId 员工ID
     * @return 期间分配记录（Optional包装）
     */
    @Query("SELECT epa FROM EmployeePeriodAssignment epa WHERE epa.employee.id = :employeeId AND epa.calculationTime IS NOT NULL ORDER BY epa.calculationTime DESC")
    Optional<EmployeePeriodAssignment> findLatestByEmployee(@Param("employeeId") Integer employeeId);
}