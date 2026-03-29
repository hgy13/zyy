package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.OperationLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 操作日志(OperationLog) 数据访问接口
 * 对应表：operation_log
 */
@Repository
public interface OperationLogRepository extends JpaRepository<OperationLog, Integer>, JpaSpecificationExecutor<OperationLog> {

    // ==================== 基于用户(user)的查询 ====================

    /**
     * 根据用户ID查询其所有操作日志
     * @param userId 用户ID
     * @return 操作日志列表
     */
    List<OperationLog> findByUser_Id(Integer userId);

    /**
     * 根据用户ID查询，并按操作时间倒序排列
     * 用于查看用户最近的操作记录
     * @param userId 用户ID
     * @return 操作日志列表
     */
    List<OperationLog> findByUser_IdOrderByOperationTimeDesc(Integer userId);

    // ==================== 基于操作模块(operation_module)的查询 ====================

    /**
     * 根据操作模块查询日志
     * @param operationModule 操作模块
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationModule(String operationModule);

    /**
     * 根据操作模块进行模糊查询
     * @param operationModuleKeyword 操作模块关键词
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationModuleContaining(String operationModuleKeyword);

    /**
     * 根据用户和操作模块组合查询
     * @param userId 用户ID
     * @param operationModule 操作模块
     * @return 操作日志列表
     */
    List<OperationLog> findByUser_IdAndOperationModule(Integer userId, String operationModule);

    // ==================== 基于操作类型(operation_type)的查询 ====================

    /**
     * 根据操作类型查询日志
     * @param operationType 操作类型
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationType(String operationType);

    /**
     * 根据操作类型进行模糊查询
     * @param operationTypeKeyword 操作类型关键词
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationTypeContaining(String operationTypeKeyword);

    /**
     * 根据操作模块和操作类型组合查询
     * @param operationModule 操作模块
     * @param operationType 操作类型
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationModuleAndOperationType(String operationModule, String operationType);

    // ==================== 基于操作结果(operation_result)的查询 ====================

    /**
     * 根据操作结果查询日志
     * @param operationResult 操作结果
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationResult(String operationResult);


    /**
     * 查询指定用户操作失败的日志
     * @param userId 用户ID
     * @param operationResult 操作结果（如"失败"）
     * @return 操作日志列表
     */
    List<OperationLog> findByUser_IdAndOperationResult(Integer userId, String operationResult);

    // ==================== 基于IP地址(ip_address)的查询 ====================

    /**
     * 根据IP地址查询日志
     * @param ipAddress IP地址
     * @return 操作日志列表
     */
    List<OperationLog> findByIpAddress(String ipAddress);

    /**
     * 根据IP地址进行模糊查询
     * @param ipAddressKeyword IP地址关键词
     * @return 操作日志列表
     */
    List<OperationLog> findByIpAddressContaining(String ipAddressKeyword);

    // ==================== 基于操作时间(operation_time)的查询 ====================

    /**
     * 查询操作时间晚于指定时间的日志
     * @param afterTime 时间点
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationTimeAfter(Instant afterTime);

    /**
     * 查询操作时间早于指定时间的日志
     * @param beforeTime 时间点
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationTimeBefore(Instant beforeTime);

    /**
     * 查询操作时间在指定时间范围内的日志
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 操作日志列表
     */
    List<OperationLog> findByOperationTimeBetween(Instant startTime, Instant endTime);

    // ==================== 基于错误信息(error_message)的查询 ====================

    /**
     * 查询包含错误信息的日志（error_message不为空）
     * @return 操作日志列表
     */
    List<OperationLog> findByErrorMessageIsNotNull();

    /**
     * 根据错误信息进行模糊查询
     * @param errorMessageKeyword 错误信息关键词
     * @return 操作日志列表
     */
    List<OperationLog> findByErrorMessageContaining(String errorMessageKeyword);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 统计指定用户在指定时间段内的操作次数
     * @param userId 用户ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 操作次数
     */
    @Query("SELECT COUNT(ol) FROM OperationLog ol WHERE ol.user.id = :userId AND ol.operationTime BETWEEN :startTime AND :endTime")
    Long countOperationsByUserAndPeriod(@Param("userId") Integer userId, @Param("startTime") Instant startTime, @Param("endTime") Instant endTime);

    /**
     * 统计各操作模块的操作次数
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 包含操作模块和操作次数的列表
     */
    @Query("SELECT ol.operationModule, COUNT(ol) FROM OperationLog ol WHERE ol.operationTime BETWEEN :startTime AND :endTime GROUP BY ol.operationModule")
    List<Object[]> countOperationsByModule(@Param("startTime") Instant startTime, @Param("endTime") Instant endTime);

    /**
     * 查询指定时间段内，操作最频繁的前N个用户
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @param limit 返回记录数
     * @return 包含用户ID和操作次数的列表
     */
    @Query("SELECT ol.user.id, COUNT(ol) FROM OperationLog ol WHERE ol.operationTime BETWEEN :startTime AND :endTime GROUP BY ol.user.id ORDER BY COUNT(ol) DESC")
    List<Object[]> findTopActiveUsers(@Param("startTime") Instant startTime, @Param("endTime") Instant endTime, @Param("limit") int limit);

    /**
     * 根据操作描述(operation_description)模糊查询日志
     * @param keyword 描述关键词
     * @return 操作日志列表
     */
    @Query("SELECT ol FROM OperationLog ol WHERE ol.operationDescription LIKE %:keyword%")
    List<OperationLog> findByOperationDescriptionContaining(@Param("keyword") String keyword);
}