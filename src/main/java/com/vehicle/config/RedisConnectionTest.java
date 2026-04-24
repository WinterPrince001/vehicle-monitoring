package com.vehicle.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class RedisConnectionTest implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(RedisConnectionTest.class);

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public void run(ApplicationArguments args) {
        try {
            redisTemplate.opsForValue().set("test:connection", "success", 60);
            String value = (String) redisTemplate.opsForValue().get("test:connection");
            if ("success".equals(value)) {
                logger.info("Redis连接成功！");
            } else {
                logger.warn("Redis连接异常，获取的值不匹配");
            }
        } catch (Exception e) {
            logger.error("Redis连接失败: {}", e.getMessage());
        }
    }
}