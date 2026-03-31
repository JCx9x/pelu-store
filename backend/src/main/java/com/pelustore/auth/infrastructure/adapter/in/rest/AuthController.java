package com.pelustore.auth.infrastructure.adapter.in.rest;

import com.pelustore.auth.application.port.in.LoginUseCase;
import com.pelustore.auth.infrastructure.adapter.in.rest.dto.LoginRequest;
import com.pelustore.auth.infrastructure.adapter.in.rest.dto.LoginResponse;
import com.pelustore.user.application.port.in.RegisterUserUseCase;
import com.pelustore.user.domain.model.User;
import com.pelustore.user.infrastructure.adapter.in.rest.dto.RegisterUserRequest;
import com.pelustore.user.infrastructure.adapter.in.rest.dto.UserResponse;
import com.pelustore.user.infrastructure.adapter.in.rest.mapper.UserRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final LoginUseCase loginUseCase;
    private final RegisterUserUseCase registerUserUseCase;
    private final UserRestMapper userRestMapper;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginUseCase.LoginResult result = loginUseCase.login(request.email(), request.password());
        return ResponseEntity.ok(new LoginResponse(result.token(), result.email(), result.role()));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
        RegisterUserUseCase.RegisterUserCommand command = new RegisterUserUseCase.RegisterUserCommand(
                request.firstName(),
                request.lastName(),
                request.email(),
                request.password(),
                "CUSTOMER"
        );
        User user = registerUserUseCase.register(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(userRestMapper.toResponse(user));
    }
}
