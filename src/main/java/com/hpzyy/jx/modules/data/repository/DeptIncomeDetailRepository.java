package com.hpzyy.jx.modules.data.repository;

import com.hpzyy.jx.entity.DeptIncomeDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * 部门收入明细(DeptIncomeDetail) 数据访问接口
 * 对应表：dept_income_detail
 */
@Repository
public interface DeptIncomeDetailRepository extends JpaRepository<DeptIncomeDetail, Integer>, JpaSpecificationExecutor<DeptIncomeDetail> {

    // ==================== 基于关联的收入主数据(income_data)的查询 ====================

    /**
     * 根据收入主数据ID查询所有明细记录
     * @param incomeDataId 收入主数据ID
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByIncomeData_Id(Integer incomeDataId);

    /**
     * 根据收入主数据ID查询，并按金额倒序排列
     * @param incomeDataId 收入主数据ID
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByIncomeData_IdOrderByAmountDesc(Integer incomeDataId);

    // ==================== 基于HIS项目代码(his_item_code)的查询 ====================

    /**
     * 根据HIS项目代码查询明细记录
     * @param hisItemCode HIS项目代码
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByHisItemCode(String hisItemCode);

    /**
     * 根据HIS项目代码进行模糊查询
     * @param hisItemCodeKeyword HIS项目代码关键词
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByHisItemCodeContaining(String hisItemCodeKeyword);

    /**
     * 检查指定的HIS项目代码在指定收入主数据中是否存在
     * @param incomeDataId 收入主数据ID
     * @param hisItemCode HIS项目代码
     * @return 是否存在
     */
    boolean existsByIncomeData_IdAndHisItemCode(Integer incomeDataId, String hisItemCode);

    // ==================== 基于项目名称(item_name)的查询 ====================

    /**
     * 根据项目名称进行模糊查询
     * @param itemNameKeyword 项目名称关键词
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByItemNameContaining(String itemNameKeyword);

    /**
     * 根据收入主数据和项目名称组合查询
     * @param incomeDataId 收入主数据ID
     * @param itemNameKeyword 项目名称关键词
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByIncomeData_IdAndItemNameContaining(Integer incomeDataId, String itemNameKeyword);

    // ==================== 基于执行科室(executing_dept_code)的查询 ====================

    /**
     * 根据执行科室代码查询明细记录
     * @param executingDeptCode 执行科室代码
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByExecutingDeptCode(String executingDeptCode);

    /**
     * 根据执行科室代码模糊查询
     * @param executingDeptCodeKeyword 执行科室代码关键词
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByExecutingDeptCodeContaining(String executingDeptCodeKeyword);

    // ==================== 基于开单科室(ordering_dept_code)的查询 ====================

    /**
     * 根据开单科室代码查询明细记录
     * @param orderingDeptCode 开单科室代码
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByOrderingDeptCode(String orderingDeptCode);

    /**
     * 根据开单科室代码模糊查询
     * @param orderingDeptCodeKeyword 开单科室代码关键词
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByOrderingDeptCodeContaining(String orderingDeptCodeKeyword);

    // ==================== 基于金额(amount)的查询 ====================

    /**
     * 查询金额大于等于指定值的明细记录
     * @param minAmount 最小金额
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByAmountGreaterThanEqual(BigDecimal minAmount);

    /**
     * 查询金额小于等于指定值的明细记录
     * @param maxAmount 最大金额
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByAmountLessThanEqual(BigDecimal maxAmount);

    /**
     * 查询金额在指定范围内的明细记录
     * @param minAmount 最小金额
     * @param maxAmount 最大金额
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);

    // ==================== 基于数量和单价(quantity, unit_price)的查询 ====================

    /**
     * 查询数量大于等于指定值的明细记录
     * @param minQuantity 最小数量
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByQuantityGreaterThanEqual(BigDecimal minQuantity);

    /**
     * 查询单价大于等于指定值的明细记录
     * @param minUnitPrice 最小单价
     * @return 收入明细列表
     */
    List<DeptIncomeDetail> findByUnitPriceGreaterThanEqual(BigDecimal minUnitPrice);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 统计指定收入主数据下的总金额
     * @param incomeDataId 收入主数据ID
     * @return 总金额
     */
    @Query("SELECT SUM(did.amount) FROM DeptIncomeDetail did WHERE did.incomeData.id = :incomeDataId")
    BigDecimal sumAmountByIncomeData(@Param("incomeDataId") Integer incomeDataId);

    /**
     * 统计指定收入主数据下，各HIS项目代码的金额小计
     * @param incomeDataId 收入主数据ID
     * @return 包含HIS项目代码和金额小计的列表
     */
    @Query("SELECT did.hisItemCode, SUM(did.amount) FROM DeptIncomeDetail did WHERE did.incomeData.id = :incomeDataId GROUP BY did.hisItemCode")
    List<Object[]> sumAmountByHisItemCode(@Param("incomeDataId") Integer incomeDataId);

    /**
     * 查找指定收入主数据中金额排名前N的明细
     * @param incomeDataId 收入主数据ID
     * @param limit 返回记录数
     * @return 收入明细列表
     */
    @Query("SELECT did FROM DeptIncomeDetail did WHERE did.incomeData.id = :incomeDataId ORDER BY did.amount DESC")
    List<DeptIncomeDetail> findTopByIncomeDataOrderByAmount(@Param("incomeDataId") Integer incomeDataId, @Param("limit") int limit);

    /**
     * 查找有执行科室但无开单科室（或反之）的明细记录
     * 用于数据完整性检查
     * @return 收入明细列表
     */
    @Query("SELECT did FROM DeptIncomeDetail did WHERE (did.executingDeptCode IS NOT NULL AND did.orderingDeptCode IS NULL) OR (did.executingDeptCode IS NULL AND did.orderingDeptCode IS NOT NULL)")
    List<DeptIncomeDetail> findDetailsWithIncompleteDeptInfo();
}