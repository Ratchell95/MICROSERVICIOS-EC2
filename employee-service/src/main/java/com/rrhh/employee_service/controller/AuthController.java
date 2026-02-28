package com.rrhh.employee_service.controller;

import com.rrhh.employee_service.dto.LoginRequest;
import com.rrhh.employee_service.dto.LoginResponse;
import com.rrhh.employee_service.security.JwtUserDetails;
import com.rrhh.employee_service.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authManager, JwtUtil jwtUtil) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(), request.password()
                )
        );

        JwtUserDetails userDetails = (JwtUserDetails) auth.getPrincipal();
        String token = jwtUtil.generateToken(userDetails.getUsername(), userDetails.getRole());

        return ResponseEntity.ok(
                new LoginResponse(token, userDetails.getUsername(), userDetails.getRole())
        );
    }
}