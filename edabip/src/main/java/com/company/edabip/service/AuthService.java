package com.company.edabip.service;

import com.company.edabip.dto.JwtResponseDTO;
import com.company.edabip.dto.LoginRequestDTO;
import com.company.edabip.dto.RegisterRequestDTO;

public interface AuthService {

    String register(RegisterRequestDTO request);

    JwtResponseDTO login(LoginRequestDTO request);

}