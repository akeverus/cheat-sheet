package com.cheatsheet.quiz.feature.interview.service.page;

import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import com.cheatsheet.quiz.persistence.QuestionRepository.TheorySection;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TheoryPageService {
    private final QuestionRepository questions;

    public record Page(Question question, List<TheorySection> sections, String notice) {}

    public Page read(Long questionId, String topic, String section) {
        if (questionId != null) {
            return questions.findById(questionId)
                    .map(question -> new Page(question, List.of(), null))
                    .orElseGet(() -> new Page(null, List.of(), "Вопрос больше недоступен."));
        }
        if (topic == null || topic.isBlank()) {
            return new Page(null, List.of(), "Тема не указана.");
        }
        String path = topic.replaceFirst("(?i)\\.md$", "");
        List<TheorySection> sections = questions.findTheorySections(path);
        if (sections.isEmpty() && !path.contains("/")) {
            var matches = questions.findTopics().stream().filter(t -> t.endsWith("/" + path)).toList();
            if (matches.size() > 1) {
                return new Page(null, List.of(), "Несколько тем с таким названием. Нужен полный путь к теме.");
            }
            if (!matches.isEmpty()) {
                sections = questions.findTheorySections(matches.get(0));
            }
        }
        if (sections.isEmpty()) {
            return new Page(null, List.of(), "Тема не найдена.");
        }
        if (section == null) {
            return new Page(null, sections, null);
        }
        var question = sections.stream().filter(s -> s.slug().endsWith("#" + section))
                .findFirst().flatMap(s -> questions.findById(s.id()));
        return new Page(question.orElse(null), sections,
                question.isEmpty() ? "Раздел «" + section + "» не найден. Выберите раздел из обзора темы." : null);
    }
}
