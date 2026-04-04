package com.hpzyy.jx.modules.admin.repository;

import com.hpzyy.jx.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 员工(Employee) 数据访问接口
 * 对应表：employee
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>, JpaSpecificationExecutor<Employee> {

    // ==================== 基于员工编号(employee_number)的查询 ====================

    /**
     * 根据员工编号精确查询员工
     * @param employeeNumber 员工编号
     * @return 员工（Optional包装）
     */
    Optional<Employee> findByEmployeeNumber(String employeeNumber);

    /**
     * 检查指定的员工编号是否已存在
     * @param employeeNumber 员工编号
     * @return 是否存在
     */
    boolean existsByEmployeeNumber(String employeeNumber);

    /**
     * 根据员工编号进行模糊查询
     * @param employeeNumberKeyword 员工编号关键词
     * @return 员工列表
     */
    List<Employee> findByEmployeeNumberContaining(String employeeNumberKeyword);

    // ==================== 基于姓名(name)的查询 ====================

    /**
     * 根据员工姓名进行模糊查询
     * @param name 员工姓名关键词
     * @return 员工列表
     */
    List<Employee> findByNameContaining(String name);

    /**
     * 根据员工编号和姓名组合查询
     * @param employeeNumber 员工编号
     * @param name 员工姓名
     * @return 员工列表
     */
    List<Employee> findByEmployeeNumberAndName(String employeeNumber, String name);

    // ==================== 基于性别(gender)的查询 ====================

    /**
     * 根据性别查询员工
     * @param gender 性别
     * @return 员工列表
     */
    List<Employee> findByGender(String gender);

    // ==================== 基于职称(title)的查询 ====================

    /**
     * 根据职称查询员工
     * @param title 职称
     * @return 员工列表
     */
    List<Employee> findByTitle(String title);

    /**
     * 根据职称进行模糊查询
     * @param titleKeyword 职称关键词
     * @return 员工列表
     */
    List<Employee> findByTitleContaining(String titleKeyword);

    // ==================== 基于岗位类别(position_category)的查询 ====================

    /**
     * 根据岗位类别查询员工
     * @param positionCategory 岗位类别
     * @return 员工列表
     */
    List<Employee> findByPositionCategory(String positionCategory);

    /**
     * 根据岗位类别进行模糊查询
     * @param positionCategoryKeyword 岗位类别关键词
     * @return 员工列表
     */
    List<Employee> findByPositionCategoryContaining(String positionCategoryKeyword);

    // ==================== 基于入职日期(hire_date)的查询 ====================

    /**
     * 查询入职日期在指定日期之后的员工
     * @param afterDate 日期
     * @return 员工列表
     */
    List<Employee> findByHireDateAfter(LocalDate afterDate);

    /**
     * 查询入职日期在指定日期之前的员工
     * @param beforeDate 日期
     * @return 员工列表
     */
    List<Employee> findByHireDateBefore(LocalDate beforeDate);

    /**
     * 查询入职日期在指定时间范围内的员工
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 员工列表
     */
    List<Employee> findByHireDateBetween(LocalDate startDate, LocalDate endDate);

    // ==================== 基于离职状态(termination_time, is_active)的查询 ====================

    /**
     * 查询所有在职员工（termination_time 为 null）
     * @return 在职员工列表
     */
    List<Employee> findByTerminationTimeIsNull();

    /**
     * 查询所有已离职员工（termination_time 不为 null）
     * @return 已离职员工列表
     */
    List<Employee> findByTerminationTimeIsNotNull();

    /**
     * 查询所有在职员工（基于 is_active 字段）
     * @return 在职员工列表
     */
    List<Employee> findByIsActiveTrue();

    /**
     * 查询所有已离职员工（基于 is_active 字段）
     * @return 已离职员工列表
     */
    List<Employee> findByIsActiveFalse();

    /**
     * 查询指定岗位类别的在职员工
     * @param positionCategory 岗位类别
     * @return 员工列表
     */
    List<Employee> findByPositionCategoryAndTerminationTimeIsNull(String positionCategory);

    // ==================== 基于创建和更新时间(created_at, updated_at)的查询 ====================

    /**
     * 查询创建时间晚于指定时间的员工
     * @param afterTime 时间点
     * @return 员工列表
     */
    List<Employee> findByCreatedAtAfter(Instant afterTime);

    /**
     * 查询更新时间早于指定时间的员工
     * @param beforeTime 时间点
     * @return 员工列表
     */
    List<Employee> findByUpdatedAtBefore(Instant beforeTime);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 根据描述信息(remark)模糊查询员工
     * @param keyword 描述关键词
     * @return 员工列表
     */
    @Query("SELECT e FROM Employee e WHERE e.remark LIKE %:keyword%")
    List<Employee> findByRemarkContaining(@Param("keyword") String keyword);

    /**
     * 查询在指定时间段内入职的员工
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 员工列表
     */
    @Query("SELECT e FROM Employee e WHERE e.hireDate BETWEEN :startDate AND :endDate")
    List<Employee> findEmployeesHiredBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    /**
     * 查询指定年份入职的所有员工
     * @param year 年份
     * @return 员工列表
     */
    @Query("SELECT e FROM Employee e WHERE YEAR(e.hireDate) = :year")
    List<Employee> findEmployeesHiredInYear(@Param("year") Integer year);

    /**
     * 根据多个条件组合查询员工（姓名、岗位类别、在职状态）
     * @param nameKeyword 姓名关键词（可为null）
     * @param positionCategory 岗位类别（可为null）
     * @param isActive 在职状态（可为null）
     * @return 员工列表
     */
    @Query("SELECT e FROM Employee e WHERE " +
           "(:nameKeyword IS NULL OR e.name LIKE %:nameKeyword%) AND " +
           "(:positionCategory IS NULL OR e.positionCategory = :positionCategory) AND " +
           "(:isActive IS NULL OR e.isActive = :isActive)")
    List<Employee> findEmployeesByConditions(@Param("nameKeyword") String nameKeyword,
                                             @Param("positionCategory") String positionCategory,
                                             @Param("isActive") Boolean isActive);
}