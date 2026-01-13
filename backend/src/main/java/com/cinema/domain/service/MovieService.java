package com.cinema.domain.service;

import com.cinema.domain.model.Movie;
import com.cinema.domain.repository.MovieRepository;
import com.cinema.api.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;
    private final StorageService storageService;

    public List<Movie> getAllActive() {
        return movieRepository.findByActiveTrue();
    }

    public List<Movie> searchActive(String title) {
        return movieRepository.findByTitleContainingIgnoreCaseAndActiveTrue(title);
    }

    public Movie getById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id: " + id));
    }

    public Movie create(Movie movie, MultipartFile image) {
        if (image != null && !image.isEmpty()) {
            String imageUrl = storageService.upload(image);
            movie.setImageUrl(imageUrl);
        }
        return movieRepository.save(movie);
    }

    public Movie update(Long id, Movie movieDetails) {
        Movie movie = getById(id);
        movie.setTitle(movieDetails.getTitle());
        movie.setDescription(movieDetails.getDescription());
        movie.setRating(movieDetails.getRating());
        return movieRepository.save(movie);
    }

    public void disable(Long id) {
        Movie movie = getById(id);
        movie.setActive(false);
        movieRepository.save(movie);
    }
}
