package com.cinema.api.controller;

import com.cinema.api.dto.MovieDTO;
import com.cinema.api.mapper.MovieMapper;
import com.cinema.domain.model.Movie;
import com.cinema.domain.service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;
    private final MovieMapper movieMapper;

    @GetMapping
    public List<MovieDTO> getAll(@RequestParam(required = false) String title) {
        List<Movie> movies = (title != null && !title.isBlank())
                ? movieService.searchActive(title)
                : movieService.getAllActive();
        return movieMapper.toDTOList(movies);
    }

    @GetMapping("/{id}")
    public MovieDTO getById(@PathVariable Long id) {
        return movieMapper.toDTO(movieService.getById(id));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<MovieDTO> create(
            @RequestPart("movie") @Valid MovieDTO movieDTO,
            @RequestPart(value = "image", required = false) MultipartFile image) {
        Movie movie = movieMapper.toEntity(movieDTO);
        Movie created = movieService.create(movie, image);
        return ResponseEntity.status(HttpStatus.CREATED).body(movieMapper.toDTO(created));
    }

    @PutMapping("/{id}")
    public MovieDTO update(@PathVariable Long id, @RequestBody @Valid MovieDTO movieDTO) {
        Movie movie = movieMapper.toEntity(movieDTO);
        return movieMapper.toDTO(movieService.update(id, movie));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void disable(@PathVariable Long id) {
        movieService.disable(id);
    }
}
