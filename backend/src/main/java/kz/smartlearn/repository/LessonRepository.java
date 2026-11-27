package kz.smartlearn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import kz.smartlearn.model.*;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByCourseIdOrderByPosition(Long courseId);
}
