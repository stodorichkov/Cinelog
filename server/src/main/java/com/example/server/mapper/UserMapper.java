package com.example.server.mapper;

import com.example.server.model.entity.User;
import com.example.server.model.payload.response.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponse(User user);
}
