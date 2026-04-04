package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.ItemProfitCommissionRule;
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
 * 项目利润提成规则(ItemProfitCommissionRule) 数据访问接口
 * 对应表：item_profit_commission_rule
 * 用于定义不同项目类别或具体HIS项目的成本计算方式、成本率及提成比例。
 */
@Repository
public interface ItemProfitCommissionRuleRepository extends JpaRepository<ItemProfitCommissionRule, Integer>, JpaSpecificationExecutor<ItemProfitCommissionRule> {

    // ==================== 基于项目类别(item_category)的查询 ====================

    /**
     * 根据项目类别查询提成规则
     * @param itemCategory 项目类别
     * @return 提成规则列表
     */
    List<ItemProfitCommissionRule> findByItemCategory(String itemCategory);

    /**
     * 根据项目类别进行模糊查询
     * @param itemCategoryKeyword 项目类别关键词
     * @return 提成规则列表
     */
    List<ItemProfitCommissionRule> findByItemCategoryContaining(String itemCategoryKeyword);

    // ==================== 基于HIS项目代码(his_item_code)的查询 ====================

    /**
     * 根据HIS项目代码查询提成规则
     * @param hisItemCode HIS项目代码
     * @return 提成规则（Optional包装，通常一个代码对应一条规则）
     */
    Optional<ItemProfitCommissionRule> findByHisItemCode(String hisItemCode);

    /**
     * 检查指定的HIS项目代码是否已存在提成规则
     * @param hisItemCode HIS项目代码
     * @return 是否存在
     */
    boolean existsByHisItemCode(String hisItemCode);

    // ==================== 基于成本计算方法(cost_calculation_method)的查询 ====================

    /**
     * 根据成本计算方法查询提成规则
     * @param costCalculationMethod 成本计算方法
     * @return 提成规则列表
     */
    List<ItemProfitCommissionRule> findByCostCalculationMethod(String costCalculationMethod);

    // ==================== 基于数值范围的查询 ====================

    /**
     * 查询成本率大于等于指定值的规则
     * @param minRate 最低成本率
     * @return 提成规则列表
     */
    List<ItemProfitCommissionRule> findByCostRateGreaterThanEqual(BigDecimal minRate);

    /**
     * 查询成本率小于等于指定值的规则
     * @param maxRate 最高成本率
     * @return 提成规则列表
     */
    List<ItemProfitCommissionRule> findByCostRateLessThanEqual(BigDecimal maxRate);

    /**
     * 查询提成比例大于等于指定值的规则
     * @param minRatio 最低提成比例
     * @return 提成规则列表
     */
    List<ItemProfitCommissionRule> findByCommissionRatioGreaterThanEqual(BigDecimal minRatio);

    /**
     * 查询提成比例小于等于指定值的规则
     * @param maxRatio 最高提成比例
     * @return 提成规则列表
     */
    List<ItemProfitCommissionRule> findByCommissionRatioLessThanEqual(BigDecimal maxRatio);

    // ==================== 基于有效期(effective_date, expiration_date)的查询 ====================

    /**
     * 查询所有当前有效的提成规则
     * 业务逻辑：当前日期在生效日期和到期日期之间（包括生效日期，到期日期为空或大于当前日期）
     * @param currentDate 当前日期
     * @return 当前有效的提成规则列表
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE ipcr.effectiveDate <= :currentDate AND (ipcr.expirationDate IS NULL OR ipcr.expirationDate >= :currentDate)")
    List<ItemProfitCommissionRule> findActiveRules(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询在指定日期有效的提成规则
     * @param targetDate 指定日期
     * @return 在指定日期有效的提成规则列表
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE ipcr.effectiveDate <= :targetDate AND (ipcr.expirationDate IS NULL OR ipcr.expirationDate >= :targetDate)")
    List<ItemProfitCommissionRule> findRulesEffectiveAt(@Param("targetDate") LocalDate targetDate);

    /**
     * 查询已过期的提成规则（到期日期小于当前日期）
     * @param currentDate 当前日期
     * @return 已过期的提成规则列表
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE ipcr.expirationDate IS NOT NULL AND ipcr.expirationDate < :currentDate")
    List<ItemProfitCommissionRule> findExpiredRules(@Param("currentDate") LocalDate currentDate);

    /**
     * 查询尚未生效的提成规则（生效日期大于当前日期）
     * @param currentDate 当前日期
     * @return 尚未生效的提成规则列表
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE ipcr.effectiveDate > :currentDate")
    List<ItemProfitCommissionRule> findFutureRules(@Param("currentDate") LocalDate currentDate);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有提成规则
     * @param creatorId 创建者用户ID
     * @return 提成规则列表
     */
    List<ItemProfitCommissionRule> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 根据项目类别和日期查询有效的提成规则
     * 用于在特定日期，获取某个项目类别的提成规则
     * @param itemCategory 项目类别
     * @param targetDate 指定日期
     * @return 提成规则（Optional包装）
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE ipcr.itemCategory = :itemCategory AND ipcr.effectiveDate <= :targetDate AND (ipcr.expirationDate IS NULL OR ipcr.expirationDate >= :targetDate)")
    Optional<ItemProfitCommissionRule> findActiveRuleByCategoryAndDate(
            @Param("itemCategory") String itemCategory,
            @Param("targetDate") LocalDate targetDate);

    /**
     * 根据HIS项目代码和日期查询有效的提成规则
     * 用于在特定日期，获取某个HIS项目的精确提成规则
     * @param hisItemCode HIS项目代码
     * @param targetDate 指定日期
     * @return 提成规则（Optional包装）
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE ipcr.hisItemCode = :hisItemCode AND ipcr.effectiveDate <= :targetDate AND (ipcr.expirationDate IS NULL OR ipcr.expirationDate >= :targetDate)")
    Optional<ItemProfitCommissionRule> findActiveRuleByItemCodeAndDate(
            @Param("hisItemCode") String hisItemCode,
            @Param("targetDate") LocalDate targetDate);

    /**
     * 根据多个条件组合查询当前有效的提成规则
     * 适用于根据项目类别、HIS代码等多个维度筛选有效规则
     * @param itemCategory 项目类别
     * @param hisItemCode HIS项目代码
     * @param currentDate 当前日期
     * @return 提成规则列表
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE " +
           "(:itemCategory IS NULL OR ipcr.itemCategory = :itemCategory) AND " +
           "(:hisItemCode IS NULL OR ipcr.hisItemCode = :hisItemCode) AND " +
           "ipcr.effectiveDate <= :currentDate AND (ipcr.expirationDate IS NULL OR ipcr.expirationDate >= :currentDate)")
    List<ItemProfitCommissionRule> findActiveRulesByConditions(
            @Param("itemCategory") String itemCategory,
            @Param("hisItemCode") String hisItemCode,
            @Param("currentDate") LocalDate currentDate);

    /**
     * 查找提成比例异常（如为负数或大于1）的规则
     * 用于数据质量检查
     * @return 提成规则列表
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE ipcr.commissionRatio < 0 OR ipcr.commissionRatio > 1")
    List<ItemProfitCommissionRule> findAbnormalCommissionRatios();

    /**
     * 根据描述信息(remark)模糊查询提成规则
     * @param keyword 描述关键词
     * @return 提成规则列表
     */
    @Query("SELECT ipcr FROM ItemProfitCommissionRule ipcr WHERE ipcr.remark LIKE %:keyword%")
    List<ItemProfitCommissionRule> findByRemarkContaining(@Param("keyword") String keyword);
}