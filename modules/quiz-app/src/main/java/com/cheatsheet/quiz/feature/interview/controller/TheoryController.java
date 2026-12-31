package com.cheatsheet.quiz.feature.interview.controller;

import com.cheatsheet.quiz.feature.interview.service.page.TheoryPageService;
import com.cheatsheet.quiz.feature.learning.LearningCatalog;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class TheoryController {
    private final TheoryPageService theory;

    @GetMapping("/theory")
    public String read(@RequestParam(required = false) Long questionId,
                       @RequestParam(required = false) String topic,
                       @RequestParam(required = false) String section, Model model) {
        var page = theory.read(questionId, topic, section);
        model.addAttribute("theory", page);
        if (page.question() != null) {
            var skill = LearningCatalog.bySlug(page.question().slug());
            if (skill != null) {
                model.addAttribute("skillId", skill.id());
                model.addAttribute("rule", skill.prerequisite());
            }
        }
        return "theory";
    }
}
