package com.hpzyy.jx.modules.dto.response;

import com.hpzyy.jx.modules.admin.DeptTypeEnum;
import com.hpzyy.jx.modules.admin.GenderEnum;
import com.hpzyy.jx.modules.admin.PositionCategoryEnum;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 核算部门数据传输对象
 */
@Data
public class AccountingDeptDTO {
    /**
     * 核算部门ID (accounting_dept_id)
     */
    private Integer accountingDeptId;

    /**
     * 核算部门代码 (accounting_dept_code)
     */
    private String accountingDeptCode;

    /**
     * 核算部门名称 (accounting_dept_name)
     */
    private String accountingDeptName;

    /**
     * 核算部门类型 (accounting_dept_type)
     */
    private DeptTypeEnum accountingDeptType;

    /**
     * 记录生效时间 (start_time)
     */
    private LocalDateTime startTime;

    /**
     * 记录失效时间 (end_time)
     */
    private LocalDateTime endTime;

    /**
     * 备注 (remark)
     */
    private String remark;

    /**
     * 员工简略信息DTO（用于分页列表）
     */
    @Data
    public static class EmployeeSimpleDTO {
        private Integer employeeId;
        private String employeeNumber;
        private String name;
        private GenderEnum gender;
        private String title;
        private PositionCategoryEnum positionCategory;
        private LocalDate hireDate;
        private Boolean isActive;
        // 关联查询：当前主要归属科室名称 (基于employee_dept_assignment)
        private String currentPrimaryDeptName;
    }
}