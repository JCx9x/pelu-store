package com.pelustore.user.domain.exception;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;

public class UserAlreadyExistsException extends BusinessRuleViolationException {

    public UserAlreadyExistsException(String email) {
        super("Ya existe un usuario con el email: " + email);
    }
}
