package com.example.server.model.payload.request;

import com.example.server.constant.ErrorMessages;
import com.example.server.model.entity.Role;
import jakarta.validation.constraints.NotNull;

public record UpdateUserRoleRequest(
    @NotNull(message = ErrorMessages.FIELD_REQUIRED)
    Role role
) {
}
