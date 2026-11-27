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
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {
    private final AiService service;

    @PostMapping("/chat")
    public AiResponse chat(@Valid @RequestBody ChatRequest r) { return service.chat(r); }

    @PostMapping("/quiz/{lessonId}")
    public AiResponse quiz(@PathVariable Long lessonId) { return service.quiz(lessonId); }

    @GetMapping("/recommend")
    public AiResponse recommend(Principal user) { return service.recommend(user.getName()); }
}
