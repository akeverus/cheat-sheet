package com.cheatsheet.quiz.feature.learning;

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
@RequestMapping("/learning/diagnosis")
public class DiagnosisController {
    private final DiagnosisService diagnosis;

    @GetMapping
    public String check(Model model) {
        var items = diagnosis.items();
        model.addAttribute("items", items);
        model.addAttribute("pending", items.stream().filter(DiagnosisService.Item::pending).count());
        return "learning/diagnosis";
    }

    @GetMapping("/{id}")
    public String item(@PathVariable String id, Model model) {
        var prompt = diagnosis.prompt(id);
        if (prompt == null || prompt.item().attempt() == null || prompt.item().previousRevision()) return "redirect:/learning/diagnosis";
        model.addAttribute("prompt", prompt);
        return "learning/check";
    }

    @PostMapping("/{id}")
    public String act(@PathVariable String id, @RequestParam int version, @RequestParam long revision,
                      @RequestParam String action, @RequestParam(required = false) Long selected,
                      @RequestParam(required = false) Boolean confidence) {
        boolean accepted = diagnosis.act(id, version, revision, action, selected, confidence);
        return !accepted || "skip".equals(action) ? "redirect:/learning/diagnosis" : "redirect:/learning/diagnosis/" + id;
    }
}
