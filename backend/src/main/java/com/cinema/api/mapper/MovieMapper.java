package com.cinema.api.mapper;

import com.cinema.api.dto.MovieDTO;
import com.cinema.domain.model.Movie;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MovieMapper {
    public MovieDTO toDTO(Movie movie) {
        if (movie == null)
            return null;
        MovieDTO dto = new MovieDTO();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setDescription(movie.getDescription());
        dto.setImageUrl(movie.getImageUrl());
        dto.setRating(movie.getRating());
        dto.setActive(movie.isActive());
        return dto;
    }

    public Movie toEntity(MovieDTO dto) {
        if (dto == null)
            return null;
        return Movie.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .imageUrl(dto.getImageUrl())
                .rating(dto.getRating())
                .active(dto.isActive())
                .build();
    }

    public List<MovieDTO> toDTOList(List<Movie> movies) {
        if (movies == null)
            return null;
        return movies.stream().map(this::toDTO).collect(Collectors.toList());
    }
}
