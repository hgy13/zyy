// HisMappingQuery.java
package com.hpzyy.jx.modules.dto.query;

import com.hpzyy.jx.modules.config.enums.HisDeptMappingTypeEnum;
import lombok.Data;
import java.time.LocalDate;

/**
 * HIS映射查询条件
 */
@Data
public class HisMappingQuery {
    private String hisSystemCode;
    private String hisDeptName;
    private HisDeptMappingTypeEnum mappingType;
    private Integer accountingDeptId;
    private LocalDate effectiveDate; // 查询指定日期有效的映射
    private Boolean isActive; // 是否有效（基于当前时间判断）

    // 用于查询在指定日期范围内有效的映射
    private LocalDate queryStartDate;
    private LocalDate queryEndDate;
}