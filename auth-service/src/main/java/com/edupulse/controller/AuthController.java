
package com.edupulse.controller;

import org.springframework.web.bind.annotation.*;

import com.edupulse.service.JwtService;

import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    // Login and generate JWT token
    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String role) {

        return jwtService.generateToken(username, role);
    }

    // Validate authenticated JWT
    @GetMapping("/validate")
    public String validate(Authentication authentication) {

        return "JWT Valid! Authenticated User: "
                + authentication.getName()
                + " | Role: "
                + authentication.getAuthorities();
    }
}
