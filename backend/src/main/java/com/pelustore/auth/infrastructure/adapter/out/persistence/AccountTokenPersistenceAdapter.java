package com.pelustore.auth.infrastructure.adapter.out.persistence;

import com.pelustore.auth.application.port.out.AccountTokenRepositoryPort;
import com.pelustore.auth.domain.model.AuthTokenType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AccountTokenPersistenceAdapter implements AccountTokenRepositoryPort {

    private final AccountTokenJpaRepository repository;
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    @Override
    @Transactional
    public String createToken(String email, AuthTokenType type, Duration ttl) {
        String rawToken = generateToken();

        AccountTokenJpaEntity entity = new AccountTokenJpaEntity();
        entity.setEmail(email);
        entity.setType(type.name());
        entity.setTokenHash(hashToken(rawToken));
        entity.setExpiresAt(LocalDateTime.now().plus(ttl));

        repository.save(entity);
        return rawToken;
    }

    @Override
    @Transactional
    public Optional<String> consumeTokenAndGetEmail(String token, AuthTokenType type) {
        String tokenHash = hashToken(token);
        Optional<AccountTokenJpaEntity> tokenOpt = repository.findByTypeAndTokenHashAndUsedAtIsNull(type.name(), tokenHash);

        if (tokenOpt.isEmpty()) {
            return Optional.empty();
        }

        AccountTokenJpaEntity entity = tokenOpt.get();
        if (entity.getExpiresAt().isBefore(LocalDateTime.now())) {
            return Optional.empty();
        }

        entity.setUsedAt(LocalDateTime.now());
        repository.save(entity);

        return Optional.of(entity.getEmail());
    }

    @Override
    @Transactional
    public void invalidateActiveTokens(String email, AuthTokenType type) {
        repository.findByEmailAndTypeAndUsedAtIsNull(email, type.name())
                .forEach(token -> {
                    token.setUsedAt(LocalDateTime.now());
                    repository.save(token);
                });
    }

    private String generateToken() {
        byte[] bytes = new byte[32];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(token.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No se pudo calcular el hash del token", e);
        }
    }
}
