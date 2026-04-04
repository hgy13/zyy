package com.hpzyy.jx.common.exception;

// BusinessException.java - 业务异常


/**
 * 业务异常
 */
public class BusinessException extends BaseException {
    private static final long serialVersionUID = 1L;

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Integer code) {
        super(message, code);
    }

    public BusinessException(String message, Integer code, String detail) {
        super(message, code, detail);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}