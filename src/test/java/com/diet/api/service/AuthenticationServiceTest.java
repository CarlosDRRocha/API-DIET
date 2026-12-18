package com.diet.api.service;

import com.diet.api.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AuthenticationServiceTest {

    @Test
    void loginMatchesRegisteredPassword() {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        User user = new User();
        user.setEmail("ana@example.com");
        user.setSenha(encoder.encode("segredo123"));
        user.setDataNascimento(LocalDateTime.of(1990, 1, 1, 0, 0));

        UserService userService = mock(UserService.class);
        when(userService.findByEmail("ana@example.com")).thenReturn(Optional.of(user));
        AuthenticationService auth = new AuthenticationService(userService, encoder);

        assertTrue(auth.authenticate("ana@example.com", "segredo123"));
        assertFalse(auth.authenticate("ana@example.com", "outra-senha"));
        assertFalse(auth.authenticate("ninguem@example.com", "segredo123"));
    }
}
