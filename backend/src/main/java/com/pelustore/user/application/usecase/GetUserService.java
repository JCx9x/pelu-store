package com.pelustore.user.application.usecase;

import com.pelustore.user.application.port.in.GetUserUseCase;
import com.pelustore.user.application.port.out.UserRepositoryPort;
import com.pelustore.user.domain.exception.UserNotFoundException;
import com.pelustore.user.domain.model.User;

import java.util.UUID;

public class GetUserService implements GetUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    public GetUserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User getById(UUID id) {
        return userRepositoryPort.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Override
    public User getByEmail(String email) {
        return userRepositoryPort.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }
}
