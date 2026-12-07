package com.example.server.model.payload.request;

import com.example.server.constant.ErrorMessages;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
    @NotBlank(message = ErrorMessages.FIELD_REQUIRED)
    String username,

    @NotBlank(message = ErrorMessages.FIELD_REQUIRED)
    String password
) {
}
