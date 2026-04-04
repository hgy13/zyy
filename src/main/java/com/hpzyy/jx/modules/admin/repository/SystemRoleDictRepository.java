package com.hpzyy.jx.modules.admin.repository;

import com.hpzyy.jx.entity.SystemRoleDict;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 系统角色字典(SystemRoleDict) 数据访问接口
 * 对应表：system_role_dict
 */
@Repository
public interface SystemRoleDictRepository extends JpaRepository<SystemRoleDict, Integer>, JpaSpecificationExecutor<SystemRoleDict> {

    // ==================== 基于角色代码(role_code)的查询 ====================

    /**
     * 根据角色代码精确查询角色
     * @param roleCode 角色代码
     * @return 角色（Optional包装）
     */
    Optional<SystemRoleDict> findByRoleCode(String roleCode);

    /**
     * 检查指定的角色代码是否已存在
     * @param roleCode 角色代码
     * @return 是否存在
     */
    boolean existsByRoleCode(String roleCode);

    /**
     * 根据角色代码进行模糊查询
     * @param roleCodeKeyword 角色代码关键词
     * @return 角色列表
     */
    List<SystemRoleDict> findByRoleCodeContaining(String roleCodeKeyword);

    // ==================== 基于角色名称(role_name)的查询 ====================

    /**
     * 根据角色名称精确查询角色
     * @param roleName 角色名称
     * @return 角色列表
     */
    List<SystemRoleDict> findByRoleName(String roleName);

    /**
     * 根据角色名称进行模糊查询
     * @param roleNameKeyword 角色名称关键词
     * @return 角色列表
     */
    List<SystemRoleDict> findByRoleNameContaining(String roleNameKeyword);

    /**
     * 根据角色代码和名称组合查询
     * @param roleCode 角色代码
     * @param roleName 角色名称
     * @return 角色列表
     */
    List<SystemRoleDict> findByRoleCodeAndRoleName(String roleCode, String roleName);

    // ==================== 基于启用状态(is_enabled)的查询 ====================

    /**
     * 查询所有已启用的角色
     * @return 已启用的角色列表
     */
    List<SystemRoleDict> findByIsEnabledTrue();

    /**
     * 查询所有已禁用的角色
     * @return 已禁用的角色列表
     */
    List<SystemRoleDict> findByIsEnabledFalse();

    /**
     * 根据角色代码查询已启用的角色
     * @param roleCode 角色代码
     * @return 角色（Optional包装）
     */
    Optional<SystemRoleDict> findByRoleCodeAndIsEnabledTrue(String roleCode);

    // ==================== 基于显示顺序(display_order)的查询 ====================

    /**
     * 查询所有角色，并按显示顺序升序排列
     * @return 按显示顺序排序的角色列表
     */
    List<SystemRoleDict> findAllByOrderByDisplayOrderAsc();

    /**
     * 查询显示顺序大于等于指定值的角色
     * @param minOrder 最小显示顺序
     * @return 角色列表
     */
    List<SystemRoleDict> findByDisplayOrderGreaterThanEqual(Integer minOrder);

    /**
     * 查询显示顺序小于等于指定值的角色
     * @param maxOrder 最大显示顺序
     * @return 角色列表
     */
    List<SystemRoleDict> findByDisplayOrderLessThanEqual(Integer maxOrder);

    /**
     * 查询显示顺序在指定范围内的角色
     * @param minOrder 最小显示顺序
     * @param maxOrder 最大显示顺序
     * @return 角色列表
     */
    List<SystemRoleDict> findByDisplayOrderBetween(Integer minOrder, Integer maxOrder);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询所有已启用的角色，并按显示顺序升序排列
     * 用于获取系统中可用的角色列表（如下拉框选择）
     * @return 已启用且排序的角色列表
     */
    @Query("SELECT srd FROM SystemRoleDict srd WHERE srd.isEnabled = true ORDER BY srd.displayOrder ASC")
    List<SystemRoleDict> findEnabledRolesOrdered();

    /**
     * 根据描述信息(role_description)模糊查询角色
     * @param keyword 描述关键词
     * @return 角色列表
     */
    @Query("SELECT srd FROM SystemRoleDict srd WHERE srd.roleDescription LIKE %:keyword%")
    List<SystemRoleDict> findByRoleDescriptionContaining(@Param("keyword") String keyword);

    /**
     * 根据备注信息(remark)模糊查询角色
     * @param keyword 备注关键词
     * @return 角色列表
     */
    @Query("SELECT srd FROM SystemRoleDict srd WHERE srd.remark LIKE %:keyword%")
    List<SystemRoleDict> findByRemarkContaining(@Param("keyword") String keyword);
}