package com.hpzyy.jx.modules.config.repository;

import com.hpzyy.jx.modules.config.entity.DeptTypeCoefficient;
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
 * 科室类型系数(DeptTypeCoefficient) 数据访问接口
 * 对应表：dept_type_coefficient
 * 用于配置不同核算周期下，各科室类型（如临床、医技、行政等）在绩效计算中使用的系数。
 */
@Repository
public interface DeptTypeCoefficientRepository extends JpaRepository<DeptTypeCoefficient, Integer>, JpaSpecificationExecutor<DeptTypeCoefficient> {

    // ==================== 基于科室类型(dept_type)的查询 ====================

    /**
     * 根据科室类型查询所有系数配置
     * @param deptType 科室类型
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByDeptType(String deptType);

    /**
     * 根据科室类型进行模糊查询
     * @param deptTypeKeyword 科室类型关键词
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByDeptTypeContaining(String deptTypeKeyword);

    // ==================== 基于生效年月(effective_year, effective_month)的查询 ====================

    /**
     * 根据生效年份和月份查询系数配置
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByEffectiveYearAndEffectiveMonth(Integer effectiveYear, Integer effectiveMonth);

    /**
     * 根据科室类型和生效年月查询系数配置
     * @param deptType 科室类型
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 系数配置（Optional包装，通常一种类型一个月只有一个系数）
     */
    Optional<DeptTypeCoefficient> findByDeptTypeAndEffectiveYearAndEffectiveMonth(String deptType, Integer effectiveYear, Integer effectiveMonth);

    /**
     * 根据生效年份查询所有系数配置
     * @param effectiveYear 生效年份
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByEffectiveYear(Integer effectiveYear);

    // ==================== 基于科室系数(dept_coefficient)的查询 ====================

    /**
     * 查询科室系数大于等于指定值的配置
     * @param minCoefficient 最小系数
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByDeptCoefficientGreaterThanEqual(BigDecimal minCoefficient);

    /**
     * 查询科室系数小于等于指定值的配置
     * @param maxCoefficient 最大系数
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByDeptCoefficientLessThanEqual(BigDecimal maxCoefficient);

    /**
     * 查询科室系数在指定范围内的配置
     * @param minCoefficient 最小系数
     * @param maxCoefficient 最大系数
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByDeptCoefficientBetween(BigDecimal minCoefficient, BigDecimal maxCoefficient);

    // ==================== 基于计算公式类型(calculation_formula_type)的查询 ====================

    /**
     * 根据计算公式类型查询系数配置
     * @param calculationFormulaType 计算公式类型
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByCalculationFormulaType(String calculationFormulaType);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的系数配置（end_time为null）
     * @return 当前有效的系数配置列表
     */
    List<DeptTypeCoefficient> findByEndTimeIsNull();

    /**
     * 查询指定科室类型当前有效的系数配置
     * @param deptType 科室类型
     * @return 当前有效的系数配置列表
     */
    List<DeptTypeCoefficient> findByDeptTypeAndEndTimeIsNull(String deptType);

    /**
     * 查询指定生效年月、且当前有效的系数配置
     * @param effectiveYear 生效年份
     * @param effectiveMonth 生效月份
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByEffectiveYearAndEffectiveMonthAndEndTimeIsNull(Integer effectiveYear, Integer effectiveMonth);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有系数配置
     * @param creatorId 创建者用户ID
     * @return 系数配置列表
     */
    List<DeptTypeCoefficient> findByCreator_Id(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点对指定科室类型有效的系数配置
     * 业务逻辑：配置在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param deptType 科室类型
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的系数配置列表
     */
    @Query("SELECT dtc FROM DeptTypeCoefficient dtc WHERE dtc.deptType = :deptType AND dtc.startTime <= :targetTime AND (dtc.endTime IS NULL OR dtc.endTime > :targetTime)")
    List<DeptTypeCoefficient> findActiveCoefficientsForTypeAtTime(@Param("deptType") String deptType, @Param("targetTime") Instant targetTime);

    /**
     * 查询指定科室类型、指定生效年月、且当前有效的系数配置
     * 这是最常用的业务查询：查找某个科室类型在某个月份可用的系数
     * @param deptType 科室类型
     * @param year 生效年份
     * @param month 生效月份
     * @return 系数配置（Optional包装）
     */
    @Query("SELECT dtc FROM DeptTypeCoefficient dtc WHERE dtc.deptType = :deptType AND dtc.effectiveYear = :year AND dtc.effectiveMonth = :month AND dtc.endTime IS NULL")
    Optional<DeptTypeCoefficient> findActiveCoefficientByTypeAndPeriod(@Param("deptType") String deptType, @Param("year") Integer year, @Param("month") Integer month);

    /**
     * 查询指定生效年月下，所有当前有效的科室类型系数（按科室类型分组）
     * 用于一次性获取某个月份所有科室类型的系数配置
     * @param year 年份
     * @param month 月份
     * @return 系数配置列表
     */
    @Query("SELECT dtc FROM DeptTypeCoefficient dtc WHERE dtc.effectiveYear = :year AND dtc.effectiveMonth = :month AND dtc.endTime IS NULL")
    List<DeptTypeCoefficient> findAllActiveCoefficientsByPeriod(@Param("year") Integer year, @Param("month") Integer month);

    /**
     * 根据描述信息(remark)模糊查询系数配置
     * @param keyword 描述关键词
     * @return 系数配置列表
     */
    @Query("SELECT dtc FROM DeptTypeCoefficient dtc WHERE dtc.remark LIKE %:keyword%")
    List<DeptTypeCoefficient> findByRemarkContaining(@Param("keyword") String keyword);
}