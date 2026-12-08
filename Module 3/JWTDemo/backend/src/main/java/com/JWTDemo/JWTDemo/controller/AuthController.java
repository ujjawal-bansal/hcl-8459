package com.JWTDemo.JWTDemo.controller;

import com.JWTDemo.JWTDemo.entity.User;
import com.JWTDemo.JWTDemo.repository.UserRepository;
import com.JWTDemo.JWTDemo.service.JwtService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("api/v1/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody AuthRequest req) {
        if (userRepository.findByUsername(req.username()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "username is already in use"));
        }

        String encodedPassword = passwordEncoder.encode(req.password());
        userRepository.save(new User(req.username(), encodedPassword));
        String token = jwtService.createToken(req.username());
        return ResponseEntity.ok(Map.of("username", req.username(), "token", token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody AuthRequest req) {
        var user = userRepository.findByUsername(req.username());
        if (user.isEmpty() || !passwordEncoder.matches(req.password(), user.get().getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "invalid username or password"));
        }

        String token = jwtService.createToken(req.username());
        return ResponseEntity.ok(Map.of("username", req.username(), "token", token));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {
        return ResponseEntity.ok(Map.of("username", authentication.getName()));
    }

    public record AuthRequest(String username, String password) {
    }
}