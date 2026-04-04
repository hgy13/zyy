package com.hpzyy.jx.modules.dto.command;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;

/**
 * 设置生效版本命令
 */
@Data
public class SetEffectiveVersionCommand {

    @NotNull(message = "数据ID不能为空")
    private Integer dataId;

    @NotBlank(message = "数据类型不能为空")
    private String dataType; // INCOME/EXPENSE/PERFORMANCE

    @NotNull(message = "操作人ID不能为空")
    private Integer operatorId;

    private String effectiveReason;

    private Boolean forceReplace = false; // 是否强制替换现有生效版本
}