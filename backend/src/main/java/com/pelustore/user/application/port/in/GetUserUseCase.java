package com.pelustore.user.application.port.in;

import com.pelustore.user.domain.model.User;

import java.util.UUID;

public interface GetUserUseCase {

    User getById(UUID id);

    User getByEmail(String email);
}
