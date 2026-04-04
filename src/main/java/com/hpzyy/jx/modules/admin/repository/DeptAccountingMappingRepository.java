package com.hpzyy.jx.modules.admin.repository;

import com.hpzyy.jx.entity.DeptAccountingMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 部门与核算部门映射(DeptAccountingMapping) 数据访问接口
 * 对应表：dept_accounting_mapping
 * 记录业务部门(Department)与核算部门(AccountingDept)之间的关联关系。
 */
@Repository
public interface DeptAccountingMappingRepository extends JpaRepository<DeptAccountingMapping, Integer>, JpaSpecificationExecutor<DeptAccountingMapping> {

    // ==================== 基于部门(dept)的查询 ====================

    /**
     * 根据部门ID查询所有映射关系
     * @param deptId 部门ID
     * @return 映射关系列表
     */
    List<DeptAccountingMapping> findByDept_Id(Integer deptId);

    /**
     * 根据部门ID查询，并按创建时间倒序排列
     * @param deptId 部门ID
     * @return 映射关系列表
     */
    List<DeptAccountingMapping> findByDept_IdOrderByCreatedAtDesc(Integer deptId);

    // ==================== 基于核算部门(accounting_dept)的查询 ====================

    /**
     * 根据核算部门ID查询所有映射关系
     * @param accountingDeptId 核算部门ID
     * @return 映射关系列表
     */
    List<DeptAccountingMapping> findByAccountingDept_Id(Integer accountingDeptId);

    /**
     * 根据核算部门ID查询，并按创建时间倒序排列
     * @param accountingDeptId 核算部门ID
     * @return 映射关系列表
     */
    List<DeptAccountingMapping> findByAccountingDept_IdOrderByCreatedAtDesc(Integer accountingDeptId);

    // ==================== 基于双向关联的查询 ====================

    /**
     * 根据部门ID和核算部门ID精确查询映射关系
     * @param deptId 部门ID
     * @param accountingDeptId 核算部门ID
     * @return 映射关系（Optional包装）
     */
    Optional<DeptAccountingMapping> findByDept_IdAndAccountingDept_Id(Integer deptId, Integer accountingDeptId);

    /**
     * 检查指定的部门与核算部门组合是否已存在映射
     * @param deptId 部门ID
     * @param accountingDeptId 核算部门ID
     * @return 是否存在映射
     */
    boolean existsByDept_IdAndAccountingDept_Id(Integer deptId, Integer accountingDeptId);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的映射关系（end_time为null）
     * @return 当前有效的映射关系列表
     */
    List<DeptAccountingMapping> findByEndTimeIsNull();

    /**
     * 查询指定部门当前有效的映射关系
     * @param deptId 部门ID
     * @return 当前有效的映射关系列表
     */
    List<DeptAccountingMapping> findByDept_IdAndEndTimeIsNull(Integer deptId);

    /**
     * 查询指定核算部门当前有效的映射关系
     * @param accountingDeptId 核算部门ID
     * @return 当前有效的映射关系列表
     */
    List<DeptAccountingMapping> findByAccountingDept_IdAndEndTimeIsNull(Integer accountingDeptId);

    /**
     * 查询指定部门与核算部门组合的当前有效映射
     * @param deptId 部门ID
     * @param accountingDeptId 核算部门ID
     * @return 映射关系（Optional包装）
     */
    Optional<DeptAccountingMapping> findByDept_IdAndAccountingDept_IdAndEndTimeIsNull(Integer deptId, Integer accountingDeptId);

    // ==================== 基于创建者(creator)的查询 ====================

    /**
     * 根据创建者用户ID查询其创建的所有映射关系
     * @param creatorId 创建者用户ID
     * @return 映射关系列表
     */
    List<DeptAccountingMapping> findByCreator_Id(Integer creatorId);

    /**
     * 查询创建者创建的、当前有效的映射关系
     * @param creatorId 创建者用户ID
     * @return 映射关系列表
     */
    List<DeptAccountingMapping> findByCreator_IdAndEndTimeIsNull(Integer creatorId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点有效的映射关系
     * 业务逻辑：映射在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的映射关系列表
     */
    @Query("SELECT dam FROM DeptAccountingMapping dam WHERE dam.startTime <= :targetTime AND (dam.endTime IS NULL OR dam.endTime > :targetTime)")
    List<DeptAccountingMapping> findActiveMappingsAtTime(@Param("targetTime") Instant targetTime);

    /**
     * 查询指定部门在历史上某个时间点有效的核算部门映射
     * @param deptId 部门ID
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的映射关系列表
     */
    @Query("SELECT dam FROM DeptAccountingMapping dam WHERE dam.dept.id = :deptId AND dam.startTime <= :targetTime AND (dam.endTime IS NULL OR dam.endTime > :targetTime)")
    List<DeptAccountingMapping> findActiveMappingsForDeptAtTime(@Param("deptId") Integer deptId, @Param("targetTime") Instant targetTime);

    /**
     * 查询指定核算部门在历史上某个时间点关联的所有部门
     * @param accountingDeptId 核算部门ID
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的映射关系列表
     */
    @Query("SELECT dam FROM DeptAccountingMapping dam WHERE dam.accountingDept.id = :accountingDeptId AND dam.startTime <= :targetTime AND (dam.endTime IS NULL OR dam.endTime > :targetTime)")
    List<DeptAccountingMapping> findActiveMappingsForAccountingDeptAtTime(@Param("accountingDeptId") Integer accountingDeptId, @Param("targetTime") Instant targetTime);

    /**
     * 根据描述信息(remark)模糊查询映射关系
     * @param keyword 描述关键词
     * @return 映射关系列表
     */
    @Query("SELECT dam FROM DeptAccountingMapping dam WHERE dam.remark LIKE %:keyword%")
    List<DeptAccountingMapping> findByRemarkContaining(@Param("keyword") String keyword);
}