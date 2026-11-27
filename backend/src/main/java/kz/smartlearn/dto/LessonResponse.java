package kz.smartlearn.dto;


public record LessonResponse(Long id, Long courseId, String title, String content, int position) {}
