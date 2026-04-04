// PageParam.java
package com.hpzyy.jx.modules.dto.query;

import jakarta.validation.constraints.Min;
import lombok.Data;
//import javax.validation.constraints.Min;

/**
 * 通用分页参数
 */
@Data
public class PageParam {
    @Min(value = 1, message = "页码必须大于0")
    private Integer pageNum = 1;

    @Min(value = 1, message = "每页大小必须大于0")
    private Integer pageSize = 10;

    private String orderBy;
    private Boolean asc = true;
}