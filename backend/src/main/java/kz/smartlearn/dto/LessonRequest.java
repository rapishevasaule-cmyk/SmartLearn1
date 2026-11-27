package kz.smartlearn.dto;

import jakarta.validation.constraints.*;

public record LessonRequest(
        @NotNull Long courseId,
        @NotBlank @Size(max = 150) String title,
        @NotBlank String content,
        @Positive int position) {}
