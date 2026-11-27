package kz.smartlearn.service;

import kz.smartlearn.dto.*;
import kz.smartlearn.exception.*;
import kz.smartlearn.mapper.Mapper;
import kz.smartlearn.model.*;
import kz.smartlearn.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import kz.smartlearn.ai.AiProvider;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AiService {
    private final AiProvider ai;
    private final LessonService lessons;
    private final CourseRepository courses;
    private final EnrollmentRepository enrollments;

    public AiResponse chat(ChatRequest r) {
        LessonResponse lesson = lessons.get(r.lessonId());
        return ask("Сен репетиторсың. Қазақ тілінде қысқа жауап бер.\nСабақ: "
                + lesson.content() + "\nСұрақ: " + r.question());
    }

    public AiResponse quiz(Long lessonId) {
        return ask("Мына сабақ бойынша 3 тест сұрағын 4 нұсқамен қазақша құрастыр, "
                + "дұрыс жауаптарын соңында көрсет:\n" + lessons.get(lessonId).content());
    }

    public AiResponse recommend(String email) {
        String mine = enrollments.findByUserEmail(email).stream()
                .map(e -> e.getCourse().getTitle())
                .collect(Collectors.joining(", "));
        String all = courses.findAll().stream()
                .map(Course::getTitle)
                .collect(Collectors.joining(", "));
        return ask("Студент оқып жатқан курстар: " + mine + ". Барлық курстар: " + all
                + ". Келесі қай курсты алу керек? Қазақша қысқа түсіндір.");
    }

    private AiResponse ask(String prompt) {
        return new AiResponse(ai.generate(prompt));
    }
}
