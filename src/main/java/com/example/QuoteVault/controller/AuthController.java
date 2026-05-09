package com.example.QuoteVault.controller;
import com.example.QuoteVault.dto.AuthResponse;
import com.example.QuoteVault.dto.LoginRequest;
import com.example.QuoteVault.dto.RegisterRequest;
import com.example.QuoteVault.entity.User;
import com.example.QuoteVault.repository.UserRepository;
import com.example.QuoteVault.service.AuthService;
import com.example.QuoteVault.service.JwtService;
import io.jsonwebtoken.Jwt;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthController(AuthService authService , UserRepository userRepository , JwtService jwtService) {
        this.authService = authService;
        this.userRepository= userRepository;
        this.jwtService = jwtService;
    }


    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
    }

    @GetMapping("/me")
    public User getCurrentUser(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.substring(7);
        String email = jwtService.extractUsername(token);
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}