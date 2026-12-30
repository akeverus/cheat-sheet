package com.cheatsheet.quiz.feature.learning;

import com.cheatsheet.quiz.persistence.LearningRepository.Dismissal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/learning")
public class LearningController {
    private final LearningService learning;

    @GetMapping
    public String overview(Model model) {
        var paths = learning.paths();
        model.addAttribute("paths", paths);
        model.addAttribute("step", learning.next(paths));
        return "learning/overview";
    }

    @PostMapping("/next/dismiss")
    public String dismiss(@RequestParam String skill, @RequestParam int version, @RequestParam String action) {
        learning.dismiss(new Dismissal(skill, version, action));
        return "redirect:/learning";
    }

    @GetMapping("/{id}")
    public String skill(@PathVariable String id, Model model) {
        var path = learning.path(id);
        if (path == null) return "redirect:/learning";
        model.addAttribute("path", path);
        return "learning/skill";
    }

    @GetMapping("/{id}/{stage}")
    public String exercise(@PathVariable String id, @PathVariable String stage, Model model) {
        var path = learning.path(id);
        if (path == null || !path.available(stage) || path.exercise(stage) == null) return "redirect:/learning";
        model.addAttribute("path", path);
        model.addAttribute("stage", stage);
        model.addAttribute("task", path.task(stage));
        model.addAttribute("attempt", path.exercise(stage));
        return "learning/exercise";
    }

    @PostMapping("/{id}/{stage}")
    public String act(@PathVariable String id, @PathVariable String stage, @RequestParam int version,
                      @RequestParam String action, @RequestParam(required = false) Integer prediction,
                      @RequestParam(required = false) String choice) {
        if (!learning.act(id, version, stage, action, prediction, choice)) return "redirect:/learning";
        return "skip".equals(action) ? "redirect:/learning" : "redirect:/learning/" + id + "/" + stage;
    }
}
