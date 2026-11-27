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
public class EnrollmentService {
    private final EnrollmentRepository enrollments;
    private final CourseRepository courses;
    private final UserRepository users;
    private final Mapper mapper;

    public List<EnrollmentResponse> mine(String email) {
        return enrollments.findByUserEmail(email).stream().map(mapper::toDto).toList();
    }

    public EnrollmentResponse enroll(String email, Long courseId) {
        User user = users.findByEmail(email).orElseThrow(() -> new NotFoundException("Қолданушы табылмады"));
        Course course = courses.findById(courseId).orElseThrow(() -> new NotFoundException("Курс табылмады"));
        if (enrollments.existsByUserIdAndCourseId(user.getId(), courseId)) {
            throw new ConflictException("Сіз бұл курсқа тіркелгенсіз");
        }
        Enrollment enrollment = Enrollment.builder().user(user).course(course).progress(0).build();
        return mapper.toDto(enrollments.save(enrollment));
    }

    public EnrollmentResponse updateProgress(String email, Long id, int progress) {
        Enrollment enrollment = findOwn(email, id);
        enrollment.setProgress(progress);
        return mapper.toDto(enrollment);
    }

    public void cancel(String email, Long id) {
        enrollments.delete(findOwn(email, id));
    }

    // Бөтен адамның жазбасын өзгертуге болмайды
    private Enrollment findOwn(String email, Long id) {
        return enrollments.findByIdAndUserEmail(id, email)
                .orElseThrow(() -> new NotFoundException("Жазба табылмады"));
    }
}
