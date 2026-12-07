package com.example.server.mapper;

import com.example.server.model.entity.Movie;
import com.example.server.model.payload.request.MovieRequest;
import com.example.server.model.payload.response.MovieResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    MovieResponse toResponse(Movie movie);

    Movie toEntity(MovieRequest request);

    void updateEntity(MovieRequest request, @MappingTarget Movie movie);
}
