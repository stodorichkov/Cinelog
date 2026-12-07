package com.example.server.model.payload.response;

import com.example.server.model.entity.MovieListType;

public record UserMovieResponse(
        Long id,
        MovieResponse movie,
        MovieListType listType
) {
}
