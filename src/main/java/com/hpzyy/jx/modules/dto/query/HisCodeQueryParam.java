// HisCodeQueryParam.java
package com.hpzyy.jx.modules.dto.query;

import com.hpzyy.jx.modules.config.enums.HisDeptMappingTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
//import javax.validation.constraints.NotBlank;
//import javax.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * HIS编码查询参数
 * 用于 getAccountingDeptIdByHisCode 方法的参数封装
 */
@Data
public class HisCodeQueryParam {
    @NotBlank(message = "HIS系统编码不能为空")
    private String hisSystemCode;

    @NotNull(message = "映射类型不能为空")
    private HisDeptMappingTypeEnum mappingType;

    @NotNull(message = "查询日期不能为空")
    private LocalDate queryDate = LocalDate.now(); // 默认查询当天有效的映射
}