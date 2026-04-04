package com.hpzyy.jx.modules.admin.service;

import com.hpzyy.jx.modules.dto.response.AccountingDeptDTO;
import com.hpzyy.jx.modules.dto.response.DepartmentTreeNodeDTO;
import com.hpzyy.jx.modules.admin.DeptTypeEnum;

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
    List<AccountingDeptDTO> getAccountingDepts(DeptTypeEnum deptType);
}