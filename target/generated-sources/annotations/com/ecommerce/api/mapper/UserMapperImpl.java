package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.UserRequest;
import com.ecommerce.api.dto.UserResponse;
import com.ecommerce.api.model.User;
import java.time.OffsetDateTime;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-22T00:17:53+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserRequest request) {
        if ( request == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.email( request.email() );
        user.fullName( request.fullName() );
        user.role( request.role() );

        return user.build();
    }

    @Override
    public UserResponse toResponse(User user) {
        if ( user == null ) {
            return null;
        }

        UUID id = null;
        String email = null;
        String fullName = null;
        String role = null;
        OffsetDateTime createdAt = null;

        id = user.getId();
        email = user.getEmail();
        fullName = user.getFullName();
        role = user.getRole();
        createdAt = user.getCreatedAt();

        UserResponse userResponse = new UserResponse( id, email, fullName, role, createdAt );

        return userResponse;
    }
}
