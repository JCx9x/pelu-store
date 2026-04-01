package com.pelustore.auth.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountTokenJpaRepository extends JpaRepository<AccountTokenJpaEntity, UUID> {

    Optional<AccountTokenJpaEntity> findByTypeAndTokenHashAndUsedAtIsNull(String type, String tokenHash);

    List<AccountTokenJpaEntity> findByEmailAndTypeAndUsedAtIsNull(String email, String type);
}
