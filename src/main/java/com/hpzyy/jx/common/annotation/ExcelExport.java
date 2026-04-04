// ExcelExport.java - Excel导出注解
package com.hpzyy.jx.common.annotation;

import java.lang.annotation.*;

/**
 * Excel导出注解
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ExcelExport {
    /**
     * 列名
     */
    String name();

    /**
     * 列索引（从0开始）
     */
    int index();

    /**
     * 列宽
     */
    int width() default 20;

    /**
     * 日期格式
     */
    String dateFormat() default "yyyy-MM-dd";

    /**
     * 数字格式
     */
    String numberFormat() default "";

    /**
     * 字典转换
     */
    String dictType() default "";

    /**
     * 替换（如：0=正常,1=停用）
     */
    String replace() default "";

    /**
     * 是否导出
     */
    boolean export() default true;
}