package com.hpzyy.jx.modules.dto.command;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.Valid;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 保存分配草稿命令
 */
@Data
public class AllocationDraftSaveCommand {

    @NotNull(message = "核算科室结果ID不能为空")
    private Integer accountingDeptResultId;

    @NotNull(message = "分配人ID不能为空")
    private Integer allocatorEmployeeId;

    @NotBlank(message = "分配人角色不能为空")
    private String allocatorRole;

    @Valid
    private List<DraftAllocationItemDTO> items;

    private String remark;

    /**
     * 草稿分配项
     */
    @Data
    public static class DraftAllocationItemDTO {
        @NotNull(message = "员工ID不能为空")
        private Integer employeeId;

        @NotBlank(message = "员工姓名不能为空")
        private String employeeName;

        private Double draftAmount; // 草稿金额
        private String allocationReason; // 分配理由
        private Double performanceScore; // 绩效得分
        private String remark;
    }
}