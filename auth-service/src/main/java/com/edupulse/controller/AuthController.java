package com.edupulse.controller;

import org.springframework.web.bind.annotation.*;

import com.edupulse.service.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String role) {

        return jwtService.generateToken(
                username,
                role
        );
    }
}