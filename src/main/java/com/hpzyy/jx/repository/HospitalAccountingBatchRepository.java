package com.hpzyy.jx.repository;

import com.hpzyy.jx.entity.HospitalAccountingBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 医院核算批次(HospitalAccountingBatch) 数据访问接口
 * 对应表：hospital_accounting_batch
 */
@Repository
public interface HospitalAccountingBatchRepository extends JpaRepository<HospitalAccountingBatch, Integer>, JpaSpecificationExecutor<HospitalAccountingBatch> {

    // ==================== 基于考核周期的查询 ====================

    /**
     * 根据考核年份和月份查询批次
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAssessmentYearAndAssessmentMonth(Integer assessmentYear, Integer assessmentMonth);

    /**
     * 根据考核年份查询所有批次
     * @param assessmentYear 考核年份
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAssessmentYear(Integer assessmentYear);

    // ==================== 基于核算类型(accounting_type)的查询 ====================

    /**
     * 根据核算类型查询批次
     * @param accountingType 核算类型
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAccountingType(String accountingType);

    /**
     * 根据核算类型进行模糊查询
     * @param accountingTypeKeyword 核算类型关键词
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAccountingTypeContaining(String accountingTypeKeyword);

    /**
     * 根据考核周期和核算类型组合查询
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @param accountingType 核算类型
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAssessmentYearAndAssessmentMonthAndAccountingType(Integer assessmentYear, Integer assessmentMonth, String accountingType);

    // ==================== 基于触发用户(trigger_user)的查询 ====================

    /**
     * 根据触发用户ID查询其触发的所有批次
     * @param triggerUserId 触发用户ID
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByTriggerUser_Id(Integer triggerUserId);

    // ==================== 基于流程定义(process_def)的查询 ====================

    /**
     * 根据流程定义ID查询所有关联的批次
     * @param processDefId 流程定义ID
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByProcessDef_Id(Integer processDefId);

    /**
     * 查询没有关联流程定义的批次
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByProcessDefIsNull();

    // ==================== 基于核算状态(accounting_status)的查询 ====================

    /**
     * 根据核算状态查询批次
     * @param accountingStatus 核算状态
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAccountingStatus(String accountingStatus);

    /**
     * 查询状态在给定列表中的所有批次
     * @param statusList 状态列表
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAccountingStatusIn(List<String> statusList);

    /**
     * 查询指定考核周期特定核算状态的批次
     * @param assessmentYear 考核年份
     * @param assessmentMonth 考核月份
     * @param accountingStatus 核算状态
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAssessmentYearAndAssessmentMonthAndAccountingStatus(Integer assessmentYear, Integer assessmentMonth, String accountingStatus);

    // ==================== 基于任务状态(task_status)的查询 ====================

    /**
     * 根据任务状态查询批次
     * @param taskStatus 任务状态
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByTaskStatus(String taskStatus);

    /**
     * 查询指定核算状态和任务状态的批次
     * @param accountingStatus 核算状态
     * @param taskStatus 任务状态
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByAccountingStatusAndTaskStatus(String accountingStatus, String taskStatus);

    // ==================== 基于有效期（end_time）的查询 ====================

    /**
     * 查询所有当前有效的批次（end_time为null）
     * @return 当前有效的批次列表
     */
    List<HospitalAccountingBatch> findByEndTimeIsNull();

    /**
     * 查询指定核算类型当前有效的批次
     * @param accountingType 核算类型
     * @return 当前有效的批次列表
     */
    List<HospitalAccountingBatch> findByAccountingTypeAndEndTimeIsNull(String accountingType);

    // ==================== 基于时间范围的查询 ====================

    /**
     * 查询开始时间晚于指定时间的批次
     * @param afterTime 时间点
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByStartTimeAfter(Instant afterTime);

    /**
     * 查询结束时间早于指定时间的批次
     * @param beforeTime 时间点
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByEndTimeBefore(Instant beforeTime);

    /**
     * 查询执行时间在指定时间范围内的批次
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 批次列表
     */
    List<HospitalAccountingBatch> findByStartTimeBetween(Instant startTime, Instant endTime);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定考核周期内，状态为"已完成"的批次
     * @param year 考核年份
     * @param month 考核月份
     * @return 批次列表
     */
    @Query("SELECT hab FROM HospitalAccountingBatch hab WHERE hab.assessmentYear = :year AND hab.assessmentMonth = :month AND hab.accountingStatus = '已完成'")
    List<HospitalAccountingBatch> findCompletedBatchesByPeriod(@Param("year") Integer year, @Param("month") Integer month);

    /**
     * 查找当前正在进行的批次（核算状态为"进行中"或任务状态为"进行中"）
     * @return 进行中的批次列表
     */
    @Query("SELECT hab FROM HospitalAccountingBatch hab WHERE hab.accountingStatus = '进行中' OR hab.taskStatus = '进行中'")
    List<HospitalAccountingBatch> findRunningBatches();

    /**
     * 查询指定年份的所有批次，按月份和开始时间排序
     * @param assessmentYear 考核年份
     * @return 批次列表
     */
    @Query("SELECT hab FROM HospitalAccountingBatch hab WHERE hab.assessmentYear = :year ORDER BY hab.assessmentMonth ASC, hab.startTime DESC")
    List<HospitalAccountingBatch> findByYearOrderByMonthAndStartTime(@Param("year") Integer assessmentYear);

    /**
     * 统计指定考核周期的批次数量
     * @param year 考核年份
     * @param month 考核月份
     * @return 批次数量
     */
    @Query("SELECT COUNT(hab) FROM HospitalAccountingBatch hab WHERE hab.assessmentYear = :year AND hab.assessmentMonth = :month")
    Long countByAssessmentYearAndAssessmentMonth(@Param("year") Integer year, @Param("month") Integer month);
}