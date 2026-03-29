package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.AccountingDeptMapping;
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
 * 核算部门映射关系(AccountingDeptMapping) 数据访问接口
 * 对应表：accounting_dept_mapping
 * 该实体描述了执行部门、开单部门与目标部门之间的映射及成本分摊比例。
 */
@Repository
public interface AccountingDeptMappingRepository extends JpaRepository<AccountingDeptMapping, Integer>, JpaSpecificationExecutor<AccountingDeptMapping> {

    // ==================== 基于单个关联部门的查询 ====================

    /**
     * 根据执行部门ID查询所有映射记录
     * @param executingDeptId 执行核算部门ID
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByExecutingAccountingDept_Id(Integer executingDeptId);

    /**
     * 根据开单部门ID查询所有映射记录
     * @param orderingDeptId 开单核算部门ID
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByOrderingAccountingDept_Id(Integer orderingDeptId);

    /**
     * 根据目标部门ID查询所有映射记录
     * @param targetDeptId 目标核算部门ID
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByTargetAccountingDept_Id(Integer targetDeptId);

    /**
     * 根据创建者用户ID查询其创建的所有映射记录
     * @param creatorId 创建者用户ID
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByCreator_Id(Integer creatorId);

    // ==================== 基于组合关联部门的查询 ====================

    /**
     * 根据执行部门和开单部门查询映射记录
     * @param executingDeptId 执行核算部门ID
     * @param orderingDeptId 开单核算部门ID
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByExecutingAccountingDept_IdAndOrderingAccountingDept_Id(Integer executingDeptId, Integer orderingDeptId);

    /**
     * 根据执行部门和目标部门查询映射记录
     * @param executingDeptId 执行核算部门ID
     * @param targetDeptId 目标核算部门ID
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByExecutingAccountingDept_IdAndTargetAccountingDept_Id(Integer executingDeptId, Integer targetDeptId);

    /**
     * 根据执行部门、开单部门和目标部门精确查询唯一映射记录
     * @param executingDeptId 执行核算部门ID
     * @param orderingDeptId 开单核算部门ID
     * @param targetDeptId 目标核算部门ID
     * @return 映射记录（Optional包装）
     */
    Optional<AccountingDeptMapping> findByExecutingAccountingDept_IdAndOrderingAccountingDept_IdAndTargetAccountingDept_Id(Integer executingDeptId, Integer orderingDeptId, Integer targetDeptId);

    /**
     * 检查指定的三部门组合映射是否已存在
     * @param executingDeptId 执行核算部门ID
     * @param orderingDeptId 开单核算部门ID
     * @param targetDeptId 目标核算部门ID
     * @return 是否存在
     */
    boolean existsByExecutingAccountingDept_IdAndOrderingAccountingDept_IdAndTargetAccountingDept_Id(Integer executingDeptId, Integer orderingDeptId, Integer targetDeptId);

    // ==================== 基于项目类型(item_type)的查询 ====================

    /**
     * 根据项目类型查询映射记录
     * @param itemType 项目类型
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByItemType(String itemType);

    /**
     * 根据项目类型模糊查询映射记录
     * @param itemTypeKeyword 项目类型关键词
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByItemTypeContaining(String itemTypeKeyword);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的映射记录（end_time为null）
     * @return 有效的映射记录列表
     */
    List<AccountingDeptMapping> findByEndTimeIsNull();

    /**
     * 查询指定执行部门所有当前有效的映射记录
     * @param executingDeptId 执行核算部门ID
     * @return 有效的映射记录列表
     */
    List<AccountingDeptMapping> findByExecutingAccountingDept_IdAndEndTimeIsNull(Integer executingDeptId);

    /**
     * 查询指定开单部门所有当前有效的映射记录
     * @param orderingDeptId 开单核算部门ID
     * @return 有效的映射记录列表
     */
    List<AccountingDeptMapping> findByOrderingAccountingDept_IdAndEndTimeIsNull(Integer orderingDeptId);

    /**
     * 查询指定目标部门所有当前有效的映射记录
     * @param targetDeptId 目标核算部门ID
     * @return 有效的映射记录列表
     */
    List<AccountingDeptMapping> findByTargetAccountingDept_IdAndEndTimeIsNull(Integer targetDeptId);

    // ==================== 基于分配比例(allocation_ratio)的查询 ====================

    /**
     * 查询执行部门分摊比例大于等于指定值的记录
     * @param minRatio 最小分摊比例
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByExecutingDeptAllocationRatioGreaterThanEqual(BigDecimal minRatio);

    /**
     * 查询执行部门分摊比例小于等于指定值的记录
     * @param maxRatio 最大分摊比例
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByExecutingDeptAllocationRatioLessThanEqual(BigDecimal maxRatio);

    /**
     * 查询开单部门分摊比例大于等于指定值的记录
     * @param minRatio 最小分摊比例
     * @return 映射记录列表
     */
    List<AccountingDeptMapping> findByOrderingDeptAllocationRatioGreaterThanEqual(BigDecimal minRatio);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点对指定执行部门有效的映射记录
     * 业务逻辑：映射在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param executingDeptId 执行核算部门ID
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的映射记录列表
     */
    @Query("SELECT adm FROM AccountingDeptMapping adm WHERE adm.executingAccountingDept.id = :executingDeptId AND adm.startTime <= :targetTime AND (adm.endTime IS NULL OR adm.endTime > :targetTime)")
    List<AccountingDeptMapping> findActiveMappingsForExecutingDeptAtTime(@Param("executingDeptId") Integer executingDeptId, @Param("targetTime") Instant targetTime);

    /**
     * 查询当前有效的、且执行部门分摊比例不为0的映射记录
     * @return 映射记录列表
     */
    @Query("SELECT adm FROM AccountingDeptMapping adm WHERE adm.endTime IS NULL AND adm.executingDeptAllocationRatio > 0")
    List<AccountingDeptMapping> findActiveMappingsWithExecutingRatio();

    /**
     * 查询特定项目类型下，当前所有有效的映射记录
     * @param itemType 项目类型
     * @return 映射记录列表
     */
    @Query("SELECT adm FROM AccountingDeptMapping adm WHERE adm.itemType = :itemType AND adm.endTime IS NULL")
    List<AccountingDeptMapping> findActiveMappingsByItemType(@Param("itemType") String itemType);
}