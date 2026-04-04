// EmployeeDetailDTO.java
package com.hpzyy.jx.modules.dto.response;

import com.hpzyy.jx.modules.admin.GenderEnum;
import com.hpzyy.jx.modules.admin.PositionCategoryEnum;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 员工详情DTO（包含当前科室归属）
 * 对应数据库表：employee 及其关联的当前有效 employee_dept_assignment
 */
@Data
public class EmployeeDetailDTO {
    private Integer employeeId;
    private String employeeNumber;
    private String name;
    private GenderEnum gender;
    private String title;
    private PositionCategoryEnum positionCategory;
    private LocalDate hireDate;
    private LocalDateTime terminationTime;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String remark;

    /**
     * 当前科室归属列表（员工可能同时在多个科室）
     * 对应：SELECT * FROM employee_dept_assignment WHERE employee_id=? AND assignment_end_date IS NULL
     */
    private List<EmployeeDeptAssignmentDTO> currentDeptAssignments;
}