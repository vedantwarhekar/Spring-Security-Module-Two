package com.secritytwo.springsecurity.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTests {

    @Autowired
    private RedisTemplate redisTemplate;

    @Test
    void testRedisTemplate(){
       // redisTemplate.opsForValue().set("email","vedant@gmail.com");
        Object salary = redisTemplate.opsForValue().get("email");
        // Object salary = redisTemplate.opsForValue().get("salary");
        int a = 1;
    }
}
