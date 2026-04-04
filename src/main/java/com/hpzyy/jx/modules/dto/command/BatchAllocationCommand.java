package com.hpzyy.jx.modules.dto.command;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.Valid;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 批量分配命令
 */
@Data
public class BatchAllocationCommand {

    @NotNull(message = "核算科室结果ID不能为空")
    private Integer accountingDeptResultId;

    @NotNull(message = "分配人员工ID不能为空")
    private Integer allocatorEmployeeId;

    @NotBlank(message = "分配人角色不能为空")
    private String allocatorRole;

    @NotNull(message = "分配日期不能为空")
    private LocalDate allocationDate;

    @Valid
    @NotNull(message = "分配项不能为空")
    private List<BatchAllocationItemDTO> items;

    private Boolean submitForApproval = true;

    private String remark;

    /**
     * 批量分配项
     */
    @Data
    public static class BatchAllocationItemDTO {
        @NotNull(message = "员工ID不能为空")
        private Integer employeeId;

        @NotBlank(message = "员工姓名不能为空")
        private String employeeName;

        @NotNull(message = "分配金额不能为空")
        private BigDecimal amount;

        @NotBlank(message = "绩效构成不能为空")
        private String performanceComponent; // 如：门诊绩效、手术绩效、管理绩效等

        private String calculationFormula; // 计算公式
        private String dataSource; // 数据来源
        private String remark;
    }
}