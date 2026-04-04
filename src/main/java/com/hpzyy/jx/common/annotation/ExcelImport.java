// ExcelImport.java - Excel导入注解
package com.hpzyy.jx.common.annotation;

import java.lang.annotation.*;

/**
 * Excel导入注解
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface ExcelImport {
    /**
     * 列名
     */
    String name();

    /**
     * 列索引（从0开始）
     */
    int index();

    /**
     * 是否必须
     */
    boolean required() default false;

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
     * 正则验证
     */
    String regex() default "";

    /**
     * 验证失败提示
     */
    String regexMessage() default "";
}