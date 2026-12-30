package com.cheatsheet.quiz.feature.learning.incident;

import com.cheatsheet.quiz.api.security.CurrentUserAccessor;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.WebUtils;

import java.io.Serializable;

@Controller
@RequiredArgsConstructor
@RequestMapping("/learning/incidents")
public class IncidentController {
    private static final String INDEX = "redirect:/learning/incidents";
    private final CurrentUserAccessor currentUser;

    private record Entry(String owner, Investigation attempt) implements Serializable {}

    public record Item(Incident incident, Investigation attempt) {}

    @GetMapping
    public String index(HttpSession session, Model model) {
        synchronized (WebUtils.getSessionMutex(session)) {
            model.addAttribute("items", IncidentCatalog.ALL.stream()
                    .map(incident -> new Item(incident, read(session, incident.id()))).toList());
        }
        return "learning/incidents";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable String id, HttpSession session, Model model) {
        Incident incident = find(id);
        if (incident == null) return INDEX;
        synchronized (WebUtils.getSessionMutex(session)) {
            var attempt = read(session, id);
            if (attempt == null) {
                attempt = Investigation.start();
                save(session, id, attempt);
            }
            model.addAttribute("incident", incident);
            model.addAttribute("attempt", attempt);
        }
        return "learning/incident";
    }

    @PostMapping("/{id}")
    public String act(@PathVariable String id, @RequestParam String token, @RequestParam String action,
                      @RequestParam(required = false) Integer choice, HttpSession session) {
        Incident incident = find(id);
        if (incident == null) return INDEX;
        String target = INDEX + "/" + id;
        synchronized (WebUtils.getSessionMutex(session)) {
            var attempt = read(session, id);
            if (attempt == null) return INDEX;
            if (!attempt.token().equals(token)) return target + "#current-step";
            var next = attempt.advance(incident, action, choice);
            if (next != attempt) save(session, id, next);
            if ("change".equals(action) && next.decision() != null) return target + "#experiment";
        }
        return target + "#current-step";
    }

    private Incident find(String id) {
        return IncidentCatalog.ALL.stream().filter(incident -> incident.id().equals(id)).findFirst().orElse(null);
    }

    private Investigation read(HttpSession session, String id) {
        if (!(session.getAttribute(key(id)) instanceof Entry entry)) return null;
        if (!entry.owner().equals(currentUser.ownershipKey())) throw new AccessDeniedException("Сессия другого ученика");
        return entry.attempt();
    }

    private void save(HttpSession session, String id, Investigation attempt) {
        session.setAttribute(key(id), new Entry(currentUser.ownershipKey(), attempt));
    }

    private String key(String id) {
        return IncidentController.class.getName() + "." + id;
    }
}
