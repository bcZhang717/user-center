package com.zbc.job;

import cn.hutool.json.JSONUtil;
import com.zbc.domain.entity.User;
import com.zbc.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 缓存预热
 *
 * @author ZhangBC
 */
@Component
public class PreData {
    @Resource
    private UserService userService;
    @Autowired
    private StringRedisTemplate redisTemplate;

    private final List<Long> userIdList = Arrays.asList(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L);

    @Scheduled(cron = "0 21 20 * * *")
    public void preData() {
        try {
            for (Long userId : userIdList) {
                User id = userService.getById(userId);
                if (id != null) {
                    String key = "user:query:id:" + id.getId();
                    redisTemplate.opsForValue().set(key, JSONUtil.toJsonStr(id), 86400L, TimeUnit.SECONDS);
                }
            }
        } catch (Exception e) {
            System.out.println("缓存预热失败" + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
