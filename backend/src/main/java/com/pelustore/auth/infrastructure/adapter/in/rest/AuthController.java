package com.pelustore.auth.infrastructure.adapter.in.rest;

import com.pelustore.auth.application.port.in.AccountVerificationUseCase;
import com.pelustore.auth.application.port.in.LoginUseCase;
import com.pelustore.auth.application.port.in.PasswordRecoveryUseCase;
import com.pelustore.auth.infrastructure.adapter.in.rest.dto.LoginRequest;
import com.pelustore.auth.infrastructure.adapter.in.rest.dto.LoginResponse;
import com.pelustore.auth.infrastructure.adapter.in.rest.dto.EmailRequest;
import com.pelustore.auth.infrastructure.adapter.in.rest.dto.MessageResponse;
import com.pelustore.auth.infrastructure.adapter.in.rest.dto.ResetPasswordRequest;
import com.pelustore.user.application.port.in.RegisterUserUseCase;
import com.pelustore.user.domain.model.User;
import com.pelustore.user.infrastructure.adapter.in.rest.dto.RegisterUserRequest;
import com.pelustore.user.infrastructure.adapter.in.rest.dto.UserResponse;
import com.pelustore.user.infrastructure.adapter.in.rest.mapper.UserRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final LoginUseCase loginUseCase;
    private final RegisterUserUseCase registerUserUseCase;
    private final AccountVerificationUseCase accountVerificationUseCase;
    private final PasswordRecoveryUseCase passwordRecoveryUseCase;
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
        accountVerificationUseCase.sendVerificationEmail(user.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(userRestMapper.toResponse(user));
    }

    @GetMapping("/verify-email")
    public ResponseEntity<MessageResponse> verifyEmail(@RequestParam String token) {
        accountVerificationUseCase.verifyEmail(token);
        return ResponseEntity.ok(new MessageResponse("Cuenta verificada correctamente"));
    }

    @PostMapping("/verify-email/resend")
    public ResponseEntity<MessageResponse> resendVerificationEmail(@Valid @RequestBody EmailRequest request) {
        accountVerificationUseCase.sendVerificationEmail(request.email());
        return ResponseEntity.ok(new MessageResponse("Si la cuenta existe, se ha enviado un correo de verificación"));
    }

    @PostMapping("/password/forgot")
    public ResponseEntity<MessageResponse> requestPasswordReset(@Valid @RequestBody EmailRequest request) {
        passwordRecoveryUseCase.requestPasswordReset(request.email());
        return ResponseEntity.ok(new MessageResponse("Si la cuenta existe, se ha enviado un correo de recuperación"));
    }

    @PostMapping("/password/reset")
    public ResponseEntity<MessageResponse> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        passwordRecoveryUseCase.resetPassword(request.token(), request.newPassword());
        return ResponseEntity.ok(new MessageResponse("Contraseña actualizada correctamente"));
    }
}
