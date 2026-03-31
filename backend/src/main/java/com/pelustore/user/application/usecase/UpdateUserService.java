package com.pelustore.user.application.usecase;

import com.pelustore.user.application.port.in.UpdateUserUseCase;
import com.pelustore.user.application.port.out.UserRepositoryPort;
import com.pelustore.user.domain.exception.UserNotFoundException;
import com.pelustore.user.domain.model.User;

import java.util.UUID;

public class UpdateUserService implements UpdateUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public UpdateUserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User update(UUID id, UpdateUserCommand command) {
        User user = userRepositoryPort.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        user.updateProfile(command.firstName(), command.lastName(), command.address());
        return userRepositoryPort.save(user);
    }
}
