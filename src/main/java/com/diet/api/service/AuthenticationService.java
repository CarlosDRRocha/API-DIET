package com.diet.api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationService(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean authenticate(String email, String senha) {
        return userService.findByEmail(email)
                .map(user -> passwordEncoder.matches(senha, user.getSenha()))
                .orElse(false);
    }
}
