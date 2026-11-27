package kz.smartlearn.mapper;

import kz.smartlearn.dto.*;
import kz.smartlearn.model.*;
import org.springframework.stereotype.Component;

@Component
public class Mapper {
    public CourseResponse toDto(Course c) {
        return new CourseResponse(c.getId(), c.getTitle(), c.getDescription(), c.getCategory());
    }

    public LessonResponse toDto(Lesson l) {
        return new LessonResponse(l.getId(), l.getCourse().getId(), l.getTitle(), l.getContent(), l.getPosition());
    }

    public EnrollmentResponse toDto(Enrollment e) {
        return new EnrollmentResponse(e.getId(), e.getCourse().getId(), e.getCourse().getTitle(), e.getProgress());
    }
}
