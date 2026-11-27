package kz.smartlearn.dto;

import jakarta.validation.constraints.*;

public record ChatRequest(
        @NotNull Long lessonId,
        @NotBlank @Size(max = 1000) String question) {}
