package com.pelustore.auth.application.port.out;

import com.pelustore.auth.domain.model.AuthTokenType;

import java.time.Duration;
import java.util.Optional;

public interface AccountTokenRepositoryPort {

    String createToken(String email, AuthTokenType type, Duration ttl);

    Optional<String> consumeTokenAndGetEmail(String token, AuthTokenType type);

    void invalidateActiveTokens(String email, AuthTokenType type);
}
