package com.hpzyy.jx.common.web;

import lombok.Data;
import java.io.Serializable;

/**
 * 统一响应体 - 简化版
 * <p>
 * 用于统一API接口的返回格式
 * </p>
 */
@Data
public class Result<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    // 常用响应码
    public static final int SUCCESS = 200;
    public static final int ERROR = 500;

    /**
     * 响应码
     */
    private int code;

    /**
     * 响应消息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    /**
     * 时间戳
     */
    private long timestamp = System.currentTimeMillis();

    public Result() {
    }

    public Result(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // 成功响应
    public static <T> Result<T> ok() {
        return ok("操作成功", null);
    }

    public static <T> Result<T> ok(T data) {
        return ok("操作成功", data);
    }

    public static <T> Result<T> ok(String message, T data) {
        return new Result<>(SUCCESS, message, data);
    }

    // 失败响应
    public static <T> Result<T> fail() {
        return fail("操作失败", null);
    }

    public static <T> Result<T> fail(String message) {
        return fail(message, null);
    }

    public static <T> Result<T> fail(String message, T data) {
        return new Result<>(ERROR, message, data);
    }
}