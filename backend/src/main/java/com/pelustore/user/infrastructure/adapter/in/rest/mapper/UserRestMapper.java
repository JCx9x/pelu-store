package com.pelustore.user.infrastructure.adapter.in.rest.mapper;

import com.pelustore.user.domain.model.User;
import com.pelustore.user.infrastructure.adapter.in.rest.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserRestMapper {

    @Mapping(target = "role", expression = "java(user.getRole().name())")
    @Mapping(target = "street", expression = "java(user.getAddress() != null ? user.getAddress().street() : null)")
    @Mapping(target = "city", expression = "java(user.getAddress() != null ? user.getAddress().city() : null)")
    @Mapping(target = "postalCode", expression = "java(user.getAddress() != null ? user.getAddress().postalCode() : null)")
    @Mapping(target = "country", expression = "java(user.getAddress() != null ? user.getAddress().country() : null)")
    UserResponse toResponse(User user);
}
