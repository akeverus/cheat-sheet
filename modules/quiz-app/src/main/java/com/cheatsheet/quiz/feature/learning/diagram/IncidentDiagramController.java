package com.cheatsheet.quiz.feature.learning.diagram;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class IncidentDiagramController {

    @GetMapping("/learning/diagrams/{id}")
    public String show(@PathVariable String id,
                       @RequestParam(defaultValue = "1") int step,
                       @RequestParam(defaultValue = "false") boolean changed,
                       Model model) {
        var diagram = IncidentDiagram.forIncident(id, false);
        if (diagram == null) return "redirect:/learning/incidents";
        if (step < 1 || step > diagram.steps().size()) return "redirect:/learning/diagrams/" + id;
        var alternative = IncidentDiagram.forIncident(id, true);
        var selected = changed ? alternative : diagram;
        model.addAttribute("comparison", DiagramComparison.at(id, step, diagram, alternative));
        model.addAttribute("id", id);
        model.addAttribute("diagram", selected);
        model.addAttribute("step", step);
        model.addAttribute("changed", changed);
        model.addAttribute("current", selected.steps().get(step - 1));
        return "learning/diagram";
    }
}
