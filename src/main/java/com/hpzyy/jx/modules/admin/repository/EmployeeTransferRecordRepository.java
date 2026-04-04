package com.hpzyy.jx.modules.admin.repository;

import com.hpzyy.jx.entity.EmployeeTransferRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 员工调动记录(EmployeeTransferRecord) 数据访问接口
 * 对应表：employee_transfer_record
 */
@Repository
public interface EmployeeTransferRecordRepository extends JpaRepository<EmployeeTransferRecord, Integer>, JpaSpecificationExecutor<EmployeeTransferRecord> {

    // ==================== 基于员工(employee)的查询 ====================

    /**
     * 根据员工ID查询其所有调动记录
     * @param employeeId 员工ID
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByEmployee_Id(Integer employeeId);

    /**
     * 根据员工ID查询，并按调动日期倒序排列
     * 用于查看员工最新的调动情况
     * @param employeeId 员工ID
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByEmployee_IdOrderByTransferDateDesc(Integer employeeId);

    // ==================== 基于原部门(original_accounting_dept)的查询 ====================

    /**
     * 根据原核算部门ID查询所有调出记录
     * @param originalDeptId 原核算部门ID
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByOriginalAccountingDept_Id(Integer originalDeptId);

    /**
     * 根据原核算部门ID查询，并按调动日期倒序排列
     * @param originalDeptId 原核算部门ID
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByOriginalAccountingDept_IdOrderByTransferDateDesc(Integer originalDeptId);

    // ==================== 基于新部门(new_accounting_dept)的查询 ====================

    /**
     * 根据新核算部门ID查询所有调入记录
     * @param newDeptId 新核算部门ID
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByNewAccountingDept_Id(Integer newDeptId);

    /**
     * 根据新核算部门ID查询，并按调动日期倒序排列
     * @param newDeptId 新核算部门ID
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByNewAccountingDept_IdOrderByTransferDateDesc(Integer newDeptId);

    // ==================== 基于部门组合的查询 ====================

    /**
     * 查询指定员工从原部门调入新部门的记录
     * @param employeeId 员工ID
     * @param originalDeptId 原部门ID
     * @param newDeptId 新部门ID
     * @return 调动记录（Optional包装）
     */
    Optional<EmployeeTransferRecord> findByEmployee_IdAndOriginalAccountingDept_IdAndNewAccountingDept_Id(Integer employeeId, Integer originalDeptId, Integer newDeptId);

    // ==================== 基于调动日期(transfer_date)的查询 ====================

    /**
     * 查询调动日期在指定日期之后的记录
     * @param afterDate 日期
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByTransferDateAfter(LocalDate afterDate);

    /**
     * 查询调动日期在指定日期之前的记录
     * @param beforeDate 日期
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByTransferDateBefore(LocalDate beforeDate);

    /**
     * 查询调动日期在指定时间范围内的记录
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByTransferDateBetween(LocalDate startDate, LocalDate endDate);

    // ==================== 基于调动类型(transfer_type)的查询 ====================

    /**
     * 根据调动类型查询记录
     * @param transferType 调动类型
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByTransferType(String transferType);

    /**
     * 根据调动类型进行模糊查询
     * @param transferTypeKeyword 调动类型关键词
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByTransferTypeContaining(String transferTypeKeyword);

    // ==================== 基于生效日期(effective_date)的查询 ====================

    /**
     * 查询在指定日期已生效的调动记录
     * 业务逻辑：调动在该日期已生效(effective_date <= targetDate)
     * @param targetDate 指定日期
     * @return 已生效的调动记录列表
     */
    List<EmployeeTransferRecord> findByEffectiveDateLessThanEqual(LocalDate targetDate);

    /**
     * 查询指定日期之后生效的调动记录
     * @param afterDate 日期
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByEffectiveDateAfter(LocalDate afterDate);

    // ==================== 基于调动单据号(transfer_document_number)的查询 ====================

    /**
     * 根据调动单据号精确查询
     * @param documentNumber 调动单据号
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByTransferDocumentNumber(String documentNumber);

    /**
     * 根据调动单据号进行模糊查询
     * @param documentNumberKeyword 单据号关键词
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByTransferDocumentNumberContaining(String documentNumberKeyword);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有调动记录
     * @param creatorId 创建者用户ID
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定员工在特定日期有效的调动记录（即生效日期小于等于该日期的最新记录）
     * 用于确定员工在某个历史时间点所属的部门
     * @param employeeId 员工ID
     * @param targetDate 指定日期
     * @return 调动记录（Optional包装）
     */
    @Query("SELECT etr FROM EmployeeTransferRecord etr WHERE etr.employee.id = :employeeId AND etr.effectiveDate <= :targetDate ORDER BY etr.effectiveDate DESC, etr.createdAt DESC")
    Optional<EmployeeTransferRecord> findActiveTransferForEmployeeAtDate(@Param("employeeId") Integer employeeId, @Param("targetDate") LocalDate targetDate);

    /**
     * 统计指定时间段内各部门的调动情况（调入和调出次数）
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 包含部门ID、调动方向和次数的列表
     */
    @Query("SELECT etr.newAccountingDept.id, 'IN', COUNT(etr) FROM EmployeeTransferRecord etr WHERE etr.transferDate BETWEEN :startDate AND :endDate GROUP BY etr.newAccountingDept.id " +
           "UNION ALL " +
           "SELECT etr.originalAccountingDept.id, 'OUT', COUNT(etr) FROM EmployeeTransferRecord etr WHERE etr.originalAccountingDept.id IS NOT NULL AND etr.transferDate BETWEEN :startDate AND :endDate GROUP BY etr.originalAccountingDept.id")
    List<Object[]> countTransfersByDeptAndDirection(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    /**
     * 查找没有调动单据号的记录（用于数据完整性检查）
     * @return 调动记录列表
     */
    List<EmployeeTransferRecord> findByTransferDocumentNumberIsNull();
}