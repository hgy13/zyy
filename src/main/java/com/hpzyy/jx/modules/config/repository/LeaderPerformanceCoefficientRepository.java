package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.LeaderPerformanceCoefficient;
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
 * 领导绩效系数(LeaderPerformanceCoefficient) 数据访问接口
 * 对应表：leader_performance_coefficient
 * 用于配置不同领导角色类型、具体角色、参考基准在特定月份的绩效提升系数。
 */
@Repository
public interface LeaderPerformanceCoefficientRepository extends JpaRepository<LeaderPerformanceCoefficient, Integer>, JpaSpecificationExecutor<LeaderPerformanceCoefficient> {

    // ==================== 基于角色类型(role_type)的查询 ====================

    /**
     * 根据角色类型查询领导绩效系数
     * @param roleType 角色类型
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByRoleType(String roleType);

    /**
     * 根据角色类型进行模糊查询
     * @param roleTypeKeyword 角色类型关键词
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByRoleTypeContaining(String roleTypeKeyword);

    // ==================== 基于具体角色(specific_role)的查询 ====================

    /**
     * 根据具体角色查询领导绩效系数
     * @param specificRole 具体角色
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findBySpecificRole(String specificRole);

    /**
     * 查询具有具体角色的系数配置（specific_role不为空）
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findBySpecificRoleIsNotNull();

    // ==================== 基于参考基准(reference_benchmark)的查询 ====================

    /**
     * 根据参考基准查询领导绩效系数
     * @param referenceBenchmark 参考基准
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByReferenceBenchmark(String referenceBenchmark);

    /**
     * 根据参考基准进行模糊查询
     * @param referenceBenchmarkKeyword 参考基准关键词
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByReferenceBenchmarkContaining(String referenceBenchmarkKeyword);

    // ==================== 基于生效年月(effective_year, effective_month)的查询 ====================

    /**
     * 根据生效年份和月份查询领导绩效系数
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByEffectiveYearAndEffectiveMonth(Integer effectiveYear, Integer effectiveMonth);

    /**
     * 根据角色类型、生效年月查询领导绩效系数
     * @param roleType 角色类型
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 领导绩效系数（Optional包装）
     */
    Optional<LeaderPerformanceCoefficient> findByRoleTypeAndEffectiveYearAndEffectiveMonth(String roleType, Integer effectiveYear, Integer effectiveMonth);

    /**
     * 根据生效年份查询所有系数配置
     * @param effectiveYear 生效年份
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByEffectiveYear(Integer effectiveYear);

    // ==================== 基于提升系数(uplift_ratio)的查询 ====================

    /**
     * 查询提升系数大于等于指定值的配置
     * @param minRatio 最小提升系数
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByUpliftRatioGreaterThanEqual(BigDecimal minRatio);

    /**
     * 查询提升系数小于等于指定值的配置
     * @param maxRatio 最大提升系数
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByUpliftRatioLessThanEqual(BigDecimal maxRatio);

    /**
     * 查询提升系数在指定范围内的配置
     * @param minRatio 最小提升系数
     * @param maxRatio 最大提升系数
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByUpliftRatioBetween(BigDecimal minRatio, BigDecimal maxRatio);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的领导绩效系数（end_time为null）
     * @return 当前有效的领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByEndTimeIsNull();

    /**
     * 查询指定角色类型当前有效的领导绩效系数
     * @param roleType 角色类型
     * @return 当前有效的领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByRoleTypeAndEndTimeIsNull(String roleType);

    /**
     * 查询指定生效年月、且当前有效的领导绩效系数
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByEffectiveYearAndEffectiveMonthAndEndTimeIsNull(Integer effectiveYear, Integer effectiveMonth);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有领导绩效系数
     * @param creatorId 创建者用户ID
     * @return 领导绩效系数列表
     */
    List<LeaderPerformanceCoefficient> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点有效的领导绩效系数
     * 业务逻辑：系数在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的领导绩效系数列表
     */
    @Query("SELECT lpc FROM LeaderPerformanceCoefficient lpc WHERE lpc.startTime <= :targetTime AND (lpc.endTime IS NULL OR lpc.endTime > :targetTime)")
    List<LeaderPerformanceCoefficient> findActiveCoefficientsAtTime(@Param("targetTime") Instant targetTime);

    /**
     * 查询指定角色类型、指定生效年月、且当前有效的领导绩效系数
     * 这是最常用的业务查询：查找某个领导角色在某个月份可用的绩效提升系数
     * @param roleType 角色类型
     * @param year 生效年份
     * @param month 生效月份
     * @return 领导绩效系数（Optional包装）
     */
    @Query("SELECT lpc FROM LeaderPerformanceCoefficient lpc WHERE lpc.roleType = :roleType AND lpc.effectiveYear = :year AND lpc.effectiveMonth = :month AND lpc.endTime IS NULL")
    Optional<LeaderPerformanceCoefficient> findActiveCoefficientByRoleAndPeriod(@Param("roleType") String roleType, @Param("year") Integer year, @Param("month") Integer month);

    /**
     * 查询指定生效年月下，所有当前有效的领导绩效系数（按角色类型分组）
     * 用于一次性获取某个月份所有领导角色的系数配置
     * @param year 年份
     * @param month 月份
     * @return 领导绩效系数列表
     */
    @Query("SELECT lpc FROM LeaderPerformanceCoefficient lpc WHERE lpc.effectiveYear = :year AND lpc.effectiveMonth = :month AND lpc.endTime IS NULL")
    List<LeaderPerformanceCoefficient> findAllActiveCoefficientsByPeriod(@Param("year") Integer year, @Param("month") Integer month);

    /**
     * 根据描述信息(remark)模糊查询领导绩效系数
     * @param keyword 描述关键词
     * @return 领导绩效系数列表
     */
    @Query("SELECT lpc FROM LeaderPerformanceCoefficient lpc WHERE lpc.remark LIKE %:keyword%")
    List<LeaderPerformanceCoefficient> findByRemarkContaining(@Param("keyword") String keyword);
}