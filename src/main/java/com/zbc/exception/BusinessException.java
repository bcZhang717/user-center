package com.zbc.exception;

import com.zbc.enums.ExceptionEnum;

/**
 * 自定义异常类
 *
 * @author zbc
 */
public class BusinessException extends RuntimeException {
    private final int code;
    private final String message;


    public BusinessException(ExceptionEnum exceptionEnum) {
        super(exceptionEnum.getMessage());
        this.code = exceptionEnum.getCode();
        this.message = exceptionEnum.getMessage();
    }

    public int getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
