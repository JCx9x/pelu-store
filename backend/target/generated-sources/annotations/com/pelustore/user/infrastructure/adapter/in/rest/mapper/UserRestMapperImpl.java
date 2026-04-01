package com.pelustore.user.infrastructure.adapter.in.rest.mapper;

import com.pelustore.user.domain.model.User;
import com.pelustore.user.infrastructure.adapter.in.rest.dto.UserResponse;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-01T13:42:42+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Ubuntu)"
)
@Component
public class UserRestMapperImpl implements UserRestMapper {

    @Override
    public UserResponse toResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UUID id = null;
        String firstName = null;
        String lastName = null;
        String email = null;

        id = user.getId();
        firstName = user.getFirstName();
        lastName = user.getLastName();
        email = user.getEmail();

        String role = user.getRole().name();
        String street = user.getAddress() != null ? user.getAddress().street() : null;
        String city = user.getAddress() != null ? user.getAddress().city() : null;
        String postalCode = user.getAddress() != null ? user.getAddress().postalCode() : null;
        String country = user.getAddress() != null ? user.getAddress().country() : null;

        UserResponse userResponse = new UserResponse( id, firstName, lastName, email, role, street, city, postalCode, country );

        return userResponse;
    }
}
