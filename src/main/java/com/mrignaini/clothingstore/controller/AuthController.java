package com.mrignaini.clothingstore.controller;

import com.mrignaini.clothingstore.dto.AuthResponse;
import com.mrignaini.clothingstore.dto.LoginRequest;
import com.mrignaini.clothingstore.dto.RegisterRequest;
import com.mrignaini.clothingstore.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    // Constructor Injection
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ===================== REGISTER =====================
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody RegisterRequest request
    ) {
        authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AuthResponse("User registered successfully"));
    }

    // ===================== LOGIN =====================
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request
    ) {
        authService.login(request);

        return ResponseEntity.ok(
                new AuthResponse("Login successful")
        );
    }
}
