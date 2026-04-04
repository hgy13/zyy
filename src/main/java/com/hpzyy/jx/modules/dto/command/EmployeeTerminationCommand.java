package com.hpzyy.jx.modules.dto.command;
// EmployeeTerminationCommand.java


import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 设置员工离职/返岗命令
 * 对应数据库表：employee.termination_time
 */
@Data
public class EmployeeTerminationCommand {
    @NotNull(message = "员工ID不能为空")
    private Integer employeeId;

    @NotNull(message = "离岗/停用时间不能为空，设置返岗请传null")
    private LocalDateTime terminationTime; // 设置为null表示返岗/在职

    private String remark;
}