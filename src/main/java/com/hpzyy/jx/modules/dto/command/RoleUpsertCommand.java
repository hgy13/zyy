// RoleUpsertCommand.java
package com.hpzyy.jx.modules.dto.command;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;

/**
 * 角色创建/更新命令
 * 对应数据库表：system_role_dict
 */
@Data
public class RoleUpsertCommand {
    private Integer roleId; // 更新时使用，创建时为空

    @NotBlank(message = "角色代码不能为空")
    private String roleCode;

    @NotBlank(message = "角色名称不能为空")
    private String roleName;

    private String roleDescription;

    @NotNull(message = "显示顺序不能为空")
    private Integer displayOrder = 0;

    @NotNull(message = "启用状态不能为空")
    private Boolean isEnabled = true;

    private String remark;
}