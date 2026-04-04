package com.hpzyy.jx.modules.allocation.repository;

import com.hpzyy.jx.entity.ApprovalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * 审批记录(ApprovalRecord) 数据访问接口
 * 对应表：approval_record
 * 记录每次审批操作的具体信息，包括审批人、结果、意见等。
 */
@Repository
public interface ApprovalRecordRepository extends JpaRepository<ApprovalRecord, Integer>, JpaSpecificationExecutor<ApprovalRecord> {

    // ==================== 基于关联审批(approval)的查询 ====================

    /**
     * 根据审批ID查询所有审批记录
     * @param approvalId 绩效分配审批ID
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApproval_Id(Integer approvalId);

    /**
     * 根据审批ID查询，并按审批级别顺序(level_sequence)升序排列
     * 用于查看审批的完整时间线
     * @param approvalId 绩效分配审批ID
     * @return 按顺序排列的审批记录列表
     */
    List<ApprovalRecord> findByApproval_IdOrderByLevelSequenceAsc(Integer approvalId);

    // ==================== 基于审批级别(level)的查询 ====================

    /**
     * 根据审批级别定义ID查询所有相关的审批记录
     * @param levelId 审批级别定义ID
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByLevel_Id(Integer levelId);

    /**
     * 查询指定审批在特定级别的审批记录
     * @param approvalId 审批ID
     * @param levelId 审批级别定义ID
     * @return 审批记录（Optional包装，一个审批在一个级别通常只对应一条记录）
     */
    Optional<ApprovalRecord> findByApproval_IdAndLevel_Id(Integer approvalId, Integer levelId);

    // ==================== 基于审批人(approver)和角色(approver_role)的查询 ====================

    /**
     * 根据审批人用户ID查询其所有的审批记录
     * @param approverId 审批人用户ID
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApprover_Id(Integer approverId);

    /**
     * 根据审批角色ID查询所有相关的审批记录
     * @param roleId 审批角色ID
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApproverRole_Id(Integer roleId);

    /**
     * 查询指定审批人处理过的、特定审批结果的记录
     * @param approverId 审批人用户ID
     * @param approvalResult 审批结果（如：通过、驳回、退回）
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApprover_IdAndApprovalResult(Integer approverId, String approvalResult);

    // ==================== 基于审批结果(approval_result)的查询 ====================

    /**
     * 根据审批结果查询记录
     * @param approvalResult 审批结果
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApprovalResult(String approvalResult);

    /**
     * 查询指定审批的最终审批结果记录（通常是级别顺序最大的那条）
     * @param approvalId 审批ID
     * @return 审批记录（Optional包装）
     */
    Optional<ApprovalRecord> findFirstByApproval_IdOrderByLevelSequenceDesc(Integer approvalId);

    // ==================== 基于审批时间(approval_time)的查询 ====================

    /**
     * 查询审批时间晚于指定时间的记录
     * @param afterTime 时间点
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApprovalTimeAfter(Instant afterTime);

    /**
     * 查询审批时间早于指定时间的记录
     * @param beforeTime 时间点
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApprovalTimeBefore(Instant beforeTime);

    /**
     * 查询审批时间在指定时间范围内的记录
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApprovalTimeBetween(Instant startTime, Instant endTime);

    // ==================== 基于处理时长(processing_duration)的查询 ====================

    /**
     * 查询处理时长大于等于指定值的记录
     * @param minDuration 最小处理时长（单位可能为秒或分钟，根据业务定）
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByProcessingDurationGreaterThanEqual(Integer minDuration);

    /**
     * 查询处理时长小于等于指定值的记录
     * @param maxDuration 最大处理时长
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByProcessingDurationLessThanEqual(Integer maxDuration);

    // ==================== 基于级别顺序(level_sequence)的查询 ====================

    /**
     * 查询指定审批中，级别顺序大于某值的审批记录
     * @param approvalId 审批ID
     * @param minSequence 最小顺序值
     * @return 审批记录列表
     */
    List<ApprovalRecord> findByApproval_IdAndLevelSequenceGreaterThan(Integer approvalId, Integer minSequence);

    // ==================== 复杂业务查询（使用 JPQL） ====================

    /**
     * 统计指定审批人的平均审批处理时长
     * @param approverId 审批人用户ID
     * @return 平均处理时长
     */
    @Query("SELECT AVG(ar.processingDuration) FROM ApprovalRecord ar WHERE ar.approver.id = :approverId AND ar.processingDuration IS NOT NULL")
    Double findAverageProcessingDurationByApprover(@Param("approverId") Integer approverId);

    /**
     * 查询指定审批的审批时间线（包含审批人、结果、时间的完整轨迹）
     * @param approvalId 审批ID
     * @return 包含审批人、结果、时间等信息的列表
     */
    @Query("SELECT ar.levelSequence, ar.approver.name, ar.approvalResult, ar.approvalTime, ar.approvalComment FROM ApprovalRecord ar WHERE ar.approval.id = :approvalId ORDER BY ar.levelSequence ASC")
    List<Object[]> findApprovalTimelineByApprovalId(@Param("approvalId") Integer approvalId);

    /**
     * 查询在指定时间段内，各审批结果的统计数量
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 包含审批结果和数量的列表
     */
    @Query("SELECT ar.approvalResult, COUNT(ar) FROM ApprovalRecord ar WHERE ar.approvalTime BETWEEN :startTime AND :endTime GROUP BY ar.approvalResult")
    List<Object[]> countApprovalResultsByPeriod(@Param("startTime") Instant startTime, @Param("endTime") Instant endTime);

    /**
     * 根据审批意见(approval_comment)模糊查询记录
     * @param keyword 意见关键词
     * @return 审批记录列表
     */
    @Query("SELECT ar FROM ApprovalRecord ar WHERE ar.approvalComment LIKE %:keyword%")
    List<ApprovalRecord> findByApprovalCommentContaining(@Param("keyword") String keyword);
}