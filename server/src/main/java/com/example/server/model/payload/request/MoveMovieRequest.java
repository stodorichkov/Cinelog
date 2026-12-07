package com.example.server.model.payload.request;

import com.example.server.constant.ErrorMessages;
import com.example.server.model.entity.MovieListType;
import jakarta.validation.constraints.NotNull;

public record MoveMovieRequest(
    @NotNull(message = ErrorMessages.FIELD_REQUIRED)
    MovieListType newListType
) {
}
