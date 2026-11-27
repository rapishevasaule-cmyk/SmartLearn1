package kz.smartlearn.dto;

import jakarta.validation.constraints.*;

public record ProgressRequest(
        @Min(0) @Max(100) int progress) {}
