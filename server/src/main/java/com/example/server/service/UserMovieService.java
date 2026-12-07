package com.example.server.service;

import com.example.server.model.entity.MovieListType;
import com.example.server.model.payload.request.AddMovieToListRequest;
import com.example.server.model.payload.response.UserMovieResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserMovieService {

    UserMovieResponse addMovieToList(String username, AddMovieToListRequest request);

    void removeMovieFromList(String username, Long movieId, MovieListType listType);

    UserMovieResponse moveMovieToList(String username, Long movieId, MovieListType currentListType, MovieListType newListType);

    Page<UserMovieResponse> getUserMovieList(String username, MovieListType listType, Pageable pageable);
}
