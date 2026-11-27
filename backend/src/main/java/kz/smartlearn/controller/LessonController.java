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
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class LessonController {
    private final LessonService service;

    @GetMapping
    public List<LessonResponse> byCourse(@RequestParam Long courseId) { return service.byCourse(courseId); }

    @GetMapping("/{id}")
    public LessonResponse get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LessonResponse create(@Valid @RequestBody LessonRequest r) { return service.create(r); }

    @PutMapping("/{id}")
    public LessonResponse update(@PathVariable Long id, @Valid @RequestBody LessonRequest r) {
        return service.update(id, r);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
