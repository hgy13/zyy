package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.EmployeeDeptAssignment;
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
 * 员工部门分配(EmployeeDeptAssignment) 数据访问接口
 * 对应表：employee_dept_assignment
 */
@Repository
public interface EmployeeDeptAssignmentRepository extends JpaRepository<EmployeeDeptAssignment, Integer>, JpaSpecificationExecutor<EmployeeDeptAssignment> {

    // ==================== 基于员工(employee)的查询 ====================

    /**
     * 根据员工ID查询其所有部门分配记录
     * @param employeeId 员工ID
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByEmployee_Id(Integer employeeId);

    /**
     * 根据员工ID查询，并按分配开始日期倒序排列
     * @param employeeId 员工ID
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByEmployee_IdOrderByAssignmentStartDateDesc(Integer employeeId);

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有员工分配记录
     * @param accountingDeptId 核算部门ID
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 根据核算部门ID查询，并按员工ID和分配开始日期排序
     * @param accountingDeptId 核算部门ID
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAccountingDept_IdOrderByEmployee_IdAscAssignmentStartDateDesc(Integer accountingDeptId);

    // ==================== 基于双向关联的查询 ====================

    /**
     * 根据员工ID和核算部门ID查询分配记录
     * @param employeeId 员工ID
     * @param accountingDeptId 核算部门ID
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByEmployee_IdAndAccountingDept_Id(Integer employeeId, Integer accountingDeptId);

    /**
     * 根据员工ID和核算部门ID精确查询当前有效的分配记录
     * @param employeeId 员工ID
     * @param accountingDeptId 核算部门ID
     * @param currentDate 当前日期
     * @return 分配记录列表
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.employee.id = :employeeId AND eda.accountingDept.id = :accountingDeptId AND eda.assignmentStartDate <= :currentDate AND (eda.assignmentEndDate IS NULL OR eda.assignmentEndDate >= :currentDate)")
    List<EmployeeDeptAssignment> findActiveAssignmentsByEmployeeAndDept(@Param("employeeId") Integer employeeId, @Param("accountingDeptId") Integer accountingDeptId, @Param("currentDate") LocalDate currentDate);

    // ==================== 基于角色(role)的查询 ====================

    /**
     * 根据角色查询分配记录
     * @param role 角色
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByRole(String role);

    /**
     * 根据角色进行模糊查询
     * @param roleKeyword 角色关键词
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByRoleContaining(String roleKeyword);

    /**
     * 查询指定核算部门中，担任特定角色的员工分配
     * @param accountingDeptId 核算部门ID
     * @param role 角色
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAccountingDept_IdAndRole(Integer accountingDeptId, String role);

    // ==================== 基于分配类型(assignment_type)的查询 ====================

    /**
     * 根据分配类型查询分配记录
     * @param assignmentType 分配类型（如：主要科室、次要科室）
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAssignmentType(String assignmentType);

    /**
     * 查询指定员工的"主要科室"分配
     * @param employeeId 员工ID
     * @return 主要科室分配记录列表
     */
    List<EmployeeDeptAssignment> findByEmployee_IdAndAssignmentType(Integer employeeId, String assignmentType);

    // ==================== 基于分配有效期(assignment_start_date, assignment_end_date)的查询 ====================

    /**
     * 查询所有当前有效的分配（assignment_end_date为空或晚于当前日期）
     * @param currentDate 当前日期
     * @return 当前有效的分配记录列表
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.assignmentStartDate <= :currentDate AND (eda.assignmentEndDate IS NULL OR eda.assignmentEndDate >= :currentDate)")
    List<EmployeeDeptAssignment> findActiveAssignments(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询指定员工当前有效的分配记录
     * @param employeeId 员工ID
     * @param currentDate 当前日期
     * @return 当前有效的分配记录列表
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.employee.id = :employeeId AND eda.assignmentStartDate <= :currentDate AND (eda.assignmentEndDate IS NULL OR eda.assignmentEndDate >= :currentDate)")
    List<EmployeeDeptAssignment> findActiveAssignmentsByEmployee(@Param("employeeId") Integer employeeId, @Param("currentDate") LocalDate currentDate);

    /**
     * 查询指定核算部门当前有效的分配记录
     * @param accountingDeptId 核算部门ID
     * @param currentDate 当前日期
     * @return 当前有效的分配记录列表
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.accountingDept.id = :accountingDeptId AND eda.assignmentStartDate <= :currentDate AND (eda.assignmentEndDate IS NULL OR eda.assignmentEndDate >= :currentDate)")
    List<EmployeeDeptAssignment> findActiveAssignmentsByDept(@Param("accountingDeptId") Integer accountingDeptId, @Param("currentDate") LocalDate currentDate);

    /**
     * 查询在指定日期范围内有效的分配记录
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 分配记录列表
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.assignmentStartDate <= :endDate AND (eda.assignmentEndDate IS NULL OR eda.assignmentEndDate >= :startDate)")
    List<EmployeeDeptAssignment> findAssignmentsActiveInPeriod(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    // ==================== 基于分配开始日期(assignment_start_date)的查询 ====================

    /**
     * 查询分配开始日期晚于指定日期的记录
     * @param afterDate 日期
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAssignmentStartDateAfter(LocalDate afterDate);

    /**
     * 查询分配开始日期早于指定日期的记录
     * @param beforeDate 日期
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAssignmentStartDateBefore(LocalDate beforeDate);

    /**
     * 查询分配开始日期在指定时间范围内的记录
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAssignmentStartDateBetween(LocalDate startDate, LocalDate endDate);

    // ==================== 基于分配结束日期(assignment_end_date)的查询 ====================

    /**
     * 查询分配结束日期为空的记录（永久有效）
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAssignmentEndDateIsNull();

    /**
     * 查询分配结束日期不为空的记录
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAssignmentEndDateIsNotNull();

    /**
     * 查询已过期的分配记录（分配结束日期早于当前日期）
     * @param currentDate 当前日期
     * @return 分配记录列表
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.assignmentEndDate IS NOT NULL AND eda.assignmentEndDate < :currentDate")
    List<EmployeeDeptAssignment> findExpiredAssignments(@Param("currentDate") LocalDate currentDate);

    // ==================== 基于分配比例(allocation_ratio)的查询 ====================

    /**
     * 查询分配比例大于等于指定值的记录
     * @param minRatio 最小比例
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAllocationRatioGreaterThanEqual(BigDecimal minRatio);

    /**
     * 查询分配比例小于等于指定值的记录
     * @param maxRatio 最大比例
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAllocationRatioLessThanEqual(BigDecimal maxRatio);

    /**
     * 查询分配比例在指定范围内的记录
     * @param minRatio 最小比例
     * @param maxRatio 最大比例
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByAllocationRatioBetween(BigDecimal minRatio, BigDecimal maxRatio);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有分配记录
     * @param creatorId 创建者用户ID
     * @return 分配记录列表
     */
    List<EmployeeDeptAssignment> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定员工在当前日期的主要科室分配
     * @param employeeId 员工ID
     * @param currentDate 当前日期
     * @return 主要科室分配记录（Optional包装）
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.employee.id = :employeeId AND eda.assignmentType = '主要科室' AND eda.assignmentStartDate <= :currentDate AND (eda.assignmentEndDate IS NULL OR eda.assignmentEndDate >= :currentDate)")
    Optional<EmployeeDeptAssignment> findPrimaryDeptForEmployee(@Param("employeeId") Integer employeeId, @Param("currentDate") LocalDate currentDate);

    /**
     * 统计指定核算部门当前有效的员工数量
     * @param accountingDeptId 核算部门ID
     * @param currentDate 当前日期
     * @return 员工数量
     */
    @Query("SELECT COUNT(DISTINCT eda.employee.id) FROM EmployeeDeptAssignment eda WHERE eda.accountingDept.id = :accountingDeptId AND eda.assignmentStartDate <= :currentDate AND (eda.assignmentEndDate IS NULL OR eda.assignmentEndDate >= :currentDate)")
    Long countActiveEmployeesInDept(@Param("accountingDeptId") Integer accountingDeptId, @Param("currentDate") LocalDate currentDate);

    /**
     * 查询分配比例异常的记录（例如：比例为0、大于1或为负数）
     * 用于数据质量检查
     * @return 分配记录列表
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.allocationRatio <= 0 OR eda.allocationRatio > 1")
    List<EmployeeDeptAssignment> findAbnormalAllocationRatios();

    /**
     * 根据描述信息(remark)模糊查询分配记录
     * @param keyword 描述关键词
     * @return 分配记录列表
     */
    @Query("SELECT eda FROM EmployeeDeptAssignment eda WHERE eda.remark LIKE %:keyword%")
    List<EmployeeDeptAssignment> findByRemarkContaining(@Param("keyword") String keyword);
}