package com.example.demo.Auth;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/user")
    public String user() {
        return "User API accessed";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Admin API accessed";
    }
}
