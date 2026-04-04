package com.hpzyy.jx.modules.dto.response;

import com.hpzyy.jx.modules.admin.DeptTypeEnum;
import lombok.Data;
import java.util.List;

/**
 * 部门树节点数据传输对象
 */
@Data
public class DepartmentTreeNodeDTO {
    /**
     * 部门ID (dept_id)
     */
    private Integer deptId;

    /**
     * 部门代码 (dept_code)
     */
    private String deptCode;

    /**
     * 部门名称 (dept_name)
     */
    private String deptName;

    /**
     * 部门类型 (dept_type)
     */
    private DeptTypeEnum deptType;

    /**
     * 上级部门ID (parent_dept_id)
     */
    private Integer parentDeptId;

    /**
     * 子部门列表
     */
    private List<DepartmentTreeNodeDTO> children;
}