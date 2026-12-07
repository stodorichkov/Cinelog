package com.example.server.model.payload.response;

public record MovieResponse(
        Long id,
        String title,
        String description,
        Integer releaseYear,
        String genre,
        String director,
        Integer durationMinutes
) {
}
