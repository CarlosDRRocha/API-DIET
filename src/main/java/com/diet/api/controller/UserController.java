package com.diet.api.controller;

import com.diet.api.model.User;
import com.diet.api.service.AuthenticationService;
import com.diet.api.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "Registration and authentication")
public class UserController {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final UserService userService;
    private final AuthenticationService authenticationService;

    public UserController(UserService userService, AuthenticationService authenticationService) {
        this.userService = userService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Register a new user")
    public UserResponse register(@Valid @RequestBody UserRegistrationRequest request) {
        LocalDateTime dataNascimento = LocalDateTime.parse(request.dataNascimento(), FORMATTER);
        User user = userService.registerUser(
                request.nome(), request.email(), request.senha(),
                dataNascimento, User.Role.MEMBER);
        return UserResponse.from(user);
    }

    @PostMapping("/login")
    @Operation(summary = "Check credentials (returns true when they match)")
    public boolean login(@Valid @RequestBody UserLoginRequest request) {
        return authenticationService.authenticate(request.email(), request.senha());
    }

    public record UserRegistrationRequest(
            @NotBlank String nome,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 6) String senha,
            @NotBlank String dataNascimento) {
    }

    public record UserLoginRequest(
            @NotBlank @Email String email,
            @NotBlank String senha,
            String dataNascimento) {
    }

    /** Public view of a user: never exposes the password hash. */
    public record UserResponse(Long id, String nome, String email,
                               User.Role role, LocalDateTime dataNascimento,
                               LocalDateTime createdAt) {
        static UserResponse from(User user) {
            return new UserResponse(user.getId(), user.getNome(), user.getEmail(),
                    user.getRole(), user.getDataNascimento(), user.getCreatedAt());
        }
    }
}
