package com.example.springsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController
{
    @GetMapping("/public/hello")
    public String Api()
    {
        return "Public API - No Authentication Required";
    }

    @GetMapping("/user/hello")
    public String userApi()
    {
        return "User API - USER or ADMIN Access";
    }

    @GetMapping("/admin/hello")
    public String adminApi()
    {
        return "Admin API - ADMIN Access Only";
    }

}
