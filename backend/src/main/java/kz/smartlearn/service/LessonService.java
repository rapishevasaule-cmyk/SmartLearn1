package kz.smartlearn.service;

import kz.smartlearn.dto.*;
import kz.smartlearn.exception.*;
import kz.smartlearn.mapper.Mapper;
import kz.smartlearn.model.*;
import kz.smartlearn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LessonService {
    private final LessonRepository lessons;
    private final CourseRepository courses;
    private final Mapper mapper;

    public List<LessonResponse> byCourse(Long courseId) {
        return lessons.findByCourseIdOrderByPosition(courseId).stream().map(mapper::toDto).toList();
    }

    public LessonResponse get(Long id) {
        return mapper.toDto(find(id));
    }

    public LessonResponse create(LessonRequest r) {
        Lesson lesson = new Lesson();
        apply(lesson, r);
        return mapper.toDto(lessons.save(lesson));
    }

    public LessonResponse update(Long id, LessonRequest r) {
        Lesson lesson = find(id);
        apply(lesson, r);
        return mapper.toDto(lesson);
    }

    public void delete(Long id) {
        lessons.delete(find(id));
    }

    private void apply(Lesson lesson, LessonRequest r) {
        lesson.setCourse(courses.findById(r.courseId())
                .orElseThrow(() -> new NotFoundException("Курс табылмады: " + r.courseId())));
        lesson.setTitle(r.title());
        lesson.setContent(r.content());
        lesson.setPosition(r.position());
    }

    private Lesson find(Long id) {
        return lessons.findById(id).orElseThrow(() -> new NotFoundException("Сабақ табылмады: " + id));
    }
}
