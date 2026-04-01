package com.pelustore.user.infrastructure.adapter.out.persistence.mapper;

import com.pelustore.user.domain.model.Address;
import com.pelustore.user.domain.model.User;
import com.pelustore.user.domain.model.UserRole;
import com.pelustore.user.infrastructure.adapter.out.persistence.UserJpaEntity;
import java.time.LocalDateTime;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-01T13:42:42+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Ubuntu)"
)
@Component
public class UserPersistenceMapperImpl implements UserPersistenceMapper {

    @Override
    public User toDomain(UserJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        boolean emailVerified = false;
        UUID id = null;
        String firstName = null;
        String lastName = null;
        String email = null;
        String password = null;
        boolean active = false;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        emailVerified = entity.isEmailVerified();
        id = entity.getId();
        firstName = entity.getFirstName();
        lastName = entity.getLastName();
        email = entity.getEmail();
        password = entity.getPassword();
        active = entity.isActive();
        createdAt = entity.getCreatedAt();
        updatedAt = entity.getUpdatedAt();

        UserRole role = toRole(entity.getRole());
        Address address = toAddress(entity);

        User user = new User( id, firstName, lastName, email, password, role, address, active, emailVerified, createdAt, updatedAt );

        return user;
    }

    @Override
    public UserJpaEntity toEntity(User domain) {
        if ( domain == null ) {
            return null;
        }

        UserJpaEntity userJpaEntity = new UserJpaEntity();

        userJpaEntity.setId( domain.getId() );
        userJpaEntity.setFirstName( domain.getFirstName() );
        userJpaEntity.setLastName( domain.getLastName() );
        userJpaEntity.setEmail( domain.getEmail() );
        userJpaEntity.setPassword( domain.getPassword() );
        userJpaEntity.setActive( domain.isActive() );
        userJpaEntity.setCreatedAt( domain.getCreatedAt() );
        userJpaEntity.setUpdatedAt( domain.getUpdatedAt() );

        userJpaEntity.setRole( domain.getRole().name() );
        userJpaEntity.setStreet( domain.getAddress() != null ? domain.getAddress().street() : null );
        userJpaEntity.setCity( domain.getAddress() != null ? domain.getAddress().city() : null );
        userJpaEntity.setPostalCode( domain.getAddress() != null ? domain.getAddress().postalCode() : null );
        userJpaEntity.setCountry( domain.getAddress() != null ? domain.getAddress().country() : null );
        userJpaEntity.setEmailVerified( domain.isEmailVerified() );

        return userJpaEntity;
    }
}
