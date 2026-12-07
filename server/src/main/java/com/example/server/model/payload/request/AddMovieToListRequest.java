package com.example.server.model.payload.request;

import com.example.server.constant.ErrorMessages;
import com.example.server.model.entity.MovieListType;
import jakarta.validation.constraints.NotNull;

public record AddMovieToListRequest(
    @NotNull(message = ErrorMessages.FIELD_REQUIRED)
    Long movieId,

    @NotNull(message = ErrorMessages.FIELD_REQUIRED)
    MovieListType listType
) {
}
