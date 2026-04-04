// EmployeeDeptAssignmentDTO.java
package com.hpzyy.jx.modules.dto.response;

import com.hpzyy.jx.modules.admin.EmployeeDeptRoleEnum; // 对应文档8中的EmployeeDeptRoleEnum
import com.hpzyy.jx.modules.config.enums.AssignmentTypeEnum; // 需补充此枚举，对应assignment_type字段
import lombok.Data;
import java.time.LocalDate;

/**
 * 员工科室归属信息DTO
 * 对应数据库表：employee_dept_assignment
 */
@Data
public class EmployeeDeptAssignmentDTO {
    private Integer assignmentId;
    private Integer accountingDeptId;
    private String accountingDeptName; // 关联查询
    private EmployeeDeptRoleEnum role;
    private AssignmentTypeEnum assignmentType;
    private LocalDate assignmentStartDate;
    private LocalDate assignmentEndDate;
    private Double allocationRatio;
    private Boolean isCurrent; // assignment_end_date为null时，为true
}