package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.HisDeptMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * HIS部门映射(HisDeptMapping) 数据访问接口
 * 对应表：his_dept_mapping
 * 记录医院信息系统(HIS)中的部门与本系统核算部门(AccountingDept)的映射关系。
 */
@Repository
public interface HisDeptMappingRepository extends JpaRepository<HisDeptMapping, Integer>, JpaSpecificationExecutor<HisDeptMapping> {

    // ==================== 基于HIS系统信息(his_system_code, his_dept_name)的查询 ====================

    /**
     * 根据HIS系统代码查询所有映射记录
     * @param hisSystemCode HIS系统代码
     * @return 映射记录列表
     */
    List<HisDeptMapping> findByHisSystemCode(String hisSystemCode);

    /**
     * 根据HIS系统代码进行模糊查询
     * @param hisSystemCodeKeyword HIS系统代码关键词
     * @return 映射记录列表
     */
    List<HisDeptMapping> findByHisSystemCodeContaining(String hisSystemCodeKeyword);

    /**
     * 根据HIS部门名称进行模糊查询
     * @param hisDeptNameKeyword HIS部门名称关键词
     * @return 映射记录列表
     */
    List<HisDeptMapping> findByHisDeptNameContaining(String hisDeptNameKeyword);

    /**
     * 根据HIS系统代码和HIS部门名称组合查询
     * @param hisSystemCode HIS系统代码
     * @param hisDeptName HIS部门名称
     * @return 映射记录列表
     */
    List<HisDeptMapping> findByHisSystemCodeAndHisDeptName(String hisSystemCode, String hisDeptName);

    // ==================== 基于映射类型(mapping_type)的查询 ====================

    /**
     * 根据映射类型查询记录
     * @param mappingType 映射类型
     * @return 映射记录列表
     */
    List<HisDeptMapping> findByMappingType(String mappingType);

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有映射记录
     * @param accountingDeptId 核算部门ID
     * @return 映射记录列表
     */
    List<HisDeptMapping> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 检查指定的HIS系统代码、HIS部门名称与核算部门的组合是否已存在映射
     * @param hisSystemCode HIS系统代码
     * @param hisDeptName HIS部门名称
     * @param accountingDeptId 核算部门ID
     * @return 是否存在
     */
    boolean existsByHisSystemCodeAndHisDeptNameAndAccountingDept_Id(String hisSystemCode, String hisDeptName, Integer accountingDeptId);

    // ==================== 基于有效期(effective_date, expiration_date)的查询 ====================

    /**
     * 查询所有当前有效的映射记录
     * 业务逻辑：当前日期在生效日期和到期日期之间（包括生效日期，到期日期为空或大于当前日期）
     * @param currentDate 当前日期
     * @return 当前有效的映射记录列表
     */
    @Query("SELECT hdm FROM HisDeptMapping hdm WHERE hdm.effectiveDate <= :currentDate AND (hdm.expirationDate IS NULL OR hdm.expirationDate >= :currentDate)")
    List<HisDeptMapping> findActiveMappings(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询在指定日期有效的映射记录
     * @param targetDate 指定日期
     * @return 在指定日期有效的映射记录列表
     */
    @Query("SELECT hdm FROM HisDeptMapping hdm WHERE hdm.effectiveDate <= :targetDate AND (hdm.expirationDate IS NULL OR hdm.expirationDate >= :targetDate)")
    List<HisDeptMapping> findMappingsEffectiveAt(@Param("targetDate") LocalDate targetDate);

    /**
     * 查询已过期的映射记录（到期日期小于当前日期）
     * @param currentDate 当前日期
     * @return 已过期的映射记录列表
     */
    @Query("SELECT hdm FROM HisDeptMapping hdm WHERE hdm.expirationDate IS NOT NULL AND hdm.expirationDate < :currentDate")
    List<HisDeptMapping> findExpiredMappings(@Param("currentDate") LocalDate currentDate);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有映射记录
     * @param creatorId 创建者用户ID
     * @return 映射记录列表
     */
    List<HisDeptMapping> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 根据HIS系统代码、HIS部门名称和日期查询有效的映射记录
     * 用于在特定日期，根据HIS信息找到对应的核算部门
     * @param hisSystemCode HIS系统代码
     * @param hisDeptName HIS部门名称
     * @param targetDate 指定日期
     * @return 映射记录（Optional包装）
     */
    @Query("SELECT hdm FROM HisDeptMapping hdm WHERE hdm.hisSystemCode = :hisSystemCode AND hdm.hisDeptName = :hisDeptName AND hdm.effectiveDate <= :targetDate AND (hdm.expirationDate IS NULL OR hdm.expirationDate >= :targetDate)")
    Optional<HisDeptMapping> findActiveMappingByHisInfoAndDate(
            @Param("hisSystemCode") String hisSystemCode,
            @Param("hisDeptName") String hisDeptName,
            @Param("targetDate") LocalDate targetDate);

    /**
     * 查找指定核算部门在指定日期有效的所有HIS部门映射
     * 用于查看一个核算部门关联了哪些HIS部门
     * @param accountingDeptId 核算部门ID
     * @param targetDate 指定日期
     * @return 映射记录列表
     */
    @Query("SELECT hdm FROM HisDeptMapping hdm WHERE hdm.accountingDept.id = :accountingDeptId AND hdm.effectiveDate <= :targetDate AND (hdm.expirationDate IS NULL OR hdm.expirationDate >= :targetDate)")
    List<HisDeptMapping> findActiveMappingsForAccountingDeptAtDate(
            @Param("accountingDeptId") Integer accountingDeptId,
            @Param("targetDate") LocalDate targetDate);

    /**
     * 根据描述信息(remark)模糊查询映射记录
     * @param keyword 描述关键词
     * @return 映射记录列表
     */
    @Query("SELECT hdm FROM HisDeptMapping hdm WHERE hdm.remark LIKE %:keyword%")
    List<HisDeptMapping> findByRemarkContaining(@Param("keyword") String keyword);
}
