package kz.smartlearn.controller;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import kz.smartlearn.dto.*;
import kz.smartlearn.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {
    private final EnrollmentService service;

    @GetMapping
    public List<EnrollmentResponse> mine(Principal user) { return service.mine(user.getName()); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponse enroll(Principal user, @Valid @RequestBody EnrollRequest r) {
        return service.enroll(user.getName(), r.courseId());
    }

    @PatchMapping("/{id}")
    public EnrollmentResponse progress(Principal user, @PathVariable Long id,
                                       @Valid @RequestBody ProgressRequest r) {
        return service.updateProgress(user.getName(), id, r.progress());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(Principal user, @PathVariable Long id) { service.cancel(user.getName(), id); }
}
