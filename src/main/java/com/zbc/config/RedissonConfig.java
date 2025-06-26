package com.zbc.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedissonConfig {
    @Bean
    public RedissonClient redissonClient() {
        // 创建客户端
        Config config = new Config();
        // 配置客户端
        // 此时添加的是单机模式,可以使用config.useClusterServers()方法添加集群地址
        config.useSingleServer().setAddress("redis://192.168.100.128:6379").setPassword("123456").setDatabase(0);
        return Redisson.create(config);
    }
}
