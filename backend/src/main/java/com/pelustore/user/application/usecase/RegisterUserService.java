package com.pelustore.user.application.usecase;

import com.pelustore.user.application.port.in.RegisterUserUseCase;
import com.pelustore.user.application.port.out.UserRepositoryPort;
import com.pelustore.user.domain.exception.UserAlreadyExistsException;
import com.pelustore.user.domain.model.User;
import com.pelustore.user.domain.model.UserRole;
import org.springframework.security.crypto.password.PasswordEncoder;

public class RegisterUserService implements RegisterUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserService(UserRepositoryPort userRepositoryPort, PasswordEncoder passwordEncoder) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(RegisterUserCommand command) {
        if (userRepositoryPort.existsByEmail(command.email())) {
            throw new UserAlreadyExistsException(command.email());
        }

        UserRole role = parseRole(command.role());
        String encodedPassword = passwordEncoder.encode(command.password());

        User user = User.create(command.firstName(), command.lastName(), command.email(), encodedPassword, role);
        return userRepositoryPort.save(user);
    }

    private UserRole parseRole(String role) {
        if (role == null || role.isBlank()) return UserRole.CUSTOMER;
        try {
            return UserRole.valueOf(role.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UserRole.CUSTOMER;
        }
    }
}
