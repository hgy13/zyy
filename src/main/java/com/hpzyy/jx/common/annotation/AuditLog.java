// AuditLog.java - 操作日志注解
package com.hpzyy.jx.common.annotation;

import java.lang.annotation.*;

/**
 * 操作日志记录注解
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AuditLog {
    /**
     * 模块名称
     */
    String module() default "";

    /**
     * 操作类型
     */
    String type() default "";

    /**
     * 操作描述
     */
    String description() default "";

    /**
     * 是否记录请求参数
     */
    boolean logParams() default true;

    /**
     * 是否记录返回值
     */
    boolean logResult() default false;

    /**
     * 是否记录异常信息
     */
    boolean logException() default true;
}