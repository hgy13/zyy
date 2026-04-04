package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.ClinicalDeptGroupRatio;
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
 * 临床科室组分配比例(ClinicalDeptGroupRatio) 数据访问接口
 * 对应表：clinical_dept_group_ratio
 */
@Repository
public interface ClinicalDeptGroupRatioRepository extends JpaRepository<ClinicalDeptGroupRatio, Integer>, JpaSpecificationExecutor<ClinicalDeptGroupRatio> {

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有分配比例记录
     * @param accountingDeptId 核算部门ID
     * @return 分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByAccountingDept_Id(Integer accountingDeptId);

    // ==================== 基于生效年月(effective_year, effective_month)的查询 ====================

    /**
     * 根据生效年份和月份查询分配比例
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByEffectiveYearAndEffectiveMonth(Integer effectiveYear, Integer effectiveMonth);

    /**
     * 根据核算部门ID和生效年月查询分配比例
     * @param accountingDeptId 核算部门ID
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 分配比例（Optional包装，一个部门一个月通常只有一条记录）
     */
    Optional<ClinicalDeptGroupRatio> findByAccountingDept_IdAndEffectiveYearAndEffectiveMonth(Integer accountingDeptId, Integer effectiveYear, Integer effectiveMonth);

    /**
     * 根据生效年份查询所有分配比例
     * @param effectiveYear 生效年份
     * @return 分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByEffectiveYear(Integer effectiveYear);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的分配比例（end_time为null）
     * @return 当前有效的分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByEndTimeIsNull();

    /**
     * 查询指定核算部门当前有效的分配比例
     * @param accountingDeptId 核算部门ID
     * @return 当前有效的分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByAccountingDept_IdAndEndTimeIsNull(Integer accountingDeptId);

    // ==================== 基于分配比例数值的查询 ====================

    /**
     * 查询医生组比例大于等于指定值的记录
     * @param minRatio 最小医生组比例
     * @return 分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByDoctorGroupRatioGreaterThanEqual(BigDecimal minRatio);

    /**
     * 查询医生组比例小于等于指定值的记录
     * @param maxRatio 最大医生组比例
     * @return 分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByDoctorGroupRatioLessThanEqual(BigDecimal maxRatio);

    /**
     * 查询护士组比例大于等于指定值的记录
     * @param minRatio 最小护士组比例
     * @return 分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByNurseGroupRatioGreaterThanEqual(BigDecimal minRatio);

    /**
     * 查询护士组比例小于等于指定值的记录
     * @param maxRatio 最大护士组比例
     * @return 分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByNurseGroupRatioLessThanEqual(BigDecimal maxRatio);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有分配比例
     * @param creatorId 创建者用户ID
     * @return 分配比例列表
     */
    List<ClinicalDeptGroupRatio> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点对指定部门有效的分配比例
     * 业务逻辑：比例在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param deptId 核算部门ID
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的分配比例列表
     */
    @Query("SELECT cdgr FROM ClinicalDeptGroupRatio cdgr WHERE cdgr.accountingDept.id = :deptId AND cdgr.startTime <= :targetTime AND (cdgr.endTime IS NULL OR cdgr.endTime > :targetTime)")
    List<ClinicalDeptGroupRatio> findActiveRatiosForDeptAtTime(@Param("deptId") Integer deptId, @Param("targetTime") Instant targetTime);

    /**
     * 查询指定核算部门、指定生效年月、且当前有效的分配比例
     * 这是最常用的业务查询：查找某个部门在某个月份可用的分配比例
     * @param deptId 核算部门ID
     * @param year 生效年份
     * @param month 生效月份
     * @return 分配比例（Optional包装）
     */
    @Query("SELECT cdgr FROM ClinicalDeptGroupRatio cdgr WHERE cdgr.accountingDept.id = :deptId AND cdgr.effectiveYear = :year AND cdgr.effectiveMonth = :month AND cdgr.endTime IS NULL")
    Optional<ClinicalDeptGroupRatio> findActiveRatioByDeptAndPeriod(@Param("deptId") Integer deptId, @Param("year") Integer year, @Param("month") Integer month);

    /**
     * 查询医生组比例和护士组比例之和不为1的记录（可能的数据异常检查）
     * 业务逻辑：医生组比例 + 护士组比例 != 1
     * @return 分配比例列表
     */
    @Query("SELECT cdgr FROM ClinicalDeptGroupRatio cdgr WHERE cdgr.doctorGroupRatio + cdgr.nurseGroupRatio != 1.0000")
    List<ClinicalDeptGroupRatio> findRatiosWithInvalidSum();

    /**
     * 根据描述信息(remark)模糊查询分配比例
     * @param keyword 描述关键词
     * @return 分配比例列表
     */
    @Query("SELECT cdgr FROM ClinicalDeptGroupRatio cdgr WHERE cdgr.remark LIKE %:keyword%")
    List<ClinicalDeptGroupRatio> findByRemarkContaining(@Param("keyword") String keyword);
}