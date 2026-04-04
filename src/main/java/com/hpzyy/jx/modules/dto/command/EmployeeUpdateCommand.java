package com.hpzyy.jx.modules.dto.command;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class EmployeeUpdateCommand {
    @NotNull(message = "员工ID不能为空")
    private Integer employeeId;

    private String name;
    private String gender;
    private LocalDate birthDate;
    private String idCard;
    private String phone;
    private String email;
    private String address;
    private String positionCategory;
    private LocalDate hireDate;
    private Integer departmentId;
    private String jobTitle;
    private String jobLevel;
    private String remark;
}