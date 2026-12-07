package com.example.server.repository;

import com.example.server.model.entity.MovieListType;
import com.example.server.model.entity.UserMovie;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserMovieRepository extends JpaRepository<UserMovie, Long> {

    boolean existsByUserIdAndMovieIdAndListType(Long userId, Long movieId, MovieListType listType);

    Optional<UserMovie> findByUserIdAndMovieIdAndListType(Long userId, Long movieId, MovieListType listType);

    Page<UserMovie> findByUserIdAndListType(Long userId, MovieListType listType, Pageable pageable);
}
