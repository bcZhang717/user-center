package com.zbc.exception;


import com.zbc.domain.response.Result;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result handleException(Exception exception) {
        if (exception instanceof BusinessException e) {
            return Result.error(e.getCode(), e.getMessage());
        }
        return Result.error(500, "系统异常");
    }
}
