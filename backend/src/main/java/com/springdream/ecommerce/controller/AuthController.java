package com.springdream.ecommerce.controller;

import com.springdream.ecommerce.dto.AuthResponse;
import com.springdream.ecommerce.dto.LoginRequest;
import com.springdream.ecommerce.dto.RegisterRequest;
import com.springdream.ecommerce.dto.TokenPair;
import com.springdream.ecommerce.entity.User;
import com.springdream.ecommerce.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication management API")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        try {
            TokenPair tokens = authService.registerWithTokens(request);
            User user = authService.getUserByUsername(request.getUsername());
            
            ResponseCookie refreshTokenCookie = ResponseCookie.from("refreshToken", tokens.getRefreshToken())
                    .httpOnly(true)
                    .secure(true)
                    .sameSite("Strict")
                    .maxAge(7 * 24 * 60 * 60) // 7 days
                    .path("/")
                    .build();
            
            AuthResponse response = new AuthResponse(tokens.getAccessToken(), user.getUsername(), user.getEmail(), user.getRole().name());
            
            return ResponseEntity.status(HttpStatus.CREATED)
                    .header(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString())
                    .body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    @Operation(summary = "Login user")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        try {
            TokenPair tokens = authService.loginWithTokens(request);
            User user = authService.getUserByUsername(request.getUsername());
            
            ResponseCookie refreshTokenCookie = ResponseCookie.from("refreshToken", tokens.getRefreshToken())
                    .httpOnly(true)
                    .secure(true)
                    .sameSite("Strict")
                    .maxAge(7 * 24 * 60 * 60) // 7 days
                    .path("/")
                    .build();
            
            AuthResponse response = new AuthResponse(tokens.getAccessToken(), user.getUsername(), user.getEmail(), user.getRole().name());
            
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString())
                    .body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh access token")
    public ResponseEntity<AuthResponse> refresh(@CookieValue("refreshToken") String refreshToken) {
        try {
            String username = authService.getUsernameFromRefreshToken(refreshToken);
            User user = authService.getUserByUsername(username);
            TokenPair newTokens = authService.refreshTokens(refreshToken);
            
            ResponseCookie refreshTokenCookie = ResponseCookie.from("refreshToken", newTokens.getRefreshToken())
                    .httpOnly(true)
                    .secure(true)
                    .sameSite("Strict")
                    .maxAge(7 * 24 * 60 * 60) // 7 days
                    .path("/")
                    .build();
            
            AuthResponse response = new AuthResponse(newTokens.getAccessToken(), user.getUsername(), user.getEmail(), user.getRole().name());
            
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString())
                    .body(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout user")
    public ResponseEntity<Void> logout() {
        ResponseCookie refreshTokenCookie = ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(true)
                .sameSite("Strict")
                .maxAge(0)
                .path("/")
                .build();
        
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, refreshTokenCookie.toString())
                .build();
    }
}