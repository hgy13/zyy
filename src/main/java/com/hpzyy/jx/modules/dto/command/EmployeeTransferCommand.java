package com.hpzyy.jx.modules.dto.command;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class EmployeeTransferCommand {
    @NotNull(message = "员工ID不能为空")
    private Integer employeeId;

    @NotNull(message = "新核算科室ID不能为空")
    private Integer newAccountingDeptId;

    @NotNull(message = "调科日期不能为空")
    private LocalDate transferDate;

    @NotNull(message = "生效日期不能为空")
    private LocalDate effectiveDate;

    @NotBlank(message = "调科类型不能为空")
    private String transferType; // 内部调动/跨科调动/岗位调整

    private String transferDocumentNumber; // 调动文件号
    private String remark;
}