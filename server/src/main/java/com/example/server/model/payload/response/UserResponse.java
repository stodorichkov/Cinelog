package com.example.server.model.payload.response;

import com.example.server.model.entity.Role;

public record UserResponse(
        Long id,
        String username,
        Role role
) {
}
