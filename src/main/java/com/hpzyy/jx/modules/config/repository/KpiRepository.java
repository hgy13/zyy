package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.Kpi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * KPI指标(Kpi) 数据访问接口
 * 对应表：kpi
 */
@Repository
public interface KpiRepository extends JpaRepository<Kpi, Integer>, JpaSpecificationExecutor<Kpi> {

    // ==================== 基于KPI代码(kpi_code)的查询 ====================

    /**
     * 根据KPI代码精确查询KPI指标
     * @param kpiCode KPI代码
     * @return KPI指标（Optional包装）
     */
    Optional<Kpi> findByKpiCode(String kpiCode);

    /**
     * 检查指定的KPI代码是否已存在
     * @param kpiCode KPI代码
     * @return 是否存在
     */
    boolean existsByKpiCode(String kpiCode);

    /**
     * 根据KPI代码进行模糊查询
     * @param kpiCodeKeyword KPI代码关键词
     * @return KPI指标列表
     */
    List<Kpi> findByKpiCodeContaining(String kpiCodeKeyword);

    // ==================== 基于KPI名称(kpi_name)的查询 ====================

    /**
     * 根据KPI名称进行模糊查询
     * @param kpiName KPI名称关键词
     * @return KPI指标列表
     */
    List<Kpi> findByKpiNameContaining(String kpiName);

    /**
     * 根据KPI代码和名称组合查询
     * @param kpiCode KPI代码
     * @param kpiName KPI名称
     * @return KPI指标列表
     */
    List<Kpi> findByKpiCodeAndKpiName(String kpiCode, String kpiName);

    // ==================== 基于KPI类型(kpi_type)的查询 ====================

    /**
     * 根据KPI类型查询KPI指标
     * @param kpiType KPI类型
     * @return KPI指标列表
     */
    List<Kpi> findByKpiType(String kpiType);

    /**
     * 根据KPI类型进行模糊查询
     * @param kpiTypeKeyword KPI类型关键词
     * @return KPI指标列表
     */
    List<Kpi> findByKpiTypeContaining(String kpiTypeKeyword);

    // ==================== 基于业务归属(business_affiliation)的查询 ====================

    /**
     * 根据业务归属查询KPI指标
     * @param businessAffiliation 业务归属
     * @return KPI指标列表
     */
    List<Kpi> findByBusinessAffiliation(String businessAffiliation);

    // ==================== 基于方向(direction)的查询 ====================

    /**
     * 根据方向查询KPI指标
     * @param direction 方向（正向、负向）
     * @return KPI指标列表
     */
    List<Kpi> findByDirection(String direction);

    // ==================== 基于计算方法(calculation_method)的查询 ====================

    /**
     * 根据计算方法查询KPI指标
     * @param calculationMethod 计算方法
     * @return KPI指标列表
     */
    List<Kpi> findByCalculationMethod(String calculationMethod);

    /**
     * 根据计算方法进行模糊查询
     * @param calculationMethodKeyword 计算方法关键词
     * @return KPI指标列表
     */
    List<Kpi> findByCalculationMethodContaining(String calculationMethodKeyword);

    // ==================== 基于数据源(data_source)的查询 ====================

    /**
     * 根据数据源查询KPI指标
     * @param dataSource 数据源
     * @return KPI指标列表
     */
    List<Kpi> findByDataSource(String dataSource);

    /**
     * 根据数据源进行模糊查询
     * @param dataSourceKeyword 数据源关键词
     * @return KPI指标列表
     */
    List<Kpi> findByDataSourceContaining(String dataSourceKeyword);

    // ==================== 基于启用状态(is_enabled)的查询 ====================

    /**
     * 查询所有已启用的KPI指标
     * @return 已启用的KPI指标列表
     */
    List<Kpi> findByIsEnabledTrue();

    /**
     * 查询所有已禁用的KPI指标
     * @return 已禁用的KPI指标列表
     */
    List<Kpi> findByIsEnabledFalse();

    /**
     * 查询指定KPI类型下已启用的KPI指标
     * @param kpiType KPI类型
     * @return KPI指标列表
     */
    List<Kpi> findByKpiTypeAndIsEnabledTrue(String kpiType);

    /**
     * 查询指定业务归属下已启用的KPI指标
     * @param businessAffiliation 业务归属
     * @return KPI指标列表
     */
    List<Kpi> findByBusinessAffiliationAndIsEnabledTrue(String businessAffiliation);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的KPI指标（end_time为null）
     * @return 当前有效的KPI指标列表
     */
    List<Kpi> findByEndTimeIsNull();

    /**
     * 查询当前有效且已启用的KPI指标
     * @return KPI指标列表
     */
    List<Kpi> findByEndTimeIsNullAndIsEnabledTrue();

    /**
     * 查询指定KPI类型下，当前有效且已启用的KPI指标
     * @param kpiType KPI类型
     * @return KPI指标列表
     */
    List<Kpi> findByKpiTypeAndEndTimeIsNullAndIsEnabledTrue(String kpiType);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有KPI指标
     * @param creatorId 创建者用户ID
     * @return KPI指标列表
     */
    List<Kpi> findByCreator_Id(Integer creatorId);

    /**
     * 查询创建者创建的、当前有效的KPI指标
     * @param creatorId 创建者用户ID
     * @return KPI指标列表
     */
    List<Kpi> findByCreator_IdAndEndTimeIsNull(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点有效的KPI指标
     * 业务逻辑：KPI在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的KPI指标列表
     */
    @Query("SELECT k FROM Kpi k WHERE k.startTime <= :targetTime AND (k.endTime IS NULL OR k.endTime > :targetTime)")
    List<Kpi> findActiveKpisAtTime(@Param("targetTime") Instant targetTime);

    /**
     * 查询当前可用的KPI指标（按KPI代码排序）
     * 返回：当前有效、已启用、且按KPI代码排序的列表
     * @return 可用KPI指标列表
     */
    @Query("SELECT k FROM Kpi k WHERE k.endTime IS NULL AND k.isEnabled = true ORDER BY k.kpiCode ASC")
    List<Kpi> findAvailableKpis();

    /**
     * 根据描述信息(kpi_description)模糊查询KPI指标
     * @param keyword 描述关键词
     * @return KPI指标列表
     */
    @Query("SELECT k FROM Kpi k WHERE k.kpiDescription LIKE %:keyword%")
    List<Kpi> findByKpiDescriptionContaining(@Param("keyword") String keyword);

    /**
     * 根据计算公式(calculation_formula)模糊查询KPI指标
     * @param keyword 公式关键词
     * @return KPI指标列表
     */
    @Query("SELECT k FROM Kpi k WHERE k.calculationFormula LIKE %:keyword%")
    List<Kpi> findByCalculationFormulaContaining(@Param("keyword") String keyword);
}