package kz.smartlearn.controller;

import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import kz.smartlearn.dto.*;
import kz.smartlearn.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService service;

    @GetMapping
    public PagedModel<CourseResponse> search(@RequestParam(defaultValue = "") String query,
                                             @PageableDefault(size = 6, sort = "id") Pageable pageable) {
        return new PagedModel<>(service.search(query, pageable));
    }

    @GetMapping("/{id}")
    public CourseResponse get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse create(@Valid @RequestBody CourseRequest r) { return service.create(r); }

    @PutMapping("/{id}")
    public CourseResponse update(@PathVariable Long id, @Valid @RequestBody CourseRequest r) {
        return service.update(id, r);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
