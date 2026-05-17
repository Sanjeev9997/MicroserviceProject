package com.sanjeev.ecommerce.inventory.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RedisLockService {

    private final StringRedisTemplate redisTemplate;

    public String acquireLock(String key, long ttlSeconds) {
        String lockValue = UUID.randomUUID().toString();

        Boolean success = redisTemplate.opsForValue()
                .setIfAbsent(key, lockValue, Duration.ofSeconds(ttlSeconds));

        return Boolean.TRUE.equals(success) ? lockValue : null;
    }

    public void releaseLock(String key, String lockValue) {
        String currentValue = redisTemplate.opsForValue().get(key);

        if (lockValue.equals(currentValue)) {
            redisTemplate.delete(key);
        }
    }
}
