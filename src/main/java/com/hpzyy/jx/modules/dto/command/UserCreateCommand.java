package com.hpzyy.jx.modules.dto.command;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;

/**
 * 用户创建命令
 */
@Data
public class UserCreateCommand {

    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;

    @NotNull(message = "员工ID不能为空")
    private Integer employeeId;

    @NotNull(message = "角色ID不能为空")
    private Integer roleId;

    private String email;
    private String phone;
    private Boolean isActive = true;
    private String remark;
}