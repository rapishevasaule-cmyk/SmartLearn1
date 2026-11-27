package kz.smartlearn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import kz.smartlearn.model.*;
import org.springframework.data.jpa.repository.EntityGraph;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    @EntityGraph(attributePaths = "course")
    List<Enrollment> findByUserEmail(String email);

    @EntityGraph(attributePaths = {"course", "user"})
    Optional<Enrollment> findByIdAndUserEmail(Long id, String email);

    boolean existsByUserIdAndCourseId(Long userId, Long courseId);
}
