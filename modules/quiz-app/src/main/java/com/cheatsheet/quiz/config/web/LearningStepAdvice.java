package com.cheatsheet.quiz.config.web;

import com.cheatsheet.quiz.feature.interview.controller.InterviewMvcController;
import com.cheatsheet.quiz.feature.learning.LearningService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.Set;

@ControllerAdvice(assignableTypes = InterviewMvcController.class)
@ConditionalOnWebApplication
@RequiredArgsConstructor
public class LearningStepAdvice {
    private static final Set<String> PAGES = Set.of("/", "/session-summary", "/stats");
    private final LearningService learning;

    public record Suggestion(String title, String reason, String href) {}

    @ModelAttribute
    public void suggest(HttpServletRequest request, Model model) {
        if (!"GET".equals(request.getMethod()) || !PAGES.contains(request.getServletPath())) return;
        var next = learning.next(learning.paths());
        if (next == null || !("B".equals(next.action()) || "C".equals(next.action()))) return;
        model.addAttribute("practiceStep", new Suggestion(
                next.path().skill().name() + " · " + next.label(), next.reason(), next.url()));
    }
}
