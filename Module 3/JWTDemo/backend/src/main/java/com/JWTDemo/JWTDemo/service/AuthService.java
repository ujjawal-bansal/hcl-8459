package com.JWTDemo.JWTDemo.service;

import com.JWTDemo.JWTDemo.entity.User;
import com.JWTDemo.JWTDemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public Optional<String> register(String username, String password) {
        if (users.findByUsername(username).isPresent()) {
            return Optional.empty();
        }
        users.save(new User(username, passwordEncoder.encode(password)));
        return Optional.of(jwtService.createToken(username));
    }

    public Optional<String> login(String username, String password) {
        return users.findByUsername(username)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .map(user -> jwtService.createToken(username));
    }
}
