// SystemRoleDTO.java
package com.hpzyy.jx.modules.dto.response;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 系统角色信息DTO
 * 对应数据库表：system_role_dict
 */
@Data
public class SystemRoleDTO {
    private Integer roleId;
    private String roleCode;
    private String roleName;
    private String roleDescription;
    private Integer displayOrder;
    private Boolean isEnabled;
    private LocalDateTime createdAt;
    private String remark;

    /**
     * 组内绩效分配提交命令
     */
    @Data
    public static class GroupAllocationSubmitCommand {

        @NotNull(message = "核算科室结果ID不能为空")
        private Integer accountingDeptResultId;

        @NotNull(message = "分配人员工ID不能为空")
        private Integer allocatorEmployeeId;

        @NotBlank(message = "分配人角色不能为空")
        private String allocatorRole; // DOCTOR_LEADER/NURSE_LEADER

        @Valid
        @NotNull(message = "分配明细不能为空")
        private List<AllocationItemDTO> allocationItems;

        private String remark;

        /**
         * 分配明细项
         */
        @Data
        public static class AllocationItemDTO {
            @NotNull(message = "员工ID不能为空")
            private Integer employeeId;

            @NotNull(message = "分配金额不能为空")
            private Double amount;

            @NotBlank(message = "分配类型不能为空")
            private String allocationType; // 基本绩效/奖励绩效/扣款等

            private String performanceBasis; // 绩效依据
            private String remark;
        }
    }
}