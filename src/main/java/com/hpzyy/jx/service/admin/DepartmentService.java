package com.hpzyy.jx.service.admin;

import com.hpzyy.jx.dto.response.DepartmentTreeNodeDTO;

import java.util.List;

public interface DepartmentService {
    /**
     * 获取部门树（用于前端树形选择器）
     */
    List<DepartmentTreeNodeDTO> getDepartmentTree();

    /**
     * 创建或更新核算部门
     …     * 查询核算部门列表
     */
    List<com.hpzyy.jx.dto.admin.AccountingDeptDTO> getAccountingDepts(com.hpzyy.jx.enums.DeptTypeEnum deptType);
}