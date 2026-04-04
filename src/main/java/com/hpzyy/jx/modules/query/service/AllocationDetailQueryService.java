package com.hpzyy.jx.modules.query.service;

import com.hpzyy.jx.modules.dto.command.DeptAllocationSummaryVO;
import com.hpzyy.jx.modules.dto.command.NurseAllocationDetailVO;
import com.hpzyy.jx.modules.dto.response.DoctorAllocationDetailVO;

import java.util.List;

public interface AllocationDetailQueryService {
    /**
     * 查询指定科室、周期的医生组绩效分配明细
     * 直接查询视图 `v_doctor_group_allocation_detail`。
     * 用于院领导穿透查看和科室负责人复盘。
     */
    List<DoctorAllocationDetailVO> getDeptDoctorAllocations(Integer accountingDeptId, Integer year, Integer month);

    /**
     * 查询指定科室、周期的护理组绩效分配明细
     * 直接查询视图 `v_nurse_group_allocation_detail`。
     */
    List<NurseAllocationDetailVO> getDeptNurseAllocations(Integer accountingDeptId, Integer year, Integer month);

    /**
     * 查询科室绩效池分配情况（汇总）
     * 聚合上述明细，展示池总额、已分配额、负责人预提额、员工分配总额等。
     */
    DeptAllocationSummaryVO getDeptAllocationSummary(Integer accountingDeptId, Integer year, Integer month);
}