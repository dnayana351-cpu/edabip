package com.company.edabip.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.company.edabip.dto.JwtResponseDTO;
import com.company.edabip.dto.LoginRequestDTO;
import com.company.edabip.dto.RegisterRequestDTO;
import com.company.edabip.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequestDTO request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public JwtResponseDTO login(
            @RequestBody LoginRequestDTO request) {

        return authService.login(request);
    }

}