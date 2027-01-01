package com.cheatsheet.quiz.feature.learning.interview;

import com.cheatsheet.quiz.api.security.CurrentUserAccessor;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.WebUtils;

import java.util.Map;
import java.util.Set;

@Controller
@RequestMapping("/learning/interview")
@RequiredArgsConstructor
public class InterviewCaseController {
    private static final String INDEX = "redirect:/learning/interview";
    private final CurrentUserAccessor users;

    private record SavedRound(String owner, String username, InterviewRound round) {}

    public record Card(InterviewCase scenario, String action) {}

    @GetMapping
    public String overview(HttpSession session, Model model) {
        synchronized (WebUtils.getSessionMutex(session)) {
            model.addAttribute("cards", InterviewCase.ALL.stream().map(scenario -> {
                var round = read(session, scenario.id());
                var action = round == null ? "Начать" : round.finished() ? "Посмотреть разбор" : "Продолжить";
                return new Card(scenario, action);
            }).toList());
        }
        return "learning/interviews";
    }

    @GetMapping("/{id}")
    public String interview(@PathVariable String id, @RequestParam Map<String, String> flags,
                            HttpSession session, Model model) {
        var scenario = InterviewCase.find(id);
        if (scenario == null) return INDEX;
        InterviewRound round;
        synchronized (WebUtils.getSessionMutex(session)) {
            round = read(session, id);
            if (round == null) {
                round = InterviewRound.start();
                store(session, id, round);
            }
        }
        if (flags.containsKey("stale")) model.addAttribute("notice", "stale");
        else if (flags.containsKey("invalid")) model.addAttribute("notice", "invalid");
        else if (flags.containsKey("saved")) model.addAttribute("notice", "saved");
        model.addAttribute("scenario", scenario);
        model.addAttribute("round", round);
        model.addAttribute("maxNoteLength", InterviewRound.MAX_NOTE_LENGTH);
        if (round.finished()) model.addAttribute("nextStep", scenario.nextStep(round.getCovered()));
        return "learning/interview-case";
    }

    @PostMapping("/{id}")
    public String submit(@PathVariable String id, @RequestParam String token, @RequestParam String action,
                         @RequestParam(defaultValue = "") String note,
                         @RequestParam(required = false) Set<Integer> covered, HttpSession session) {
        var scenario = InterviewCase.find(id);
        if (scenario == null) return INDEX;
        var redirect = INDEX + "/" + scenario.id();
        var destination = switch (action) {
            case "save-incident" -> InterviewCase.Destination.INCIDENT;
            case "save-diagram" -> InterviewCase.Destination.DIAGRAM;
            default -> null;
        };
        synchronized (WebUtils.getSessionMutex(session)) {
            var round = read(session, id);
            if (round == null || !round.getToken().equals(token)) return redirect + "?stale";
            var updated = round.submit(scenario, destination == null ? action : "save", note,
                    covered == null ? Set.of() : covered);
            if (updated == round) return redirect + "?invalid";
            store(session, id, updated);
        }
        if (destination != null) return "redirect:" + scenario.destinationUrl(destination);
        return redirect + ("save".equals(action) ? "?saved" : "") + "#interview-step";
    }

    private InterviewRound read(HttpSession session, String id) {
        var value = session.getAttribute(InterviewRound.class.getName() + "." + id);
        if (value instanceof SavedRound saved && saved.owner().equals(users.ownershipKey())
                && saved.username().equals(users.currentUsername().orElse(""))) {
            return saved.round();
        }
        return null;
    }

    private void store(HttpSession session, String id, InterviewRound round) {
        session.setAttribute(InterviewRound.class.getName() + "." + id,
                new SavedRound(users.ownershipKey(), users.currentUsername().orElse(""), round));
    }
}
