package com.example.demo.Register;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.AuthRequest;

@RestController
@RequestMapping("/auth")
public class RegistrationController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {

        jdbcTemplate.update(
            "INSERT INTO users(username,password,enabled) VALUES (?,?,?)",
            request.getUsername(),
            encoder.encode(request.getPassword()),
            true
        );

        jdbcTemplate.update(
            "INSERT INTO authorities(username,authority) VALUES (?,?)",
            request.getUsername(),
            "ROLE_USER"
        );

        return "User registered";
    }
}

