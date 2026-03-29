package com.hpzyy.jx.dto.query;

import com.hpzyy.jx.enums.GenderEnum;
import com.hpzyy.jx.enums.PositionCategoryEnum;
import lombok.Data;
import java.time.LocalDate;

/**
 * 员工查询条件
 */
@Data
public class EmployeeQuery {
    private String employeeNumber;
    private String name;
    private GenderEnum gender;
    private PositionCategoryEnum positionCategory;
    private LocalDate hireDateStart;
    private LocalDate hireDateEnd;
    private Boolean isActive; // 对应 employee.is_active 生成列
    private Integer accountingDeptId; // 关联查询，用于筛选当前归属某科室的员工
}
