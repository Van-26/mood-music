package com.moodmusic.controller;

import com.moodmusic.dto.AuthResponse;
import com.moodmusic.dto.LoginRequest;
import com.moodmusic.dto.RegisterRequest;
import com.moodmusic.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(
        name = "Authentication",
        description = "Endpoints for user registration and JWT authentication."
)
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Register a new user
    @Operation (
        summary = "Register a new user",
        description = "Creates a new user account using an email address and password."
    )
    @ApiResponse(responseCode = "200", description = "Registration Successful")
    @ApiResponse(responseCode = "400", description = "Invalid Registration Request")
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @RequestBody RegisterRequest request) {

        authService.register(
                request.email,
                request.password
        );

        return ResponseEntity.ok(
                new AuthResponse("Registration Successful", null)
        );
    }


    // Login user and return JWT token
    @Operation(
        summary = "Authenticate a user",
        description = "Validates the user's credentials and returns a JWT token that can be used to access protected endpoints."
    )
    @ApiResponse(responseCode = "200", description = "Login Successful")
    @ApiResponse(responseCode = "401", description = "Invalid Email or Password")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        String token = authService.login(
                request.email,
                request.password
        );

        return ResponseEntity.ok(
                new AuthResponse("Login Successful", token)
        );
    }
}