package com.pelustore.auth.domain.exception;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;

public class UnauthorizedException extends BusinessRuleViolationException {

    public UnauthorizedException() {
        super("Credenciales inválidas");
    }
}
