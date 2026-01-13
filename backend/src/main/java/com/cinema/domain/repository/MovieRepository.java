package com.cinema.domain.repository;

import com.cinema.domain.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    List<Movie> findByActiveTrue();

    List<Movie> findByTitleContainingIgnoreCaseAndActiveTrue(String title);
}
