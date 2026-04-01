package com.pelustore.auth.domain.exception;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;

public class InvalidOrExpiredTokenException extends BusinessRuleViolationException {

    public InvalidOrExpiredTokenException() {
        super("El token no es válido o ha expirado");
    }
}
