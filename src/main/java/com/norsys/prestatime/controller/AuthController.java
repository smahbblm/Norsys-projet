package com.norsys.prestatime.controller;

import com.norsys.prestatime.dto.AuthResponse;
import com.norsys.prestatime.dto.LoginRequest;
import com.norsys.prestatime.dto.RegisterRequest;
import com.norsys.prestatime.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AuthService authService = null;

    //  Endpoint pour l’inscription
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    //Endpoint pour la connexion
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }}