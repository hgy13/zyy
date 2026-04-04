// HisDeptMappingUpsertCommand.java
package com.hpzyy.jx.modules.dto.command;

import com.hpzyy.jx.modules.config.enums.HisDeptMappingTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * HIS科室映射创建/更新命令
 * 对应数据库表：his_dept_mapping
 */
@Data
public class HisDeptMappingUpsertCommand {
    private Integer mappingId; // 更新时使用，创建时为空

    @NotBlank(message = "HIS系统科室编码不能为空")
    private String hisSystemCode;

    @NotBlank(message = "HIS科室名称不能为空")
    private String hisDeptName;

    @NotNull(message = "映射类型不能为空")
    private HisDeptMappingTypeEnum mappingType;

    @NotNull(message = "核算部门ID不能为空")
    private Integer accountingDeptId;

    @NotNull(message = "生效日期不能为空")
    private LocalDate effectiveDate;

    private LocalDate expirationDate; // 可选的失效日期，null表示长期有效

    private String remark;
}