package com.pelustore.user.infrastructure.adapter.out.persistence.mapper;

import com.pelustore.user.domain.model.Address;
import com.pelustore.user.domain.model.User;
import com.pelustore.user.domain.model.UserRole;
import com.pelustore.user.infrastructure.adapter.out.persistence.UserJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserPersistenceMapper {

    @Mapping(target = "role", expression = "java(toRole(entity.getRole()))")
    @Mapping(target = "address", expression = "java(toAddress(entity))")
    @Mapping(target = "emailVerified", source = "emailVerified")
    User toDomain(UserJpaEntity entity);

    @Mapping(target = "role", expression = "java(domain.getRole().name())")
    @Mapping(target = "street", expression = "java(domain.getAddress() != null ? domain.getAddress().street() : null)")
    @Mapping(target = "city", expression = "java(domain.getAddress() != null ? domain.getAddress().city() : null)")
    @Mapping(target = "postalCode", expression = "java(domain.getAddress() != null ? domain.getAddress().postalCode() : null)")
    @Mapping(target = "country", expression = "java(domain.getAddress() != null ? domain.getAddress().country() : null)")
    @Mapping(target = "emailVerified", expression = "java(domain.isEmailVerified())")
    UserJpaEntity toEntity(User domain);

    default String toRoleString(UserRole role) {
        return role == null ? null : role.name();
    }

    default UserRole toRole(String role) {
        return role == null ? null : UserRole.valueOf(role);
    }

    default Address toAddress(UserJpaEntity entity) {
        if (entity.getStreet() == null) return null;
        return new Address(entity.getStreet(), entity.getCity(), entity.getPostalCode(), entity.getCountry());
    }
}
