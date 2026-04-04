package com.hpzyy.jx.modules.dto.command;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;

/**
 * 处理审核任务命令
 */
@Data
public class ApprovalTaskProcessCommand {

    @NotNull(message = "审核任务ID不能为空")
    private Integer approvalTaskId;

    @NotNull(message = "处理人ID不能为空")
    private Integer approverId;

    @NotBlank(message = "处理结果不能为空")
    private String approvalResult; // APPROVED/REJECTED/RETURNED

    private String approvalComment;

    @NotBlank(message = "下一步处理人不能为空")
    private String nextHandler; // 角色或具体用户

    private Boolean requireResubmit = false; // 是否需要重新提交

    public double getApprovalId() {
    }

    public short getCurrentLevel() {
    }
}