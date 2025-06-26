package com.zbc.job;

import cn.hutool.json.JSONUtil;
import com.zbc.domain.entity.User;
import com.zbc.service.UserService;
import jakarta.annotation.Resource;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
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
    @Autowired
    private RedissonClient redissonClient;

    private final List<Long> userIdList = Arrays.asList(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L);

    @Scheduled(cron = "0 21 20 * * *")
    public void preData() {
        RLock lock = redissonClient.getLock("lock:preData");
        try {
            if (lock.tryLock(0, 30L, TimeUnit.SECONDS)) {
                for (Long userId : userIdList) {
                    User user = userService.getById(userId);
                    if (user != null) {
                        String key = "user:preData:id:" + user.getId();
                        redisTemplate.opsForValue().set(key, JSONUtil.toJsonStr(user), 60L, TimeUnit.SECONDS);
                    }
                }
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}
