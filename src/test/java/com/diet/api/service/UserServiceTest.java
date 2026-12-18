package com.diet.api.service;

import com.diet.api.model.User;
import com.diet.api.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UserServiceTest {

    private UserRepository repository;
    private PasswordEncoder encoder;
    private UserService service;

    @BeforeEach
    void setUp() {
        repository = mock(UserRepository.class);
        encoder = new BCryptPasswordEncoder();
        service = new UserService(repository, encoder);
        when(repository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));
    }

    @Test
    void registerHashesPassword() {
        service.registerUser("Ana", "ana@example.com", "segredo123",
                LocalDateTime.of(1990, 1, 1, 0, 0), User.Role.MEMBER);
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(repository).save(captor.capture());
        assertNotEquals("segredo123", captor.getValue().getSenha());
        assertTrue(encoder.matches("segredo123", captor.getValue().getSenha()));
        assertEquals(User.Role.MEMBER, captor.getValue().getRole());
    }

    @Test
    void authenticateUserAcceptsCorrectPasswordOnly() {
        User user = new User();
        user.setEmail("ana@example.com");
        user.setSenha(encoder.encode("segredo123"));
        when(repository.findByEmail("ana@example.com")).thenReturn(Optional.of(user));

        assertTrue(service.authenticateUser("ana@example.com", "segredo123").isPresent());
        assertTrue(service.authenticateUser("ana@example.com", "errada").isEmpty());
        assertTrue(service.authenticateUser("ninguem@example.com", "segredo123").isEmpty());
    }
}
