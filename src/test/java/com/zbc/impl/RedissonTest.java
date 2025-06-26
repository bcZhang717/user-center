package com.zbc.impl;

import org.junit.jupiter.api.Test;
import org.redisson.api.RList;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class RedissonTest {

    @Autowired
    private RedissonClient redissonClient;

    @Test
    void ListTest() {
        List<String> list = new ArrayList<>();
        list.add("张三");
        String ele = list.get(0);
        System.out.println("ele = " + ele);
        System.out.println("----------------------------");
        RList<String> rList = redissonClient.getList("test:list"); // test:list: key
        rList.add("张三");
        String rele = rList.get(0);
        System.out.println("rele = " + rele);
    }
}
