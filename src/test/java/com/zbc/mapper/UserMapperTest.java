package com.zbc.mapper;


import com.zbc.domain.entity.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class UserMapperTest {

    @Resource
    private UserMapper userMapper;

    @Test
    void testData() {
        User user = new User();
        user.setUsername("测试1");
        user.setAvatar("https://www.mianshiya.com/_next/image?url=%2Flogo.png&w=64&q=75");
        user.setAccount("1000");
        user.setGender(0);
        user.setPassword("123456");
        user.setPhone("15350134864");
        user.setEmail("2754254408@qq.com");
        user.setStatus(0);
        user.setIsDeleted(0);
        userMapper.insert(user);
        System.out.println(user.getId());
    }
}




