package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.KpiCalculationRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * KPI计算规则(KpiCalculationRule) 数据访问接口
 * 对应表：kpi_calculation_rule
 * 存储每个KPI指标的具体计算规则、参数及有效期。
 */
@Repository
public interface KpiCalculationRuleRepository extends JpaRepository<KpiCalculationRule, Integer>, JpaSpecificationExecutor<KpiCalculationRule> {

    // ==================== 基于关联KPI(kpi)的查询 ====================

    /**
     * 根据KPI指标ID查询所有计算规则
     * @param kpiId KPI指标ID
     * @return 计算规则列表
     */
    List<KpiCalculationRule> findByKpi_Id(Integer kpiId);

    /**
     * 根据KPI指标ID查询，并按版本号倒序排列
     * 用于查看KPI指标的所有规则版本
     * @param kpiId KPI指标ID
     * @return 计算规则列表
     */
    List<KpiCalculationRule> findByKpi_IdOrderByVersionDesc(Integer kpiId);

    // ==================== 基于规则类型(rule_type)的查询 ====================

    /**
     * 根据规则类型查询计算规则
     * @param ruleType 规则类型
     * @return 计算规则列表
     */
    List<KpiCalculationRule> findByRuleType(String ruleType);

    /**
     * 根据规则类型进行模糊查询
     * @param ruleTypeKeyword 规则类型关键词
     * @return 计算规则列表
     */
    List<KpiCalculationRule> findByRuleTypeContaining(String ruleTypeKeyword);

    /**
     * 根据KPI ID和规则类型组合查询
     * @param kpiId KPI指标ID
     * @param ruleType 规则类型
     * @return 计算规则列表
     */
    List<KpiCalculationRule> findByKpi_IdAndRuleType(Integer kpiId, String ruleType);

    // ==================== 基于版本(version)的查询 ====================

    /**
     * 查询指定版本号的计算规则
     * @param version 版本号
     * @return 计算规则列表
     */
    List<KpiCalculationRule> findByVersion(Integer version);

    /**
     * 查询指定KPI的指定版本规则
     * @param kpiId KPI指标ID
     * @param version 版本号
     * @return 计算规则（Optional包装）
     */
    Optional<KpiCalculationRule> findByKpi_IdAndVersion(Integer kpiId, Integer version);

    // ==================== 基于有效期(effective_start_time, effective_end_time)的查询 ====================

    /**
     * 查询所有当前有效的计算规则
     * 业务逻辑：当前时间在生效开始时间和结束时间之间（包括开始时间，结束时间为空或晚于当前时间）
     * @param currentTime 当前时间
     * @return 当前有效的计算规则列表
     */
    @Query("SELECT kcr FROM KpiCalculationRule kcr WHERE kcr.effectiveStartTime <= :currentTime AND (kcr.effectiveEndTime IS NULL OR kcr.effectiveEndTime > :currentTime)")
    List<KpiCalculationRule> findActiveRules(@Param("currentTime") Instant currentTime);

    /**
     * 查询在指定时间点有效的计算规则
     * @param targetTime 指定的时间点
     * @return 在指定时间点有效的计算规则列表
     */
    @Query("SELECT kcr FROM KpiCalculationRule kcr WHERE kcr.effectiveStartTime <= :targetTime AND (kcr.effectiveEndTime IS NULL OR kcr.effectiveEndTime > :targetTime)")
    List<KpiCalculationRule> findRulesEffectiveAt(@Param("targetTime") Instant targetTime);

    /**
     * 查询已过期的计算规则（结束时间早于当前时间）
     * @param currentTime 当前时间
     * @return 已过期的计算规则列表
     */
    @Query("SELECT kcr FROM KpiCalculationRule kcr WHERE kcr.effectiveEndTime IS NOT NULL AND kcr.effectiveEndTime < :currentTime")
    List<KpiCalculationRule> findExpiredRules(@Param("currentTime") Instant currentTime);

    /**
     * 查询尚未生效的计算规则（开始时间晚于当前时间）
     * @param currentTime 当前时间
     * @return 尚未生效的计算规则列表
     */
    @Query("SELECT kcr FROM KpiCalculationRule kcr WHERE kcr.effectiveStartTime > :currentTime")
    List<KpiCalculationRule> findFutureRules(@Param("currentTime") Instant currentTime);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有计算规则
     * @param creatorId 创建者用户ID
     * @return 计算规则列表
     */
    List<KpiCalculationRule> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查找指定KPI的当前有效计算规则
     * 用于获取某个KPI指标当前正在使用的计算规则
     * @param kpiId KPI指标ID
     * @param currentTime 当前时间
     * @return 计算规则（Optional包装）
     */
    @Query("SELECT kcr FROM KpiCalculationRule kcr WHERE kcr.kpi.id = :kpiId AND kcr.effectiveStartTime <= :currentTime AND (kcr.effectiveEndTime IS NULL OR kcr.effectiveEndTime > :currentTime) ORDER BY kcr.version DESC")
    Optional<KpiCalculationRule> findActiveRuleForKpi(@Param("kpiId") Integer kpiId, @Param("currentTime") Instant currentTime);

    /**
     * 查找指定KPI的最新版本计算规则（不考虑有效期）
     * @param kpiId KPI指标ID
     * @return 计算规则（Optional包装）
     */
    @Query("SELECT kcr FROM KpiCalculationRule kcr WHERE kcr.kpi.id = :kpiId ORDER BY kcr.version DESC")
    Optional<KpiCalculationRule> findLatestRuleForKpi(@Param("kpiId") Integer kpiId);

    /**
     * 统计各KPI的计算规则数量
     * @return 包含KPI ID和规则数量的列表
     */
    @Query("SELECT kcr.kpi.id, COUNT(kcr) FROM KpiCalculationRule kcr GROUP BY kcr.kpi.id")
    List<Object[]> countRulesByKpi();
}