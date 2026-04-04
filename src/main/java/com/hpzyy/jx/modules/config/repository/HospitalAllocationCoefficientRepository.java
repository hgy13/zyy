package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.HospitalAllocationCoefficient;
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
 * 医院分配系数(HospitalAllocationCoefficient) 数据访问接口
 * 对应表：hospital_allocation_coefficient
 */
@Repository
public interface HospitalAllocationCoefficientRepository extends JpaRepository<HospitalAllocationCoefficient, Integer>, JpaSpecificationExecutor<HospitalAllocationCoefficient> {

    // ==================== 基于生效年月(effective_year, effective_month)的查询 ====================

    /**
     * 根据生效年份和月份查询分配系数
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 分配系数（Optional包装，通常一个月只有一个全院级系数）
     */
    Optional<HospitalAllocationCoefficient> findByEffectiveYearAndEffectiveMonth(Integer effectiveYear, Integer effectiveMonth);

    /**
     * 根据生效年份查询所有分配系数
     * @param effectiveYear 生效年份
     * @return 分配系数列表
     */
    List<HospitalAllocationCoefficient> findByEffectiveYear(Integer effectiveYear);

    // ==================== 基于分配系数值(allocation_coefficient)的查询 ====================

    /**
     * 查询分配系数值大于等于指定值的记录
     * @param minCoefficient 最小系数
     * @return 分配系数列表
     */
    List<HospitalAllocationCoefficient> findByAllocationCoefficientGreaterThanEqual(BigDecimal minCoefficient);

    /**
     * 查询分配系数值小于等于指定值的记录
     * @param maxCoefficient 最大系数
     * @return 分配系数列表
     */
    List<HospitalAllocationCoefficient> findByAllocationCoefficientLessThanEqual(BigDecimal maxCoefficient);

    /**
     * 查询分配系数值在指定范围内的记录
     * @param minCoefficient 最小系数
     * @param maxCoefficient 最大系数
     * @return 分配系数列表
     */
    List<HospitalAllocationCoefficient> findByAllocationCoefficientBetween(BigDecimal minCoefficient, BigDecimal maxCoefficient);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的分配系数（end_time为null）
     * @return 当前有效的分配系数列表
     */
    List<HospitalAllocationCoefficient> findByEndTimeIsNull();

    /**
     * 查询指定生效年月、且当前有效的分配系数
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 分配系数（Optional包装）
     */
    Optional<HospitalAllocationCoefficient> findByEffectiveYearAndEffectiveMonthAndEndTimeIsNull(Integer effectiveYear, Integer effectiveMonth);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有分配系数
     * @param creatorId 创建者用户ID
     * @return 分配系数列表
     */
    List<HospitalAllocationCoefficient> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点有效的分配系数
     * 业务逻辑：系数在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的分配系数列表
     */
    @Query("SELECT hac FROM HospitalAllocationCoefficient hac WHERE hac.startTime <= :targetTime AND (hac.endTime IS NULL OR hac.endTime > :targetTime)")
    List<HospitalAllocationCoefficient> findActiveCoefficientsAtTime(@Param("targetTime") Instant targetTime);

    /**
     * 查找指定生效年月、且当前有效的分配系数（与 findByEffectiveYearAndEffectiveMonthAndEndTimeIsNull 功能相同，但通过 JPQL 可展示另一种写法）
     * 这是最常用的业务查询：查找某个月份可用的全院级分配系数
     * @param year 年份
     * @param month 月份
     * @return 分配系数（Optional包装）
     */
    @Query("SELECT hac FROM HospitalAllocationCoefficient hac WHERE hac.effectiveYear = :year AND hac.effectiveMonth = :month AND hac.endTime IS NULL")
    Optional<HospitalAllocationCoefficient> findActiveCoefficientByPeriod(@Param("year") Integer year, @Param("month") Integer month);

    /**
     * 根据描述信息(remark)模糊查询分配系数
     * @param keyword 描述关键词
     * @return 分配系数列表
     */
    @Query("SELECT hac FROM HospitalAllocationCoefficient hac WHERE hac.remark LIKE %:keyword%")
    List<HospitalAllocationCoefficient> findByRemarkContaining(@Param("keyword") String keyword);
}