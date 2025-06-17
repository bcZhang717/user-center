package com.zbc.impl;


import com.zbc.domain.entity.User;
import com.zbc.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceImplTest {

    @Autowired
    private UserService userService;

    @DisplayName("用户注册测试")
    @Test
    void registerTest() {
        // 账号长度至少6位
        Long result1 = userService.userRegister("zhang", "12345678", "12345678", "1");
        Assertions.assertEquals(-1L, result1);
        // 账号不能包含特殊字符(空格、符号等)
        Long result2 = userService.userRegister("zhang zhang", "12345678", "12345678","1");
        Assertions.assertEquals(-1L, result2);
        // 密码至少8位
        Long result3 = userService.userRegister("zhang", "1234567", "1234567","1");
        Assertions.assertEquals(-1L, result3);
        // 二次密码与密码一致
        Long result4 = userService.userRegister("zhangBC", "12345678", "123456789","1");
        Assertions.assertEquals(-1L, result4);
        // 账号不能重复
        // User user = User.builder().account("ZhangBoChao").password("1234567800").build();
        User user = new User();
        user.setAccount("ZhangBoChao");
        user.setPassword("1234567800");
        userService.save(user);
        Long result5 = userService.userRegister("ZhangBoChao", "1234567800", "1234567800","1");
        Assertions.assertEquals(-1L, result5);

    }
}