package kz.smartlearn.dto;

import jakarta.validation.constraints.*;

public record EnrollRequest(
        @NotNull Long courseId) {}
