package com.hpzyy.jx.modules.allocation.repository;

import com.hpzyy.jx.entity.PerformanceAllocationApproval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 绩效分配审批(PerformanceAllocationApproval) 数据访问接口
 * 对应表：performance_allocation_approval
 */
@Repository
public interface PerformanceAllocationApprovalRepository extends JpaRepository<PerformanceAllocationApproval, Integer>, JpaSpecificationExecutor<PerformanceAllocationApproval> {

    // ==================== 基于个人绩效分配(allocation)的查询 ====================

    /**
     * 根据个人绩效分配ID查询审批记录
     * @param allocationId 个人绩效分配ID
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByAllocation_Id(Integer allocationId);

    /**
     * 根据个人绩效分配ID查询，并按提交时间倒序排列
     * @param allocationId 个人绩效分配ID
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByAllocation_IdOrderBySubmitTimeDesc(Integer allocationId);

    // ==================== 基于审批流程(process)的查询 ====================

    /**
     * 根据审批流程ID查询所有审批记录
     * @param processId 审批流程ID
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByProcess_Id(Integer processId);

    // ==================== 基于提交人(submitter)的查询 ====================

    /**
     * 根据提交人用户ID查询其提交的所有审批记录
     * @param submitterId 提交人用户ID
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findBySubmitter_Id(Integer submitterId);

    /**
     * 根据提交人用户ID查询，并按提交时间倒序排列
     * @param submitterId 提交人用户ID
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findBySubmitter_IdOrderBySubmitTimeDesc(Integer submitterId);

    // ==================== 基于最终审批人(final_approver)的查询 ====================

    /**
     * 根据最终审批人用户ID查询其审批的所有记录
     * @param finalApproverId 最终审批人用户ID
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByFinalApprover_Id(Integer finalApproverId);

    // ==================== 基于审批状态(approval_status)的查询 ====================

    /**
     * 根据审批状态查询记录
     * @param approvalStatus 审批状态
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByApprovalStatus(String approvalStatus);

    /**
     * 查询状态在给定列表中的所有审批记录
     * @param statusList 状态列表
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByApprovalStatusIn(List<String> statusList);

    /**
     * 查询指定提交人特定状态的审批记录
     * @param submitterId 提交人用户ID
     * @param approvalStatus 审批状态
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findBySubmitter_IdAndApprovalStatus(Integer submitterId, String approvalStatus);

    /**
     * 查询指定个人绩效分配特定状态的审批记录
     * @param allocationId 个人绩效分配ID
     * @param approvalStatus 审批状态
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByAllocation_IdAndApprovalStatus(Integer allocationId, String approvalStatus);

    // ==================== 基于当前审批级别(current_level)的查询 ====================

    /**
     * 查询当前审批级别等于指定值的记录
     * @param currentLevel 当前审批级别
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByCurrentLevel(Integer currentLevel);

    /**
     * 查询当前审批级别大于等于指定值的记录
     * @param minLevel 最小审批级别
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByCurrentLevelGreaterThanEqual(Integer minLevel);

    /**
     * 查询当前审批级别小于等于指定值的记录
     * @param maxLevel 最大审批级别
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByCurrentLevelLessThanEqual(Integer maxLevel);

    // ==================== 基于时间的查询 ====================

    /**
     * 查询提交时间晚于指定时间的记录
     * @param afterTime 时间点
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findBySubmitTimeAfter(Instant afterTime);

    /**
     * 查询提交时间早于指定时间的记录
     * @param beforeTime 时间点
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findBySubmitTimeBefore(Instant beforeTime);

    /**
     * 查询提交时间在指定时间范围内的记录
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findBySubmitTimeBetween(Instant startTime, Instant endTime);

    /**
     * 查询最终审批时间晚于指定时间的记录
     * @param afterTime 时间点
     * @return 审批记录列表
     */
    List<PerformanceAllocationApproval> findByFinalApprovalTimeAfter(Instant afterTime);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 查询指定审批流程中，当前待审批的记录（状态为"待审核"）
     * @param processId 审批流程ID
     * @return 审批记录列表
     */
    @Query("SELECT paa FROM PerformanceAllocationApproval paa WHERE paa.process.id = :processId AND paa.approvalStatus = '待审核'")
    List<PerformanceAllocationApproval> findPendingApprovalsByProcess(@Param("processId") Integer processId);

    /**
     * 查询指定提交人待处理的审批记录（状态为"待审核"）
     * @param submitterId 提交人用户ID
     * @return 审批记录列表
     */
    @Query("SELECT paa FROM PerformanceAllocationApproval paa WHERE paa.submitter.id = :submitterId AND paa.approvalStatus = '待审核'")
    List<PerformanceAllocationApproval> findPendingApprovalsBySubmitter(@Param("submitterId") Integer submitterId);

    /**
     * 查询指定个人绩效分配的最新审批记录（按提交时间倒序第一条）
     * @param allocationId 个人绩效分配ID
     * @return 审批记录（Optional包装）
     */
    @Query("SELECT paa FROM PerformanceAllocationApproval paa WHERE paa.allocation.id = :allocationId ORDER BY paa.submitTime DESC")
    Optional<PerformanceAllocationApproval> findLatestByAllocation(@Param("allocationId") Integer allocationId);

    /**
     * 统计指定时间段内各审批状态的数量
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 包含审批状态和数量的列表
     */
    @Query("SELECT paa.approvalStatus, COUNT(paa) FROM PerformanceAllocationApproval paa WHERE paa.submitTime BETWEEN :startTime AND :endTime GROUP BY paa.approvalStatus")
    List<Object[]> countApprovalsByStatus(@Param("startTime") Instant startTime, @Param("endTime") Instant endTime);

    /**
     * 根据审批意见(approval_comment)模糊查询记录
     * @param keyword 审批意见关键词
     * @return 审批记录列表
     */
    @Query("SELECT paa FROM PerformanceAllocationApproval paa WHERE paa.approvalComment LIKE %:keyword%")
    List<PerformanceAllocationApproval> findByApprovalCommentContaining(@Param("keyword") String keyword);
}