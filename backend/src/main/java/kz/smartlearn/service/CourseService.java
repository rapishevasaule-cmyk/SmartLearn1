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
import org.springframework.data.domain.*;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {
    private final CourseRepository courses;
    private final Mapper mapper;

    public Page<CourseResponse> search(String query, Pageable pageable) {
        return courses.findByTitleContainingIgnoreCase(query, pageable).map(mapper::toDto);
    }

    public CourseResponse get(Long id) {
        return mapper.toDto(find(id));
    }

    public CourseResponse create(CourseRequest r) {
        Course course = Course.builder()
                .title(r.title()).description(r.description()).category(r.category())
                .build();
        return mapper.toDto(courses.save(course));
    }

    public CourseResponse update(Long id, CourseRequest r) {
        Course course = find(id);
        course.setTitle(r.title());
        course.setDescription(r.description());
        course.setCategory(r.category());
        return mapper.toDto(course);
    }

    public void delete(Long id) {
        courses.delete(find(id));
    }

    private Course find(Long id) {
        return courses.findById(id).orElseThrow(() -> new NotFoundException("Курс табылмады: " + id));
    }
}
