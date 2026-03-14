package com.example.JWTPractise.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogoutService {

    @Autowired
    private TokenBlacklistService blacklistService;

    public void logout(String token){

        blacklistService.blacklistToken(token);
        blacklistService.isBlacklisted(token);

    }
}
