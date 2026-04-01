package com.pelustore.auth.application.port.in;

public interface AccountVerificationUseCase {

    void sendVerificationEmail(String email);

    void verifyEmail(String token);
}
