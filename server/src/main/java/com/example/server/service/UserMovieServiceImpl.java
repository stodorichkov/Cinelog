package com.example.server.service;

import com.example.server.constant.ErrorMessages;
import com.example.server.exception.MovieAlreadyInListException;
import com.example.server.exception.MovieNotFoundException;
import com.example.server.exception.UserNotFoundException;
import com.example.server.mapper.UserMovieMapper;
import com.example.server.model.entity.MovieListType;
import com.example.server.model.entity.UserMovie;
import com.example.server.model.payload.request.AddMovieToListRequest;
import com.example.server.model.payload.response.UserMovieResponse;
import com.example.server.repository.MovieRepository;
import com.example.server.repository.UserMovieRepository;
import com.example.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserMovieServiceImpl implements UserMovieService {
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final UserMovieRepository userMovieRepository;
    private final UserMovieMapper userMovieMapper;

    @Override
    public UserMovieResponse addMovieToList(String username, AddMovieToListRequest request) {
        final var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));

        final var movie = movieRepository.findById(request.movieId())
                .orElseThrow(() -> new MovieNotFoundException(ErrorMessages.MOVIE_NOT_FOUND));

        if (userMovieRepository.existsByUserIdAndMovieIdAndListType(user.getId(), movie.getId(), request.listType())) {
            throw new MovieAlreadyInListException(ErrorMessages.MOVIE_ALREADY_IN_LIST);
        }

        final var userMovie = new UserMovie();
        userMovie.setUser(user);
        userMovie.setMovie(movie);
        userMovie.setListType(request.listType());

        return userMovieMapper.toResponse(userMovieRepository.save(userMovie));
    }

    @Override
    public void removeMovieFromList(String username, Long movieId, MovieListType listType) {
        final var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));

        final var userMovie = userMovieRepository.findByUserIdAndMovieIdAndListType(user.getId(), movieId, listType)
                .orElseThrow(() -> new MovieNotFoundException(ErrorMessages.MOVIE_NOT_IN_LIST));

        userMovieRepository.delete(userMovie);
    }

    @Override
    public UserMovieResponse moveMovieToList(
            String username, Long movieId, MovieListType currentListType, MovieListType newListType) {
        final var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));

        final var userMovie = userMovieRepository.findByUserIdAndMovieIdAndListType(user.getId(), movieId, currentListType)
                .orElseThrow(() -> new MovieNotFoundException(ErrorMessages.MOVIE_NOT_IN_LIST));

        if (currentListType != newListType
                && userMovieRepository.existsByUserIdAndMovieIdAndListType(user.getId(), movieId, newListType)) {
            throw new MovieAlreadyInListException(ErrorMessages.MOVIE_ALREADY_IN_LIST);
        }

        userMovie.setListType(newListType);

        return userMovieMapper.toResponse(userMovieRepository.save(userMovie));
    }

    @Override
    public Page<UserMovieResponse> getUserMovieList(String username, MovieListType listType, Pageable pageable) {
        final var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));

        return userMovieRepository.findByUserIdAndListType(user.getId(), listType, pageable)
                .map(userMovieMapper::toResponse);
    }
}
