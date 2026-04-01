package com.pelustore.auth.application.port.in;

public interface PasswordRecoveryUseCase {

    void requestPasswordReset(String email);

    void resetPassword(String token, String newPassword);
}
