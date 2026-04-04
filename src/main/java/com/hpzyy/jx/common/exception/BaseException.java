package com.hpzyy.jx.common.exception;

// BaseException.java - 基础异常类


/**
 * 基础异常类
 */
public class BaseException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * 错误码
     */
    private Integer code;

    /**
     * 错误消息
     */
    private String message;

    /**
     * 错误明细
     */
    private String detail;

    public BaseException() {
    }

    public BaseException(String message) {
        this.message = message;
    }

    public BaseException(String message, Integer code) {
        this.message = message;
        this.code = code;
    }

    public BaseException(String message, Integer code, String detail) {
        this.message = message;
        this.code = code;
        this.detail = detail;
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
        this.message = message;
    }

    public BaseException(String message, Integer code, Throwable cause) {
        super(message, cause);
        this.message = message;
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}