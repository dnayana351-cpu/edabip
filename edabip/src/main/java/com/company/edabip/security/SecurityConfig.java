package com.company.edabip.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // PUBLIC APIs
                        .requestMatchers(
                                "/api/auth/**")
                        .permitAll()

                        // EMPLOYEE VIEW OWN PROFILE
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/employees/me")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "EMPLOYEE")

                        // MANAGER + ADMIN VIEW APIs
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/employees/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/departments/**")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER")

                        // ADMIN ONLY EMPLOYEE CRUD
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/employees/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/employees/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/employees/**")
                        .hasRole("ADMIN")

                        // ADMIN ONLY DEPARTMENT CRUD
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/departments/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/departments/**")
                        .hasRole("ADMIN")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/departments/**")
                        .hasRole("ADMIN")
                        
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/projects/my")
                        .hasAnyRole(
                                "ADMIN",
                                "MANAGER",
                                "EMPLOYEE")

                        .requestMatchers("/api/projects/**")
                        .hasAnyRole("ADMIN", "MANAGER")
                     

                     // EMPLOYEE APIs
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/tasks/my")
                        .hasRole("EMPLOYEE")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/tasks/status/**")
                        .hasRole("EMPLOYEE")

                        // ADMIN + MANAGER APIs
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/tasks")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/tasks/*")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/tasks")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/tasks/*")
                        .hasAnyRole("ADMIN", "MANAGER")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/tasks/*")
                        .hasRole("ADMIN")
                        
                        .requestMatchers("/api/analytics/**").hasAnyRole("ADMIN", "MANAGER")
                        
                        .requestMatchers("/api/reports/**").hasRole("ADMIN")
                        .requestMatchers("/api/audit/**").hasRole("ADMIN")
                        
                        .anyRequest()
                        .authenticated()
                );

        http.addFilterBefore(
                jwtFilter,
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}