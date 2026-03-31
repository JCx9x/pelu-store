package com.pelustore.user.application.port.in;

import com.pelustore.user.domain.model.Address;
import com.pelustore.user.domain.model.User;

import java.util.UUID;

public interface UpdateUserUseCase {

    User update(UUID id, UpdateUserCommand command);

    record UpdateUserCommand(
            String firstName,
            String lastName,
            Address address
    ) {}
}
