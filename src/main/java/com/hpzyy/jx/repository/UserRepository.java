package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 用户(User) 数据访问接口
 * 对应表：user
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {

    // ==================== 基于用户名(username)的查询 ====================

    /**
     * 根据用户名精确查询用户
     * @param username 用户名
     * @return 用户（Optional包装）
     */
    Optional<User> findByUsername(String username);

    /**
     * 检查指定的用户名是否已存在
     * @param username 用户名
     * @return 是否存在
     */
    boolean existsByUsername(String username);

    /**
     * 根据用户名进行模糊查询
     * @param usernameKeyword 用户名关键词
     * @return 用户列表
     */
    List<User> findByUsernameContaining(String usernameKeyword);

    // ==================== 基于员工(employee)的查询 ====================

    /**
     * 根据员工ID查询关联的用户
     * @param employeeId 员工ID
     * @return 用户（Optional包装）
     */
    Optional<User> findByEmployee_Id(Integer employeeId);

    /**
     * 检查指定的员工ID是否已关联用户
     * @param employeeId 员工ID
     * @return 是否存在关联
     */
    boolean existsByEmployee_Id(Integer employeeId);

    // ==================== 基于角色(role)的查询 ====================

    /**
     * 根据角色ID查询所有用户
     * @param roleId 角色ID
     * @return 用户列表
     */
    List<User> findByRole_Id(Integer roleId);

    /**
     * 根据角色ID查询，并按用户名排序
     * @param roleId 角色ID
     * @return 用户列表
     */
    List<User> findByRole_IdOrderByUsernameAsc(Integer roleId);

    // ==================== 基于锁定状态(is_locked)的查询 ====================

    /**
     * 查询所有被锁定的用户
     * @return 锁定用户列表
     */
    List<User> findByIsLockedTrue();

    /**
     * 查询所有未被锁定的用户
     * @return 未锁定用户列表
     */
    List<User> findByIsLockedFalse();

    /**
     * 查询指定角色中未被锁定的用户
     * @param roleId 角色ID
     * @return 用户列表
     */
    List<User> findByRole_IdAndIsLockedFalse(Integer roleId);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的用户（end_time为null）
     * @return 当前有效的用户列表
     */
    List<User> findByEndTimeIsNull();

    /**
     * 查询当前有效且未被锁定的用户
     * @return 用户列表
     */
    List<User> findByEndTimeIsNullAndIsLockedFalse();

    /**
     * 查询指定角色当前有效的用户
     * @param roleId 角色ID
     * @return 用户列表
     */
    List<User> findByRole_IdAndEndTimeIsNull(Integer roleId);

    /**
     * 查询指定角色、当前有效且未被锁定的用户
     * @param roleId 角色ID
     * @return 用户列表
     */
    List<User> findByRole_IdAndEndTimeIsNullAndIsLockedFalse(Integer roleId);

    // ==================== 基于时间的查询 ====================

    /**
     * 查询最后登录时间晚于指定时间的用户
     * @param afterTime 时间点
     * @return 用户列表
     */
    List<User> findByLastLoginTimeAfter(Instant afterTime);

    /**
     * 查询最后登录时间早于指定时间的用户
     * @param beforeTime 时间点
     * @return 用户列表
     */
    List<User> findByLastLoginTimeBefore(Instant beforeTime);

    /**
     * 查询最后登录时间在指定时间范围内的用户
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 用户列表
     */
    List<User> findByLastLoginTimeBetween(Instant startTime, Instant endTime);

    /**
     * 查询创建时间晚于指定时间的用户
     * @param afterTime 时间点
     * @return 用户列表
     */
    List<User> findByCreatedAtAfter(Instant afterTime);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 根据用户名和密码哈希查询用户
     * 用于用户登录验证
     * @param username 用户名
     * @param passwordHash 密码哈希
     * @return 用户（Optional包装）
     */
    @Query("SELECT u FROM User u WHERE u.username = :username AND u.passwordHash = :passwordHash")
    Optional<User> findByUsernameAndPassword(@Param("username") String username, @Param("passwordHash") String passwordHash);

    /**
     * 统计指定角色的用户数量
     * @param roleId 角色ID
     * @return 用户数量
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.role.id = :roleId AND u.endTime IS NULL")
    Long countActiveUsersByRole(@Param("roleId") Integer roleId);

    /**
     * 查询长时间未登录的用户（例如：最后登录时间早于指定时间）
     * 用于用户活跃度分析
     * @param cutoffTime 截止时间
     * @return 用户列表
     */
    @Query("SELECT u FROM User u WHERE u.lastLoginTime < :cutoffTime AND u.endTime IS NULL AND u.isLocked = false")
    List<User> findInactiveUsers(@Param("cutoffTime") Instant cutoffTime);

    /**
     * 根据锁定原因(lock_reason)模糊查询用户
     * @param keyword 锁定原因关键词
     * @return 用户列表
     */
    @Query("SELECT u FROM User u WHERE u.lockReason LIKE %:keyword%")
    List<User> findByLockReasonContaining(@Param("keyword") String keyword);
}