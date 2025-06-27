package com.zbc.exception;


import com.zbc.domain.response.Result;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result handleException1(Exception exception) {
        if (exception instanceof BusinessException e) {
            return Result.error(e.getCode(), e.getMessage());
        }
        return Result.error(500, "系统异常");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result handleException2(MethodArgumentNotValidException exception) {
        BindingResult result = exception.getBindingResult();
        Map<String, String> errorMap = new HashMap<>();
        result.getFieldErrors().forEach(fieldError -> {
            String field = fieldError.getField();
            String message = fieldError.getDefaultMessage();
            errorMap.put(field, message);
        });
        return Result.error("参数不合法", errorMap);
    }
}
