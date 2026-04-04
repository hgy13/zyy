package com.hpzyy.jx.modules.allocation.service;

//import com.hpzyy.jx.dto.allocation.*;
import com.hpzyy.jx.modules.dto.command.AllocationReportDTO;
import com.hpzyy.jx.modules.dto.command.AllocationValidationResult;
import com.hpzyy.jx.modules.dto.command.BatchAllocationCommand;
import com.hpzyy.jx.modules.dto.command.IndividualAllocationDetailVO;
//import com.hpzyy.jx.dto.common.PageParam;
//import com.hpzyy.jx.dto.common.PageResult;
import com.hpzyy.jx.modules.dto.query.AllocationApprovalQuery;
import com.hpzyy.jx.modules.dto.query.ApprovalRecordQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.query.PageResult;
//import com.hpzyy.jx.dto.response.IndividualAllocationDetailVO;
import com.hpzyy.jx.entity.IndividualPerformanceAllocation;
import com.hpzyy.jx.enums.AllocationStatus;
//import com.hpzyy.jx.enums.ApprovalStatus;
import com.hpzyy.jx.modules.dto.response.*;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 绩效分配服务接口
 * 负责科室二次分配、分配结果管理、绩效池查询等核心业务
 */
public interface PerformanceAllocationService {

    // ================== 绩效分配核心操作 ==================

    /**
     * 提交组内绩效分配方案
     * 1. 校验分配总额不超过科室绩效池
     * 2. 计算并预提负责人额度
     * 3. 调用存储过程 usp_submit_allocation_for_approval
     * 4. 创建审核流程实例
     *
     * @param command 分配提交命令
     * @return 分配提交结果
     */
    @Transactional(rollbackFor = Exception.class)
    AllocationSubmitResultDTO submitGroupAllocation(SystemRoleDTO.GroupAllocationSubmitCommand command);

    /**
     * 批量分配绩效到员工
     * 支持一次性分配多个员工的绩效金额
     *
     * @param command 批量分配命令
     * @return 分配批次ID
     */
    @Transactional(rollbackFor = Exception.class)
    String batchAllocatePerformance(BatchAllocationCommand command);

    /**
     * 调整个人绩效分配金额
     * 支持对已分配的绩效进行调整
     *
     * @param allocationId 分配记录ID
     * @param newAmount 新金额
     * @param reason 调整原因
     */
    @Transactional(rollbackFor = Exception.class)
    void adjustAllocationAmount(Integer allocationId, BigDecimal newAmount, String reason);

    // ================== 分配查询与统计 ==================

    /**
     * 查询科室绩效池详情
     * 展示池金额、已分配额、剩余可分配额、负责人预提额
     *
     * @param accountingDeptResultId 核算科室结果ID
     * @param allocatorRole 分配者角色
     * @return 科室分配池信息
     */
    DeptAllocationPoolDTO getAllocationPoolInfo(Integer accountingDeptResultId, String allocatorRole);

    /**
     * 获取科室负责人为本周期准备的分配草稿
     *
     * @param deptResultId 科室结果ID
     * @param allocatorRole 分配者角色
     * @return 分配草稿
     */
    AllocationDraftDTO getAllocationDraft(Integer deptResultId, String allocatorRole);

    /**
     * 查询科室分配明细
     * 基于 v_doctor_group_allocation_detail 或 v_nurse_group_allocation_detail 视图
     *
     * @param accountingDeptId 核算科室ID
     * @param year 年度
     * @param month 月份
     * @param employeeRole 员工角色（DOCTOR/NURSE）
     * @return 分配明细列表
     */
    List<IndividualAllocationDetailVO> getDeptAllocationDetails(
            Integer accountingDeptId,
            Integer year,
            Integer month,
            String employeeRole
    );

    /**
     * 查询个人绩效分配历史
     *
     * @param employeeId 员工ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 个人分配历史
     */
    List<IndividualPerformanceAllocation> getEmployeeAllocationHistory(
            Integer employeeId,
            LocalDate startDate,
            LocalDate endDate
    );

    /**
     * 统计科室分配汇总
     * 包括：总分配金额、平均分配金额、最高/最低分配金额
     *
     * @param accountingDeptId 核算科室ID
     * @param year 年度
     * @param month 月份
     * @return 分配汇总统计
     */
    AllocationSummaryDTO getDeptAllocationSummary(Integer accountingDeptId, Integer year, Integer month);

    // ================== 分配状态管理 ==================

    /**
     * 撤回已提交的分配
     * 仅支持状态为"待审核"的分配
     *
     * @param allocationId 分配ID
     * @param reason 撤回原因
     */
    @Transactional(rollbackFor = Exception.class)
    void withdrawAllocation(Integer allocationId, String reason);

    /**
     * 重新提交分配审核
     * 用于被驳回后的重新提交
     *
     * @param allocationId 分配ID
     * @param reason 重新提交原因
     */
    @Transactional(rollbackFor = Exception.class)
    void resubmitAllocation(Integer allocationId, String reason);

    /**
     * 批量更新分配状态
     *
     * @param allocationIds 分配ID列表
     * @param newStatus 新状态
     * @param remark 备注
     */
    @Transactional(rollbackFor = Exception.class)
    void batchUpdateAllocationStatus(List<Integer> allocationIds, AllocationStatus newStatus, String remark);

    // ================== 分配审核查询 ==================

    /**
     * 查询待审核的分配列表
     * 基于 v_pending_approval_allocations 视图
     *
     * @param query 查询条件
     * @param pageParam 分页参数
     * @return 待审核分配列表
     */
    PageResult<PendingApprovalAllocationDTO> getPendingApprovalAllocations(
            AllocationApprovalQuery query,
            PageParam pageParam
    );

    /**
     * 查询已完成的审核记录
     *
     * @param query 查询条件
     * @param pageParam 分页参数
     * @return 审核记录列表
     */
    PageResult<ApprovalRecordDTO> getApprovalRecords(ApprovalRecordQuery query, PageParam pageParam);

    // ================== 负责人额度计算 ==================

    /**
     * 计算负责人绩效额度
     * 调用函数 fn_calc_leader_quota
     *
     * @param deptResultId 科室结果ID
     * @param leaderRole 负责人角色
     * @param allocationAmount 分配总额
     * @return 负责人额度
     */
    BigDecimal calculateLeaderQuota(Integer deptResultId, String leaderRole, BigDecimal allocationAmount);

    /**
     * 验证分配金额是否合法
     * 包括：不超过池金额、符合最小分配单位等
     *
     * @param deptResultId 科室结果ID
     * @param allocationAmount 待分配金额
     * @param allocatorRole 分配者角色
     * @return 验证结果
     */
    AllocationValidationResult validateAllocationAmount(
            Integer deptResultId,
            BigDecimal allocationAmount,
            String allocatorRole
    );

    // ================== 分配报表生成 ==================

    /**
     * 生成科室分配明细报表
     *
     * @param accountingDeptId 核算科室ID
     * @param year 年度
     * @param month 月份
     * @return 报表数据
     */
    AllocationReportDTO generateDeptAllocationReport(Integer accountingDeptId, Integer year, Integer month);

    /**
     * 生成全院分配汇总报表
     *
     * @param year 年度
     * @param month 月份
     * @return 全院分配汇总
     */
    HospitalAllocationSummaryDTO generateHospitalAllocationReport(Integer year, Integer month);
}