package com.cinema.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MovieDTO {
    private Long id;
    @NotBlank(message = "Title is required")
    private String title;
    private String description;
    private String imageUrl;
    private String rating;
    private boolean active;
}
