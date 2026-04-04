// PageParam.java - 分页参数
package com.hpzyy.jx.common.web;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

/**
 * 分页参数
 */
@Data
public class PageParam {

    /**
     * 当前页码，默认1
     */
    private Integer page = 1;

    /**
     * 每页大小，默认20
     */
    private Integer size = 20;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序方向：asc/desc
     */
    private String sortDirection = "desc";

    /**
     * 搜索关键词
     */
    private String keyword;

    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 结束时间
     */
    private String endTime;

    /**
     * 其他查询参数
     */
    private Object params;

    /**
     * 验证分页参数
     */
    public void validate() {
        if (page == null || page < 1) {
            page = 1;
        }
        if (size == null || size < 1) {
            size = 20;
        }
        if (size > 1000) {
            size = 1000; // 防止内存溢出
        }
    }

    /**
     * 获取排序SQL
     */
    public String getOrderBy() {
        if (StringUtils.isBlank(sortField)) {
            return null;
        }

        String direction = "desc".equalsIgnoreCase(sortDirection) ? "DESC" : "ASC";
        return String.format("%s %s", sortField, direction);
    }

    /**
     * 获取偏移量
     */
    public int getOffset() {
        return (page - 1) * size;
    }

    /**
     * 获取limit SQL
     */
    public String getLimitSql() {
        return String.format("LIMIT %d, %d", getOffset(), size);
    }
}