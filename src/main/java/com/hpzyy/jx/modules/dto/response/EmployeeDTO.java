// EmployeeDTO.java
package com.hpzyy.jx.modules.dto.response;

import com.hpzyy.jx.modules.admin.GenderEnum;
import com.hpzyy.jx.modules.admin.PositionCategoryEnum;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 员工基本信息DTO
 * 对应数据库表：employee
 */
@Data
public class EmployeeDTO {
    private Integer employeeId;
    private String employeeNumber;
    private String name;
    private GenderEnum gender;
    private String title;
    private PositionCategoryEnum positionCategory;
    private LocalDate hireDate;
    private LocalDateTime terminationTime;
    private Boolean isActive; // 对应数据库生成列
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String remark;
}