package com.cheatsheet.quiz.feature.learning;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/learning/{id}/comparison")
@RequiredArgsConstructor
public class SkillComparisonController {
    private static final String VIEW = "learning/comparison";
    private final LearningService learning;

    @GetMapping
    public String show(@PathVariable String id, Model model) {
        return render(id, null, model);
    }

    @PostMapping
    public String compare(@PathVariable String id, @RequestParam MultiValueMap<String, String> form, Model model) {
        return render(id, form, model);
    }

    private String render(String id, MultiValueMap<String, String> form, Model model) {
        var path = learning.path(id);
        if (path == null || path.b() == null || !path.b().finished()) return "redirect:/learning";
        var comparison = SkillComparison.forSkill(id);
        if (comparison == null) return "redirect:/learning";
        model.addAttribute("id", id);
        model.addAttribute("name", path.skill().name());
        model.addAttribute("version", path.skill().version());
        model.addAttribute("prompt", comparison.prompt());
        if (form == null) return VIEW;

        if (!List.of(Integer.toString(path.skill().version())).equals(form.get("version"))) {
            model.addAttribute("error", "Задание обновилось. Прочитай условие и сделай два прогноза заново.");
            return VIEW;
        }
        var first = comparison.choice(form.get("first"));
        var second = comparison.choice(form.get("second"));
        if (first == null || second == null) {
            model.addAttribute("first", first);
            model.addAttribute("second", second);
            model.addAttribute("error", "Выбери по одному результату для каждой ситуации.");
            return VIEW;
        }
        model.addAttribute("results", comparison.results(first, second));
        model.addAttribute("rule", comparison.rule());
        return VIEW;
    }
}
