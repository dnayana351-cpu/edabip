package com.company.edabip.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.company.edabip.audit.AuditLogService;
import com.company.edabip.dto.JwtResponseDTO;
import com.company.edabip.dto.LoginRequestDTO;
import com.company.edabip.dto.RegisterRequestDTO;
import com.company.edabip.entity.Role;
import com.company.edabip.entity.User;
import com.company.edabip.repository.RoleRepository;
import com.company.edabip.repository.UserRepository;
import com.company.edabip.security.JwtUtil;
import com.company.edabip.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private AuditLogService auditLogService;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public String register(RegisterRequestDTO request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            return "Username already exists";
        }

        Optional<Role> optionalRole = roleRepository.findById(request.getRoleId());

        if (optionalRole.isEmpty()) {
            return "Role not found";
        }

        User user = new User();

        user.setUsername(request.getUsername());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(optionalRole.get());

        userRepository.save(user);

        return "User Registered Successfully";
    }

    @Override
    public JwtResponseDTO login(LoginRequestDTO request) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            // SUCCESS AUDIT
            auditLogService.log(
                    request.getUsername(),
                    "LOGIN_SUCCESS",
                    "/api/auth/login"
            );

        } catch (Exception e) {

            // FAILED AUDIT
            auditLogService.log(
                    request.getUsername(),
                    "LOGIN_FAILED",
                    "/api/auth/login"
            );

            throw new RuntimeException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(request.getUsername());

        return new JwtResponseDTO(token);
    }
    

}