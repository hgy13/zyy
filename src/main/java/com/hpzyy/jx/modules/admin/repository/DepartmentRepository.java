package com.hpzyy.jx.modules.admin.repository;

import com.hpzyy.jx.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 部门(Department) 数据访问接口
 * 对应表：department
 */
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer>, JpaSpecificationExecutor<Department> {

    // ==================== 基于部门代码(dept_code)和名称(dept_name)的查询 ====================

    /**
     * 根据部门代码精确查询部门
     * @param deptCode 部门代码
     * @return 部门（Optional包装）
     */
    Optional<Department> findByDeptCode(String deptCode);

    /**
     * 检查指定的部门代码是否已存在
     * @param deptCode 部门代码
     * @return 是否存在
     */
    boolean existsByDeptCode(String deptCode);

    /**
     * 根据部门名称进行模糊查询
     * @param deptName 部门名称关键词
     * @return 部门列表
     */
    List<Department> findByDeptNameContaining(String deptName);

    /**
     * 根据部门代码和名称组合查询
     * @param deptCode 部门代码
     * @param deptName 部门名称
     * @return 部门列表
     */
    List<Department> findByDeptCodeAndDeptName(String deptCode, String deptName);

    // ==================== 基于部门类型(dept_type)的查询 ====================

    /**
     * 根据部门类型查询部门
     * @param deptType 部门类型
     * @return 部门列表
     */
    List<Department> findByDeptType(String deptType);

    /**
     * 根据部门类型进行模糊查询
     * @param deptTypeKeyword 部门类型关键词
     * @return 部门列表
     */
    List<Department> findByDeptTypeContaining(String deptTypeKeyword);

    // ==================== 基于上级部门(parent_dept)的树形结构查询 ====================

    /**
     * 查询所有顶级部门（parent_dept 为 null）
     * @return 顶级部门列表
     */
    List<Department> findByParentDeptIsNull();

    /**
     * 根据上级部门ID查询其所有直接子部门
     * @param parentDeptId 上级部门ID
     * @return 子部门列表
     */
    List<Department> findByParentDept_Id(Integer parentDeptId);

    /**
     * 根据上级部门ID查询，并按部门代码排序
     * @param parentDeptId 上级部门ID
     * @return 子部门列表
     */
    List<Department> findByParentDept_IdOrderByDeptCodeAsc(Integer parentDeptId);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的部门（end_time为null）
     * @return 当前有效的部门列表
     */
    List<Department> findByEndTimeIsNull();

    /**
     * 查询指定部门类型下当前有效的部门
     * @param deptType 部门类型
     * @return 当前有效的部门列表
     */
    List<Department> findByDeptTypeAndEndTimeIsNull(String deptType);

    /**
     * 查询指定上级部门下，当前有效的子部门
     * @param parentDeptId 上级部门ID
     * @return 当前有效的子部门列表
     */
    List<Department> findByParentDept_IdAndEndTimeIsNull(Integer parentDeptId);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询在历史上某个特定时间点有效的部门
     * 业务逻辑：部门在该时间点已生效(start_time <= targetTime) 且 尚未失效(end_time > targetTime 或为 null)
     * @param targetTime 指定的历史时间点
     * @return 在该时间点有效的部门列表
     */
    @Query("SELECT d FROM Department d WHERE d.startTime <= :targetTime AND (d.endTime IS NULL OR d.endTime > :targetTime)")
    List<Department> findActiveDepartmentsAtTime(@Param("targetTime") Instant targetTime);

    /**
     * 递归查询某个部门的所有子孙部门（包括直接和间接子部门）
     * 注意：此方法依赖于数据库的递归查询支持（如 MySQL 8+ 的 WITH RECURSIVE）
     * 此示例为通用思路，具体SQL需根据数据库调整
     */
    @Query(value = "WITH RECURSIVE dept_tree AS (" +
            "  SELECT * FROM department WHERE dept_id = :rootDeptId " +
            "  UNION ALL " +
            "  SELECT d.* FROM department d INNER JOIN dept_tree dt ON d.parent_dept_id = dt.dept_id" +
            ") SELECT * FROM dept_tree", nativeQuery = true)
    List<Department> findAllDescendants(@Param("rootDeptId") Integer rootDeptId);

    /**
     * 根据描述信息(remark)模糊查询部门
     * @param keyword 描述关键词
     * @return 部门列表
     */
    @Query("SELECT d FROM Department d WHERE d.remark LIKE %:keyword%")
    List<Department> findByRemarkContaining(@Param("keyword") String keyword);
}