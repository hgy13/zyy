// HisDeptMappingDTO.java
package com.hpzyy.jx.modules.dto.response;

import com.hpzyy.jx.modules.config.enums.HisDeptMappingTypeEnum;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * HIS科室映射信息DTO
 * 对应数据库表：his_dept_mapping
 */
@Data
public class HisDeptMappingDTO {
    private Integer mappingId;
    private String hisSystemCode;
    private String hisDeptName;
    private HisDeptMappingTypeEnum mappingType;
    private Integer accountingDeptId;
    private String accountingDeptName; // 关联查询
    private String accountingDeptCode; // 关联查询
    private LocalDate effectiveDate;
    private LocalDate expirationDate;
    private Integer creator;
    private String creatorName; // 创建人姓名
    private LocalDateTime createdAt;
    private String remark;

    // 计算字段：是否在当前时间有效
    public Boolean getIsActive() {
        LocalDate today = LocalDate.now();
        return (effectiveDate != null && !effectiveDate.isAfter(today)) &&
                (expirationDate == null || expirationDate.isAfter(today));
    }
}