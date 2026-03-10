package com.polytech.commandes.CommandesApplication.controller;

import com.polytech.commandes.CommandesApplication.config.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        String username = request.get("username");

        String token = jwtUtil.generateToken(username);

        return Map.of("token", token);
    }
}