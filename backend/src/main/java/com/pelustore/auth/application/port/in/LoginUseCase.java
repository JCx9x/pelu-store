package com.pelustore.auth.application.port.in;

public interface LoginUseCase {

    LoginResult login(String email, String password);

    record LoginResult(String token, String email, String role) {}
}
