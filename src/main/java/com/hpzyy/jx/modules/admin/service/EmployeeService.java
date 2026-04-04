package com.hpzyy.jx.modules.admin.service;

import cn.hutool.db.PageResult;
import com.hpzyy.jx.modules.dto.response.AccountingDeptDTO;
import com.hpzyy.jx.modules.dto.command.EmployeeCreateCommand;
import com.hpzyy.jx.modules.dto.command.EmployeeTransferCommand;
import com.hpzyy.jx.modules.dto.command.EmployeeUpdateCommand;
import com.hpzyy.jx.modules.dto.query.EmployeeQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.response.EmployeeDTO;
import com.hpzyy.jx.modules.dto.response.EmployeeDetailDTO;

import java.time.LocalDateTime;

public interface EmployeeService {
    /**
     * 创建员工档案
     */
    EmployeeDTO createEmployee(EmployeeCreateCommand command);

    /**
     * 更新员工信息
     */
    void updateEmployee(Integer employeeId, EmployeeUpdateCommand command);

    /**
     * 设置员工离职/返岗
     */
    void setEmployeeTermination(Integer employeeId, LocalDateTime terminationTime, String remark);

    /**
     * 查询员工详情（包含当前科室归属）
     */
    EmployeeDetailDTO getEmployeeDetailById(Integer employeeId);

    /**
     * 分页查询员工
     */
    PageResult<AccountingDeptDTO.EmployeeSimpleDTO> queryEmployees(EmployeeQuery query, PageParam pageParam);

    /**
     * 【关键】员工调科
     * 1. 更新 employee_dept_assignment 表，结束旧记录，创建新记录。
     * 2. 在 employee_transfer_record 表中留下审计日志。
     */
    void transferEmployee(EmployeeTransferCommand command);
}