package com.hpzyy.jx.modules.dto.command;


import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotNull;

/**
 * 用户更新命令
 */
@Data
public class UserUpdateCommand {

    @NotNull(message = "用户ID不能为空")
    private Integer userId;

    private String email;
    private String phone;
    private Integer roleId;
    private Boolean isActive;
    private String remark;
}