package com.example.server.controller;

import com.example.server.model.entity.MovieListType;
import com.example.server.model.payload.request.AddMovieToListRequest;
import com.example.server.model.payload.request.MoveMovieRequest;
import com.example.server.model.payload.response.UserMovieResponse;
import com.example.server.service.UserMovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movie-lists")
@RequiredArgsConstructor
public class UserMovieController {
    private final UserMovieService userMovieService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserMovieResponse addMovieToList(
            Authentication authentication,
            @Valid @RequestBody AddMovieToListRequest request) {
        return userMovieService.addMovieToList(authentication.getName(), request);
    }

    @GetMapping
    public Page<UserMovieResponse> getUserMovieList(
            Authentication authentication,
            @RequestParam MovieListType listType,
            Pageable pageable) {
        return userMovieService.getUserMovieList(authentication.getName(), listType, pageable);
    }

    @PatchMapping("/{movieId}")
    public UserMovieResponse moveMovieToList(
            Authentication authentication,
            @PathVariable Long movieId,
            @RequestParam MovieListType currentListType,
            @Valid @RequestBody MoveMovieRequest request) {
        return userMovieService.moveMovieToList(
                authentication.getName(), movieId, currentListType, request.newListType());
    }

    @DeleteMapping("/{movieId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeMovieFromList(
            Authentication authentication,
            @PathVariable Long movieId,
            @RequestParam MovieListType listType) {
        userMovieService.removeMovieFromList(authentication.getName(), movieId, listType);
    }
}
