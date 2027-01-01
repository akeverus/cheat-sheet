package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.config.web.NavSection;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class LearningProgressController {
    private final LearningProgressService progress;

    @GetMapping("/learning/progress")
    public String progress(Model model) {
        model.addAttribute("learningSection", NavSection.ANALYTICS.id());
        model.addAttribute("report", progress.report());
        return "learning/progress";
    }
}
