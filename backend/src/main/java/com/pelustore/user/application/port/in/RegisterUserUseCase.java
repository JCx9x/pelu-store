package com.pelustore.user.application.port.in;

import com.pelustore.user.domain.model.User;

public interface RegisterUserUseCase {

    User register(RegisterUserCommand command);

    record RegisterUserCommand(
            String firstName,
            String lastName,
            String email,
            String password,
            String role
    ) {}
}
