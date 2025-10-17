package com.jwt.com.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class TestController {
	@GetMapping("/")
    public String home() {
        return "Public endpoint ✅";
    }

    @GetMapping("/hello")
    public String hello() {
        return "✅ Hello, this is a secure endpoint!";
    }
}
