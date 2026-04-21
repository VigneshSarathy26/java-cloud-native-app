package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.UserRequest;
import com.ecommerce.api.dto.UserResponse;
import com.ecommerce.api.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserRequest request);
    UserResponse toResponse(User user);
}
