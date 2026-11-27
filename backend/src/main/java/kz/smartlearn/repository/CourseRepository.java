package kz.smartlearn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import kz.smartlearn.model.*;
import org.springframework.data.domain.*;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Page<Course> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
