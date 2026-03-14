package com.example.JWTPractise.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class TokenBlacklistService {


    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String LOGOUT_PREFIX = "logout:";

    public void blacklistToken(String token) {
        redisTemplate.opsForValue().set(LOGOUT_PREFIX + token, "blacklisted");
    }

    public boolean isBlacklisted(String token) {
        return redisTemplate.hasKey(LOGOUT_PREFIX + token);
    }
//    public void blacklistToken(String token){
//
//        redisTemplate.opsForValue().set(token,"blacklisted");
//    }
//
//    public boolean isBlacklisted(String token){
//
//        return redisTemplate.hasKey(token);
//    }
}
