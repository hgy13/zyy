package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.InterDeptAllocationRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 科室间分配规则(InterDeptAllocationRule) 数据访问接口
 * 对应表：inter_dept_allocation_rule
 * 用于定义当一项收入/绩效涉及多个科室（执行科室、协作科室等）时，如何在它们之间进行分配的规则。
 */
@Repository
public interface InterDeptAllocationRuleRepository extends JpaRepository<InterDeptAllocationRule, Integer>, JpaSpecificationExecutor<InterDeptAllocationRule> {

    // ==================== 基于来源项目类型(source_item_type)的查询 ====================

    /**
     * 根据来源项目类型查询分配规则
     * @param sourceItemType 来源项目类型
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findBySourceItemType(String sourceItemType);

    /**
     * 根据来源项目类型进行模糊查询
     * @param sourceItemTypeKeyword 来源项目类型关键词
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findBySourceItemTypeContaining(String sourceItemTypeKeyword);

    // ==================== 基于HIS项目代码(his_item_code)的查询 ====================

    /**
     * 根据HIS项目代码查询分配规则
     * @param hisItemCode HIS项目代码
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByHisItemCode(String hisItemCode);

    /**
     * 检查指定的HIS项目代码是否已存在分配规则
     * @param hisItemCode HIS项目代码
     * @return 是否存在
     */
    boolean existsByHisItemCode(String hisItemCode);

    // ==================== 基于科室角色的查询 ====================

    /**
     * 根据执行科室角色查询分配规则
     * @param executingDeptRole 执行科室角色
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByExecutingDeptRole(String executingDeptRole);

    /**
     * 根据执行科室角色进行模糊查询
     * @param executingDeptRoleKeyword 执行科室角色关键词
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByExecutingDeptRoleContaining(String executingDeptRoleKeyword);

    /**
     * 根据协作科室角色查询分配规则
     * @param collaboratingDeptRole 协作科室角色
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByCollaboratingDeptRole(String collaboratingDeptRole);

    /**
     * 查询具有协作科室角色的规则（collaborating_dept_role不为空）
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByCollaboratingDeptRoleIsNotNull();

    // ==================== 基于分配比例的查询 ====================

    /**
     * 查询执行科室分配比例大于等于指定值的规则
     * @param minRatio 最小比例
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByExecutingDeptAllocationRatioGreaterThanEqual(BigDecimal minRatio);

    /**
     * 查询执行科室分配比例小于等于指定值的规则
     * @param maxRatio 最大比例
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByExecutingDeptAllocationRatioLessThanEqual(BigDecimal maxRatio);

    /**
     * 查询协作科室分配比例大于等于指定值的规则
     * @param minRatio 最小比例
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByCollaboratingDeptAllocationRatioGreaterThanEqual(BigDecimal minRatio);

    // ==================== 基于有效期(effective_date, expiration_date)的查询 ====================

    /**
     * 查询所有当前有效的分配规则
     * 业务逻辑：当前日期在生效日期和到期日期之间（包括生效日期，到期日期为空或大于当前日期）
     * @param currentDate 当前日期
     * @return 当前有效的分配规则列表
     */
    @Query("SELECT idar FROM InterDeptAllocationRule idar WHERE idar.effectiveDate <= :currentDate AND (idar.expirationDate IS NULL OR idar.expirationDate >= :currentDate)")
    List<InterDeptAllocationRule> findActiveRules(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询在指定日期有效的分配规则
     * @param targetDate 指定日期
     * @return 在指定日期有效的分配规则列表
     */
    @Query("SELECT idar FROM InterDeptAllocationRule idar WHERE idar.effectiveDate <= :targetDate AND (idar.expirationDate IS NULL OR idar.expirationDate >= :targetDate)")
    List<InterDeptAllocationRule> findRulesEffectiveAt(@Param("targetDate") LocalDate targetDate);

    /**
     * 查询已过期的分配规则（到期日期小于当前日期）
     * @param currentDate 当前日期
     * @return 已过期的分配规则列表
     */
    @Query("SELECT idar FROM InterDeptAllocationRule idar WHERE idar.expirationDate IS NOT NULL AND idar.expirationDate < :currentDate")
    List<InterDeptAllocationRule> findExpiredRules(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询尚未生效的分配规则（生效日期大于当前日期）
     * @param currentDate 当前日期
     * @return 尚未生效的分配规则列表
     */
    @Query("SELECT idar FROM InterDeptAllocationRule idar WHERE idar.effectiveDate > :currentDate")
    List<InterDeptAllocationRule> findFutureRules(@Param("currentDate") LocalDate currentDate);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有分配规则
     * @param creatorId 创建者用户ID
     * @return 分配规则列表
     */
    List<InterDeptAllocationRule> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 根据多个条件组合查询当前有效的分配规则
     * 适用于在分配绩效时，根据项目类型、HIS代码、科室角色精确匹配规则
     * @param sourceItemType 来源项目类型
     * @param hisItemCode HIS项目代码
     * @param executingDeptRole 执行科室角色
     * @param currentDate 当前日期
     * @return 分配规则列表
     */
    @Query("SELECT idar FROM InterDeptAllocationRule idar WHERE " +
           "(:sourceItemType IS NULL OR idar.sourceItemType = :sourceItemType) AND " +
           "(:hisItemCode IS NULL OR idar.hisItemCode = :hisItemCode) AND " +
           "(:executingDeptRole IS NULL OR idar.executingDeptRole = :executingDeptRole) AND " +
           "idar.effectiveDate <= :currentDate AND (idar.expirationDate IS NULL OR idar.expirationDate >= :currentDate)")
    List<InterDeptAllocationRule> findActiveRulesByConditions(
            @Param("sourceItemType") String sourceItemType,
            @Param("hisItemCode") String hisItemCode,
            @Param("executingDeptRole") String executingDeptRole,
            @Param("currentDate") LocalDate currentDate);

    /**
     * 根据HIS项目代码和日期查询有效的分配规则
     * 用于在特定日期，获取某个HIS项目的跨科室分配规则
     * @param hisItemCode HIS项目代码
     * @param targetDate 指定日期
     * @return 分配规则（Optional包装）
     */
    @Query("SELECT idar FROM InterDeptAllocationRule idar WHERE idar.hisItemCode = :hisItemCode AND idar.effectiveDate <= :targetDate AND (idar.expirationDate IS NULL OR idar.expirationDate >= :targetDate)")
    Optional<InterDeptAllocationRule> findActiveRuleByItemCodeAndDate(
            @Param("hisItemCode") String hisItemCode,
            @Param("targetDate") LocalDate targetDate);

    /**
     * 查找分配比例之和不为1的异常规则（执行比例 + 协作比例 != 1）
     * 用于数据质量检查
     * @return 分配规则列表
     */
    @Query("SELECT idar FROM InterDeptAllocationRule idar WHERE idar.executingDeptAllocationRatio + idar.collaboratingDeptAllocationRatio != 1.0000")
    List<InterDeptAllocationRule> findRulesWithInvalidRatioSum();

    /**
     * 根据描述信息(remark)模糊查询分配规则
     * @param keyword 描述关键词
     * @return 分配规则列表
     */
    @Query("SELECT idar FROM InterDeptAllocationRule idar WHERE idar.remark LIKE %:keyword%")
    List<InterDeptAllocationRule> findByRemarkContaining(@Param("keyword") String keyword);
}