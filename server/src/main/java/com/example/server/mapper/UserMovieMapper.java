package com.example.server.mapper;

import com.example.server.model.entity.UserMovie;
import com.example.server.model.payload.response.UserMovieResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = MovieMapper.class)
public interface UserMovieMapper {

    UserMovieResponse toResponse(UserMovie userMovie);
}
