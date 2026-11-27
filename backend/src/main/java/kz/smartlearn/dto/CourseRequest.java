package kz.smartlearn.dto;

import jakarta.validation.constraints.*;

public record CourseRequest(
        @NotBlank @Size(max = 150) String title,
        @NotBlank @Size(max = 2000) String description,
        @NotBlank @Size(max = 60) String category) {}
