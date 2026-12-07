package com.example.server.model.payload.request;

import com.example.server.constant.ErrorMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record MovieRequest(
    @NotBlank(message = ErrorMessages.FIELD_REQUIRED)
    String title,

    String description,

    @Positive(message = ErrorMessages.INVALID_RELEASE_YEAR)
    Integer releaseYear,

    String genre,

    String director,

    @Positive(message = ErrorMessages.INVALID_DURATION)
    Integer durationMinutes
) {
}
