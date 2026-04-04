package com.hpzyy.jx.common.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 基础控制器 - 简化版
 * <p>
 * 所有控制器的基类，提供通用的方法和日志
 * </p>
 */
public class BaseController {

    /**
     * 日志记录器
     */
    protected Logger logger = LoggerFactory.getLogger(getClass());

    /**
     * 返回成功结果
     */
    protected <T> Result<T> success() {
        return Result.ok();
    }

    /**
     * 返回成功结果（带数据）
     */
    protected <T> Result<T> success(T data) {
        return Result.ok(data);
    }

    /**
     * 返回成功结果（带消息和数据）
     */
    protected <T> Result<T> success(String message, T data) {
        return Result.ok(message, data);
    }

    /**
     * 返回失败结果
     */
    protected <T> Result<T> error() {
        return Result.fail();
    }

    /**
     * 返回失败结果（带消息）
     */
    protected <T> Result<T> error(String message) {
        return Result.fail(message);
    }

    /**
     * 返回失败结果（带消息和数据）
     */
    protected <T> Result<T> error(String message, T data) {
        return Result.fail(message, data);
    }
}