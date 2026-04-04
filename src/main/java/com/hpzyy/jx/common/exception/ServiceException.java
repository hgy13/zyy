// ServiceException.java - 服务异常
package com.hpzyy.jx.common.exception;

/**
 * 服务异常
 */
public class ServiceException extends BaseException {
    private static final long serialVersionUID = 1L;

    public ServiceException() {
    }

    public ServiceException(String message) {
        super(message);
    }

    public ServiceException(Integer code, String message) {
        super(message, code);
    }

    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}