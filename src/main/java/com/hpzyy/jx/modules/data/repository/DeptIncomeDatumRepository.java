package com.hpzyy.jx.modules.data.repository;

import com.hpzyy.jx.entity.DeptIncomeDatum;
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
 * 部门收入数据(DeptIncomeDatum) 数据访问接口
 * 对应表：dept_income_data
 */
@Repository
public interface DeptIncomeDatumRepository extends JpaRepository<DeptIncomeDatum, Integer>, JpaSpecificationExecutor<DeptIncomeDatum> {

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有收入数据
     * @param accountingDeptId 核算部门ID
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 根据核算部门ID查询，并按数据年月和数据版本排序
     * @param accountingDeptId 核算部门ID
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_IdOrderByDataYearDescDataMonthDescDataVersionDesc(Integer accountingDeptId);

    // ==================== 基于数据年月(data_year, data_month)的查询 ====================

    /**
     * 查询指定年月的所有收入数据
     * @param dataYear 数据年份
     * @param dataMonth 数据月份
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByDataYearAndDataMonth(Integer dataYear, Integer dataMonth);

    /**
     * 查询指定核算部门、指定年月的收入数据
     * @param accountingDeptId 核算部门ID
     * @param dataYear 数据年份
     * @param dataMonth 数据月份
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_IdAndDataYearAndDataMonth(Integer accountingDeptId, Integer dataYear, Integer dataMonth);

    /**
     * 查询指定年份的所有收入数据
     * @param dataYear 数据年份
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByDataYear(Integer dataYear);

    // ==================== 基于收入类型(income_type)的查询 ====================

    /**
     * 根据收入类型查询收入数据
     * @param incomeType 收入类型
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByIncomeType(String incomeType);

    /**
     * 根据收入类型进行模糊查询
     * @param incomeTypeKeyword 收入类型关键词
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByIncomeTypeContaining(String incomeTypeKeyword);

    /**
     * 根据核算部门和收入类型查询
     * @param accountingDeptId 核算部门ID
     * @param incomeType 收入类型
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_IdAndIncomeType(Integer accountingDeptId, String incomeType);

    // ==================== 基于数据版本(data_version)的查询 ====================

    /**
     * 根据数据版本查询收入数据
     * @param dataVersion 数据版本
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByDataVersion(String dataVersion);

    /**
     * 查询指定核算部门、指定年月、指定版本的收入数据
     * @param accountingDeptId 核算部门ID
     * @param dataYear 数据年份
     * @param dataMonth 数据月份
     * @param dataVersion 数据版本
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_IdAndDataYearAndDataMonthAndDataVersion(Integer accountingDeptId, Integer dataYear, Integer dataMonth, String dataVersion);

    // ==================== 基于有效版本(is_effective_version)的查询 ====================

    /**
     * 查询所有有效版本的收入数据
     * @return 有效版本收入数据列表
     */
    List<DeptIncomeDatum> findByIsEffectiveVersionTrue();

    /**
     * 查询指定核算部门的有效版本收入数据
     * @param accountingDeptId 核算部门ID
     * @return 有效版本收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_IdAndIsEffectiveVersionTrue(Integer accountingDeptId);

    /**
     * 查询指定核算部门、指定年月、且为有效版本的收入数据
     * @param accountingDeptId 核算部门ID
     * @param dataYear 数据年份
     * @param dataMonth 数据月份
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_IdAndDataYearAndDataMonthAndIsEffectiveVersionTrue(Integer accountingDeptId, Integer dataYear, Integer dataMonth);

    // ==================== 基于数据有效期(version_effective_time, version_expiration_time)的查询 ====================

    /**
     * 查询在指定时间点有效的收入数据版本
     * 业务逻辑：该版本在指定时间点已生效(version_effective_time <= targetTime) 且 尚未失效(version_expiration_time > targetTime 或为 null)
     * @param targetTime 指定的时间点
     * @return 在该时间点有效的收入数据列表
     */
    @Query("SELECT did FROM DeptIncomeDatum did WHERE did.versionEffectiveTime <= :targetTime AND (did.versionExpirationTime IS NULL OR did.versionExpirationTime > :targetTime)")
    List<DeptIncomeDatum> findEffectiveVersionsAtTime(@Param("targetTime") Instant targetTime);

    // ==================== 基于审核状态(approval_status)的查询 ====================

    /**
     * 根据审核状态查询收入数据
     * @param approvalStatus 审核状态
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByApprovalStatus(String approvalStatus);

    /**
     * 查询状态在给定列表中的所有收入数据
     * @param statusList 状态列表
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByApprovalStatusIn(List<String> statusList);

    /**
     * 查询指定核算部门特定状态的收入数据
     * @param accountingDeptId 核算部门ID
     * @param approvalStatus 审核状态
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_IdAndApprovalStatus(Integer accountingDeptId, String approvalStatus);

    // ==================== 基于审批人(approver)的查询 ====================

    /**
     * 根据审批人用户ID查询其审批的所有收入数据
     * @param approverId 审批人用户ID
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByApprover_Id(Integer approverId);

    /**
     * 查询指定核算部门、由特定审批人审批的收入数据
     * @param accountingDeptId 核算部门ID
     * @param approverId 审批人用户ID
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByAccountingDept_IdAndApprover_Id(Integer accountingDeptId, Integer approverId);

    // ==================== 基于总金额(total_amount)的查询 ====================

    /**
     * 查询总金额大于等于指定值的收入数据
     * @param minAmount 最低金额
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByTotalAmountGreaterThanEqual(BigDecimal minAmount);

    /**
     * 查询总金额小于等于指定值的收入数据
     * @param maxAmount 最高金额
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByTotalAmountLessThanEqual(BigDecimal maxAmount);

    // ==================== 基于数据源(data_source)的查询 ====================

    /**
     * 根据数据源查询收入数据
     * @param dataSource 数据源
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByDataSource(String dataSource);

    // ==================== 基于导入批次(import_batch_number)的查询 ====================

    /**
     * 根据导入批次号查询收入数据
     * @param importBatchNumber 导入批次号
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByImportBatchNumber(String importBatchNumber);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有收入数据
     * @param creatorId 创建者用户ID
     * @return 收入数据列表
     */
    List<DeptIncomeDatum> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 统计指定核算部门在指定时间段内的总收入
     * @param accountingDeptId 核算部门ID
     * @param startYear 开始年份
     * @param startMonth 开始月份
     * @param endYear 结束年份
     * @param endMonth 结束月份
     * @return 总收入
     */
    @Query("SELECT SUM(did.totalAmount) FROM DeptIncomeDatum did WHERE did.accountingDept.id = :deptId " +
            "AND (did.dataYear > :startYear OR (did.dataYear = :startYear AND did.dataMonth >= :startMonth)) " +
            "AND (did.dataYear < :endYear OR (did.dataYear = :endYear AND did.dataMonth <= :endMonth)) " +
            "AND did.isEffectiveVersion = true")
    BigDecimal sumIncomeByDeptAndPeriod(@Param("deptId") Integer accountingDeptId,
                                        @Param("startYear") Integer startYear,
                                        @Param("startMonth") Integer startMonth,
                                        @Param("endYear") Integer endYear,
                                        @Param("endMonth") Integer endMonth);

    /**
     * 查找指定核算部门、指定年月、且当前有效的收入数据版本
     * 用于获取某个部门在特定月份最终确认的收入数据
     * @param deptId 核算部门ID
     * @param year 年份
     * @param month 月份
     * @return 收入数据（Optional包装）
     */
    @Query("SELECT did FROM DeptIncomeDatum did WHERE did.accountingDept.id = :deptId AND did.dataYear = :year AND did.dataMonth = :month AND did.isEffectiveVersion = true")
    Optional<DeptIncomeDatum> findEffectiveVersionByDeptAndPeriod(@Param("deptId") Integer deptId,
                                                                  @Param("year") Integer year,
                                                                  @Param("month") Integer month);


}