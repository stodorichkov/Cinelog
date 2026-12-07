package com.example.server.service;

import com.example.server.constant.ErrorMessages;
import com.example.server.exception.MovieNotFoundException;
import com.example.server.mapper.MovieMapper;
import com.example.server.model.payload.request.MovieRequest;
import com.example.server.model.payload.response.MovieResponse;
import com.example.server.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    @Override
    public Page<MovieResponse> getAllMovies(Pageable pageable) {
        return movieRepository.findAll(pageable).map(movieMapper::toResponse);
    }

    @Override
    public MovieResponse getMovieById(Long id) {
        final var movie = movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(ErrorMessages.MOVIE_NOT_FOUND));

        return movieMapper.toResponse(movie);
    }

    @Override
    public MovieResponse createMovie(MovieRequest request) {
        final var movie = movieMapper.toEntity(request);
        return movieMapper.toResponse(movieRepository.save(movie));
    }

    @Override
    public MovieResponse updateMovie(Long id, MovieRequest request) {
        final var movie = movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(ErrorMessages.MOVIE_NOT_FOUND));

        movieMapper.updateEntity(request, movie);

        return movieMapper.toResponse(movieRepository.save(movie));
    }

    @Override
    public void deleteMovie(Long id) {
        if (!movieRepository.existsById(id)) {
            throw new MovieNotFoundException(ErrorMessages.MOVIE_NOT_FOUND);
        }

        movieRepository.deleteById(id);
    }
}
