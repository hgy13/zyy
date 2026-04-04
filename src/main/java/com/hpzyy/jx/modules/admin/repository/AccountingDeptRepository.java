package com.hpzyy.jx.modules.admin.repository; // Repository接口通常放在repository或dao包下

import com.hpzyy.jx.entity.AccountingDept;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 核算部门(AccountingDept)实体对应的数据访问接口
 */
@Repository
public interface AccountingDeptRepository extends JpaRepository<AccountingDept, Integer>, JpaSpecificationExecutor<AccountingDept> {

    // === 根据字段的精确查询 ===

    /**
     * 根据核算部门代码精确查询（通常具有业务唯一性）
     * @param accountingDeptCode 部门代码
     * @return 符合条件的核算部门（Optional包装，可能为空）
     */
    Optional<AccountingDept> findByAccountingDeptCode(String accountingDeptCode);

    /**
     * 根据核算部门代码检查记录是否存在
     * @param accountingDeptCode 部门代码
     * @return 是否存在
     */
    boolean existsByAccountingDeptCode(String accountingDeptCode);

    // === 根据字段的模糊查询 ===

    /**
     * 根据核算部门名称进行模糊查询
     * @param nameKeyword 名称关键词
     * @return 部门列表
     */
    List<AccountingDept> findByAccountingDeptNameContaining(String nameKeyword);

    /**
     * 根据核算部门类型查询
     * @param accountingDeptType 部门类型
     * @return 部门列表
     */
    List<AccountingDept> findByAccountingDeptType(String accountingDeptType);

    // === 基于有效期的核心业务查询 ===
    // 实体中的 start_time 和 end_time 通常用于标识记录的有效期
    // end_time 为 NULL 表示记录当前有效

    /**
     * 查询所有当前有效的核算部门（end_time 为 null）
     * @return 当前有效的部门列表
     */
    List<AccountingDept> findByEndTimeIsNull();

    /**
     * 查询指定类型且当前有效的核算部门
     * @param accountingDeptType 部门类型
     * @return 部门列表
     */
    List<AccountingDept> findByAccountingDeptTypeAndEndTimeIsNull(String accountingDeptType);

    // === 使用 @Query 注解的复杂查询 ===

    /**
     * 查询在历史上某个特定时间点有效的核算部门
     * 业务逻辑：部门在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param targetTime 指定的时间点
     * @return 在该时间点有效的部门列表
     */
    @Query("SELECT ad FROM AccountingDept ad WHERE ad.startTime <= :targetTime AND (ad.endTime IS NULL OR ad.endTime > :targetTime)")
    List<AccountingDept> findActiveDeptsAtTime(@Param("targetTime") Instant targetTime);

    /**
     * 根据代码和名称进行组合模糊查询（常用于管理后台筛选）
     * @param codeKeyword 代码关键词
     * @param nameKeyword 名称关键词
     * @return 部门列表
     */
    List<AccountingDept> findByAccountingDeptCodeContainingAndAccountingDeptNameContaining(String codeKeyword, String nameKeyword);
}