package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.TodoTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 待办任务(TodoTask) 数据访问接口
 * 对应表：todo_task
 */
@Repository
public interface TodoTaskRepository extends JpaRepository<TodoTask, Integer>, JpaSpecificationExecutor<TodoTask> {

    // ==================== 基于业务标识(business_type, business_id)的查询 ====================

    /**
     * 根据业务类型和业务ID查询待办任务
     * @param businessType 业务类型
     * @param businessId 业务ID
     * @return 待办任务列表
     */
    List<TodoTask> findByBusinessTypeAndBusinessId(String businessType, Integer businessId);

    /**
     * 根据业务类型查询所有待办任务
     * @param businessType 业务类型
     * @return 待办任务列表
     */
    List<TodoTask> findByBusinessType(String businessType);

    /**
     * 根据业务类型进行模糊查询
     * @param businessTypeKeyword 业务类型关键词
     * @return 待办任务列表
     */
    List<TodoTask> findByBusinessTypeContaining(String businessTypeKeyword);

    // ==================== 基于审批级别(level)的查询 ====================

    /**
     * 根据审批级别ID查询所有待办任务
     * @param levelId 审批级别ID
     * @return 待办任务列表
     */
    List<TodoTask> findByLevel_Id(Integer levelId);

    /**
     * 根据业务类型、业务ID和审批级别ID组合查询
     * @param businessType 业务类型
     * @param businessId 业务ID
     * @param levelId 审批级别ID
     * @return 待办任务列表
     */
    List<TodoTask> findByBusinessTypeAndBusinessIdAndLevel_Id(String businessType, Integer businessId, Integer levelId);

    // ==================== 基于处理人(handler)的查询 ====================

    /**
     * 根据处理人用户ID查询其所有待办任务
     * @param handlerId 处理人用户ID
     * @return 待办任务列表
     */
    List<TodoTask> findByHandler_Id(Integer handlerId);

    /**
     * 根据处理人用户ID查询，按创建时间倒序排列
     * 用于查看用户最近的待办任务
     * @param handlerId 处理人用户ID
     * @return 待办任务列表
     */
    List<TodoTask> findByHandler_IdOrderByCreatedAtDesc(Integer handlerId);

    /**
     * 查询指定处理人、指定业务类型的待办任务
     * @param handlerId 处理人用户ID
     * @param businessType 业务类型
     * @return 待办任务列表
     */
    List<TodoTask> findByHandler_IdAndBusinessType(Integer handlerId, String businessType);

    // ==================== 基于处理状态(processing_status)的查询 ====================

    /**
     * 根据处理状态查询待办任务
     * @param processingStatus 处理状态
     * @return 待办任务列表
     */
    List<TodoTask> findByProcessingStatus(String processingStatus);

    /**
     * 查询状态在给定列表中的所有待办任务
     * @param statusList 状态列表
     * @return 待办任务列表
     */
    List<TodoTask> findByProcessingStatusIn(List<String> statusList);

    /**
     * 查询指定处理人特定状态的待办任务
     * @param handlerId 处理人用户ID
     * @param processingStatus 处理状态
     * @return 待办任务列表
     */
    List<TodoTask> findByHandler_IdAndProcessingStatus(Integer handlerId, String processingStatus);




    // ==================== 基于紧急程度(urgency_level)的查询 ====================

    /**
     * 根据紧急程度查询待办任务
     * @param urgencyLevel 紧急程度
     * @return 待办任务列表
     */
    List<TodoTask> findByUrgencyLevel(String urgencyLevel);

    /**
     * 查询指定处理人特定紧急程度的待办任务
     * @param handlerId 处理人用户ID
     * @param urgencyLevel 紧急程度
     * @return 待办任务列表
     */
    List<TodoTask> findByHandler_IdAndUrgencyLevel(Integer handlerId, String urgencyLevel);

    // ==================== 基于时间的查询 ====================

    /**
     * 查询创建时间晚于指定时间的待办任务
     * @param afterTime 时间点
     * @return 待办任务列表
     */
    List<TodoTask> findByCreatedAtAfter(Instant afterTime);

    /**
     * 查询处理时间早于指定时间的待办任务
     * @param beforeTime 时间点
     * @return 待办任务列表
     */
    List<TodoTask> findByProcessingTimeBefore(Instant beforeTime);

    /**
     * 查询创建时间在指定时间范围内的待办任务
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 待办任务列表
     */
    List<TodoTask> findByCreatedAtBetween(Instant startTime, Instant endTime);

    // ==================== 基于截止时间(due_time)的查询 ====================

    /**
     * 查询截止时间早于指定时间的待办任务（即将到期或已过期）
     * @param beforeTime 时间点
     * @return 待办任务列表
     */
    List<TodoTask> findByDueTimeBefore(Instant beforeTime);

    /**
     * 查询截止时间在指定时间范围内的待办任务
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 待办任务列表
     */
    List<TodoTask> findByDueTimeBetween(Instant startTime, Instant endTime);

    // ==================== 基于提醒次数(reminder_count)的查询 ====================

    /**
     * 查询提醒次数大于等于指定值的待办任务
     * @param minCount 最小提醒次数
     * @return 待办任务列表
     */
    List<TodoTask> findByReminderCountGreaterThanEqual(Integer minCount);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定处理人所有“未处理”的待办任务，按紧急程度和创建时间排序
     * 用于生成用户的待办任务列表
     * @param handlerId 处理人用户ID
     * @return 待办任务列表
     */
    @Query("SELECT tt FROM TodoTask tt WHERE tt.handler.id = :handlerId AND tt.processingStatus = '未处理' ORDER BY tt.urgencyLevel DESC, tt.createdAt ASC")
    List<TodoTask> findPendingTasksByHandler(@Param("handlerId") Integer handlerId);

    /**
     * 查询即将到期（例如：24小时内）且未处理的待办任务
     * 用于发送到期提醒
     * @param currentTime 当前时间
     * @param dueSoonTime 即将到期的时间点（如当前时间+24小时）
     * @return 待办任务列表
     */
    @Query("SELECT tt FROM TodoTask tt WHERE tt.processingStatus = '未处理' AND tt.dueTime IS NOT NULL AND tt.dueTime BETWEEN :currentTime AND :dueSoonTime")
    List<TodoTask> findDueSoonTasks(@Param("currentTime") Instant currentTime, @Param("dueSoonTime") Instant dueSoonTime);

    /**
     * 查询已超时（截止时间已过）且未处理的待办任务
     * @param currentTime 当前时间
     * @return 待办任务列表
     */
    @Query("SELECT tt FROM TodoTask tt WHERE tt.processingStatus = '未处理' AND tt.dueTime IS NOT NULL AND tt.dueTime < :currentTime")
    List<TodoTask> findOverdueTasks(@Param("currentTime") Instant currentTime);

    /**
     * 统计指定处理人各状态的待办任务数量
     * @param handlerId 处理人用户ID
     * @return 包含处理状态和数量的列表
     */
    @Query("SELECT tt.processingStatus, COUNT(tt) FROM TodoTask tt WHERE tt.handler.id = :handlerId GROUP BY tt.processingStatus")
    List<Object[]> countTasksByStatusForHandler(@Param("handlerId") Integer handlerId);

    /**
     * 根据任务标题(task_title)模糊查询待办任务
     * @param keyword 标题关键词
     * @return 待办任务列表
     */
    @Query("SELECT tt FROM TodoTask tt WHERE tt.taskTitle LIKE %:keyword%")
    List<TodoTask> findByTaskTitleContaining(@Param("keyword") String keyword);

    /**
     * 根据任务内容(task_content)模糊查询待办任务
     * @param keyword 内容关键词
     * @return 待办任务列表
     */
    @Query("SELECT tt FROM TodoTask tt WHERE tt.taskContent LIKE %:keyword%")
    List<TodoTask> findByTaskContentContaining(@Param("keyword") String keyword);
}