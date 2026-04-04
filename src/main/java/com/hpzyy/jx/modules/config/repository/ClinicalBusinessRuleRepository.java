package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.ClinicalBusinessRule;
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
 * 临床业务规则(ClinicalBusinessRule) 数据访问接口
 * 对应表：clinical_business_rule
 */
@Repository
public interface ClinicalBusinessRuleRepository extends JpaRepository<ClinicalBusinessRule, Integer>, JpaSpecificationExecutor<ClinicalBusinessRule> {

    // ==================== 基于适用角色(applicable_role)的查询 ====================

    /**
     * 根据适用角色查询业务规则
     * @param applicableRole 适用角色
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByApplicableRole(String applicableRole);

    /**
     * 根据适用角色进行模糊查询
     * @param roleKeyword 角色关键词
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByApplicableRoleContaining(String roleKeyword);

    // ==================== 基于特定职位(specific_position)的查询 ====================

    /**
     * 根据特定职位查询业务规则
     * @param specificPosition 特定职位
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findBySpecificPosition(String specificPosition);

    /**
     * 根据特定职位模糊查询
     * @param positionKeyword 职位关键词
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findBySpecificPositionContaining(String positionKeyword);

    // ==================== 基于关联项目类别(related_item_category)的查询 ====================

    /**
     * 根据关联项目类别查询业务规则
     * @param relatedItemCategory 项目类别
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByRelatedItemCategory(String relatedItemCategory);

    /**
     * 根据关联项目类别模糊查询
     * @param categoryKeyword 类别关键词
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByRelatedItemCategoryContaining(String categoryKeyword);

    // ==================== 基于HIS项目代码(his_item_code)的查询 ====================

    /**
     * 根据HIS项目代码查询业务规则
     * @param hisItemCode HIS项目代码
     * @return 业务规则（Optional包装，可能为空）
     */
    Optional<ClinicalBusinessRule> findByHisItemCode(String hisItemCode);

    /**
     * 检查指定的HIS项目代码是否已存在业务规则
     * @param hisItemCode HIS项目代码
     * @return 是否存在
     */
    boolean existsByHisItemCode(String hisItemCode);

    // ==================== 基于成本计算方法(cost_calculation_method)的查询 ====================

    /**
     * 根据成本计算方法查询业务规则
     * @param costCalculationMethod 成本计算方法
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByCostCalculationMethod(String costCalculationMethod);

    // ==================== 基于计算基础(calculation_basis)的查询 ====================

    /**
     * 根据计算基础查询业务规则
     * @param calculationBasis 计算基础
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByCalculationBasis(String calculationBasis);

    // ==================== 基于数值范围的查询 ====================

    /**
     * 查询成本率大于等于指定值的业务规则
     * @param minRate 最低成本率
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByCostRateGreaterThanEqual(BigDecimal minRate);

    /**
     * 查询成本率小于等于指定值的业务规则
     * @param maxRate 最高成本率
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByCostRateLessThanEqual(BigDecimal maxRate);

    /**
     * 查询提成比例大于等于指定值的业务规则
     * @param minRatio 最低提成比例
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByCommissionRatioGreaterThanEqual(BigDecimal minRatio);

    /**
     * 查询提成比例小于等于指定值的业务规则
     * @param maxRatio 最高提成比例
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByCommissionRatioLessThanEqual(BigDecimal maxRatio);

    // ==================== 基于有效期(effective_date, expiration_date)的查询 ====================

    /**
     * 查询所有当前有效的业务规则
     * 业务逻辑：当前日期在生效日期和到期日期之间（包括生效日期，到期日期为空或大于当前日期）
     * @param currentDate 当前日期
     * @return 当前有效的业务规则列表
     */
    @Query("SELECT cbr FROM ClinicalBusinessRule cbr WHERE cbr.effectiveDate <= :currentDate AND (cbr.expirationDate IS NULL OR cbr.expirationDate >= :currentDate)")
    List<ClinicalBusinessRule> findActiveRules(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询在指定日期有效的业务规则
     * @param targetDate 指定日期
     * @return 在指定日期有效的业务规则列表
     */
    @Query("SELECT cbr FROM ClinicalBusinessRule cbr WHERE cbr.effectiveDate <= :targetDate AND (cbr.expirationDate IS NULL OR cbr.expirationDate >= :targetDate)")
    List<ClinicalBusinessRule> findRulesEffectiveAt(@Param("targetDate") LocalDate targetDate);

    /**
     * 查询已过期的业务规则（到期日期小于当前日期）
     * @param currentDate 当前日期
     * @return 已过期的业务规则列表
     */
    @Query("SELECT cbr FROM ClinicalBusinessRule cbr WHERE cbr.expirationDate IS NOT NULL AND cbr.expirationDate < :currentDate")
    List<ClinicalBusinessRule> findExpiredRules(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询尚未生效的业务规则（生效日期大于当前日期）
     * @param currentDate 当前日期
     * @return 尚未生效的业务规则列表
     */
    @Query("SELECT cbr FROM ClinicalBusinessRule cbr WHERE cbr.effectiveDate > :currentDate")
    List<ClinicalBusinessRule> findFutureRules(@Param("currentDate") LocalDate currentDate);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有业务规则
     * @param creatorId 创建者用户ID
     * @return 业务规则列表
     */
    List<ClinicalBusinessRule> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 根据多个条件组合查询当前有效的业务规则
     * 适用于根据角色、职位、项目类别等多个维度筛选有效规则
     * @param applicableRole 适用角色
     * @param specificPosition 特定职位
     * @param relatedItemCategory 关联项目类别
     * @param currentDate 当前日期
     * @return 业务规则列表
     */
    @Query("SELECT cbr FROM ClinicalBusinessRule cbr WHERE " +
            "(:applicableRole IS NULL OR cbr.applicableRole = :applicableRole) AND " +
            "(:specificPosition IS NULL OR cbr.specificPosition = :specificPosition) AND " +
            "(:relatedItemCategory IS NULL OR cbr.relatedItemCategory = :relatedItemCategory) AND " +
            "cbr.effectiveDate <= :currentDate AND (cbr.expirationDate IS NULL OR cbr.expirationDate >= :currentDate)")
    List<ClinicalBusinessRule> findActiveRulesByMultipleConditions(
            @Param("applicableRole") String applicableRole,
            @Param("specificPosition") String specificPosition,
            @Param("relatedItemCategory") String relatedItemCategory,
            @Param("currentDate") LocalDate currentDate);

    /**
     * 根据HIS项目代码和日期查询有效的业务规则
     * 用于在特定日期获取某个HIS项目的计费规则
     * @param hisItemCode HIS项目代码
     * @param targetDate 指定日期
     * @return 业务规则（Optional包装）
     */
    @Query("SELECT cbr FROM ClinicalBusinessRule cbr WHERE cbr.hisItemCode = :hisItemCode AND cbr.effectiveDate <= :targetDate AND (cbr.expirationDate IS NULL OR cbr.expirationDate >= :targetDate)")
    Optional<ClinicalBusinessRule> findActiveRuleByItemCodeAndDate(
            @Param("hisItemCode") String hisItemCode,
            @Param("targetDate") LocalDate targetDate);

    /**
     * 根据描述信息(remark)模糊查询业务规则
     * @param keyword 描述关键词
     * @return 业务规则列表
     */
    @Query("SELECT cbr FROM ClinicalBusinessRule cbr WHERE cbr.remark LIKE %:keyword%")
    List<ClinicalBusinessRule> findByRemarkContaining(@Param("keyword") String keyword);
}