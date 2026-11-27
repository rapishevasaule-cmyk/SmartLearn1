package kz.smartlearn;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;
import kz.smartlearn.exception.*;
import kz.smartlearn.mapper.Mapper;
import kz.smartlearn.model.*;
import kz.smartlearn.repository.*;
import kz.smartlearn.service.EnrollmentService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {
    @Mock EnrollmentRepository enrollments;
    @Mock CourseRepository courses;
    @Mock UserRepository users;
    EnrollmentService service;

    @BeforeEach
    void setUp() {
        service = new EnrollmentService(enrollments, courses, users, new Mapper());
    }

    @Test
    void duplicateEnrollmentIsRejected() {
        when(users.findByEmail("a@b.kz")).thenReturn(Optional.of(User.builder().id(1L).build()));
        when(courses.findById(2L)).thenReturn(Optional.of(Course.builder().id(2L).build()));
        when(enrollments.existsByUserIdAndCourseId(1L, 2L)).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.enroll("a@b.kz", 2L));
        verify(enrollments, never()).save(any());
    }

    @Test
    void progressIsUpdated() {
        Enrollment e = Enrollment.builder().id(5L).course(Course.builder().id(2L).title("Java").build()).build();
        when(enrollments.findByIdAndUserEmail(5L, "a@b.kz")).thenReturn(Optional.of(e));

        assertEquals(70, service.updateProgress("a@b.kz", 5L, 70).progress());
    }

    @Test
    void cannotCancelSomeoneElsesEnrollment() {
        when(enrollments.findByIdAndUserEmail(5L, "x@b.kz")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.cancel("x@b.kz", 5L));
    }
}
