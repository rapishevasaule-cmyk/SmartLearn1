package kz.smartlearn.dto;


public record EnrollmentResponse(Long id, Long courseId, String courseTitle, int progress) {}
