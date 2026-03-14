package com.example.JWTPractise.Controller;

import com.example.JWTPractise.Service.LoginService;
import com.example.JWTPractise.Service.LogoutService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private LogoutService logoutService;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password){

        return loginService.login(username,password);
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request){

        String header = request.getHeader("Authorization");

        String token = header.substring(7);

        logoutService.logout(token);

        return "Logged out successfully";
    }
}