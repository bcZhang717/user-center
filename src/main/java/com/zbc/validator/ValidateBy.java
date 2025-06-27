package com.zbc.validator;

import com.zbc.annotation.Unique;
import com.zbc.domain.entity.User;
import com.zbc.service.UserService;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Component;

@Component
public class ValidateBy implements ConstraintValidator<Unique, String> {
    @Resource
    private UserService userService;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        // 查询数据库中是否存在该数据
        Long count = userService.lambdaQuery()
                .eq(User::getUsername, value)
                .count();
        return count == 0;
    }
}
