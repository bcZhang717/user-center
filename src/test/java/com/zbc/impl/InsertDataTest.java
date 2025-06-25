package com.zbc.impl;

import com.zbc.domain.entity.User;
import com.zbc.mapper.UserMapper;
import com.zbc.service.UserService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.util.StopWatch;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class InsertDataTest {
    @Resource
    private UserMapper userMapper;
    @Resource
    private UserService userService;

    @Test
    // @Scheduled(fixedDelay = 5000) 5秒执行一次
    @Scheduled(initialDelay = 5000, fixedRate = Long.MAX_VALUE)
    // 第一次延迟5秒执行,执行间隔Long的最大值,相当于只执行一次
    void insertDataByFor1() {
        StopWatch watch = new StopWatch();
        watch.start();
        for (int i = 1; i <= 100; i++) {
            User user = new User();
            user.setUsername("假货" + i + "号");
            user.setAvatar("www.baidu.com.png");
            user.setAccount("56787" + i);
            user.setTags("[]");
            user.setGender(0);
            user.setPassword("fc0811281a6a19ef69be381127a9fbe0");
            user.setPhone("15350134864");
            user.setEmail("123456@163,cim");
            user.setRole(1);
            user.setPlanetNo("3" + i);
            userMapper.insert(user);
        }
        watch.stop();
        System.out.println("插入数据耗时: " + watch.getTotalTimeMillis());
    }

    @Test
    void insertDataByFor2() {
        List<User> list = new ArrayList<>();
        StopWatch watch = new StopWatch();
        watch.start();
        for (int i = 1; i <= 1000; i++) {
            User user = new User();
            user.setUsername("假货" + i + "号");
            user.setAvatar("www.baidu.com.png");
            user.setAccount("56787" + i);
            user.setTags("[]");
            user.setGender(0);
            user.setPassword("fc0811281a6a19ef69be381127a9fbe0");
            user.setPhone("15350134864");
            user.setEmail("123456@163,cim");
            user.setRole(1);
            user.setPlanetNo("3" + i);
            list.add(user);
        }
        userService.saveBatch(list, 100); // 100个为一批,一共10批
        watch.stop();
        System.out.println("插入数据耗时: " + watch.getTotalTimeMillis());
    }
}
