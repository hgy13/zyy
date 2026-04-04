package com.hpzyy.jx.modules.dto.command;

import jakarta.validation.constraints.*;
import lombok.Data;
//import javax.validation.constraints.*;
import java.time.LocalDate;

@Data
public class EmployeeCreateCommand {
    @NotBlank(message = "员工编号不能为空")
    @Size(min = 6, max = 20, message = "员工编号长度需在6-20个字符之间")
    private String employeeNumber;

    @NotBlank(message = "员工姓名不能为空")
    @Size(min = 2, max = 20, message = "员工姓名长度需在2-20个字符之间")
    private String name;

    @Pattern(regexp = "男|女|未知", message = "性别必须是男、女或未知")
    private String gender;

    @Past(message = "出生日期必须是过去的时间")
    private LocalDate birthDate;

    @NotBlank(message = "身份证号不能为空")
    @Pattern(regexp = "^\\d{17}[\\dXx]$", message = "身份证号格式不正确")
    private String idCard;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    @Email(message = "邮箱格式不正确")
    private String email;

    private String address;

    @NotBlank(message = "岗位类别不能为空")
    private String positionCategory;

    @NotNull(message = "入职日期不能为空")
    @PastOrPresent(message = "入职日期不能晚于今天")
    private LocalDate hireDate;

    @NotNull(message = "部门ID不能为空")
    private Integer departmentId;

    private String jobTitle;
    private String jobLevel;
    private String remark;
}