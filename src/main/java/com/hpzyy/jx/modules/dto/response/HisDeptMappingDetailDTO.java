// HisDeptMappingDetailDTO.java
package com.hpzyy.jx.modules.dto.response;

import com.hpzyy.jx.modules.config.enums.HisDeptMappingTypeEnum;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * HIS科室映射详情DTO（包含更多关联信息）
 */
@Data
public class HisDeptMappingDetailDTO {
    private Integer mappingId;
    private String hisSystemCode;
    private String hisDeptName;
    private HisDeptMappingTypeEnum mappingType;
    private Integer accountingDeptId;
    private String accountingDeptCode;
    private String accountingDeptName;
    private String accountingDeptType; // 核算部门类型
    private LocalDate effectiveDate;
    private LocalDate expirationDate;
    private Integer creator;
    private String creatorName;
    private LocalDateTime createdAt;
    private String remark;

    // 关联核算部门的更多信息
    private Boolean isAccountingDeptActive; // 核算部门是否有效
    private LocalDateTime accountingDeptStartTime; // 核算部门生效时间
    private LocalDateTime accountingDeptEndTime; // 核算部门失效时间
}