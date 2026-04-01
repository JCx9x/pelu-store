package com.pelustore.auth.domain.exception;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;

public class AccountNotVerifiedException extends BusinessRuleViolationException {

    public AccountNotVerifiedException() {
        super("Debes verificar tu cuenta antes de iniciar sesión");
    }
}
