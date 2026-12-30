package com.cheatsheet.quiz.feature.interview.controller;

import com.cheatsheet.quiz.api.dto.request.interview.StartSessionRequest;
import com.cheatsheet.quiz.api.dto.request.interview.SubmitAnswerRequest;
import com.cheatsheet.quiz.common.constants.QuizConstants;
import com.cheatsheet.quiz.feature.admin.service.AdminMaintenanceService;
import com.cheatsheet.quiz.feature.interview.usecase.mvc.InterviewFlowMvcService;
import com.cheatsheet.quiz.feature.interview.usecase.mvc.InterviewPageMvcService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * MVC-контроллер test flow: старт/завершение сессии, ответы и статистика.
 */
@Controller
@Validated
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class InterviewMvcController {
    /** Параметры выборки, которые переносим с легаси-адреса {@code /training} и с
     *  хаба {@code /} (когда query несёт интент тренировки) на канонический {@code /practice}. */
    static final List<String> TRAINING_QUERY_PARAMS = List.of(
            "topic", "group", "important", "onlyWrong", "shuffle",
            "weakTopics", "ordered", "excludeQuestionId", "questionId", "mode");

    InterviewPageMvcService interviewPageMvcService;
    InterviewFlowMvcService interviewFlowMvcService;
    AdminMaintenanceService adminMaintenanceService;

    /**
     * Хаб «Сегодня». Если в query есть параметры отбора тренировки — 302 на
     * {@code /practice} с тем же whitelist (сохранённые ссылки на {@code /?topic=}
     * не ломаются).
     */
    @GetMapping("/")
    public String home(HttpServletRequest request, HttpSession session, Model model) {
        if (hasTrainingQuery(request)) {
            return redirectToPractice(request);
        }
        return interviewPageMvcService.home(session, model);
    }

    /**
     * Канонический экран фокус-тренировки.
     */
    @GetMapping("/practice")
    public String practice(
            @RequestParam(value = "topic", required = false) String topic,
            @RequestParam(value = "group", required = false) String group,
            @RequestParam(value = "important", required = false) Boolean important,
            @RequestParam(value = "onlyWrong", required = false) Boolean onlyWrong,
            @RequestParam(value = "shuffle", required = false) Boolean shuffle,
            @RequestParam(value = "weakTopics", required = false) Boolean weakTopics,
            @RequestParam(value = "ordered", required = false) Boolean ordered,
            @RequestParam(value = "excludeQuestionId", required = false) Long excludeQuestionId,
            @RequestParam(value = "questionId", required = false) Long questionId,
            @RequestParam(value = "mode", required = false) String mode,
            HttpSession session,
            Model model
    ) {
        return renderTrainingEntry(
                topic,
                group,
                important,
                onlyWrong,
                shuffle,
                weakTopics,
                ordered,
                excludeQuestionId,
                questionId,
                mode,
                session,
                model
        );
    }

    /**
     * Легаси-адрес тренировки. Канонический URL — {@code /practice}: иначе один и
     * тот же экран живёт по двум адресам, что размывает историю браузера,
     * закладки и аналитику. Старые ссылки не ломаем — редиректим, перенося
     * известные параметры выборки (whitelist, чтобы не тащить чужой query).
     */
    @GetMapping("/training")
    public String training(HttpServletRequest request) {
        return redirectToPractice(request);
    }

    private static boolean hasTrainingQuery(HttpServletRequest request) {
        for (String param : TRAINING_QUERY_PARAMS) {
            String value = request.getParameter(param);
            if (value != null && !value.isBlank()) {
                return true;
            }
        }
        return false;
    }

    private static String redirectToPractice(HttpServletRequest request) {
        UriComponentsBuilder canonical = UriComponentsBuilder.fromPath("/practice");
        for (String param : TRAINING_QUERY_PARAMS) {
            String value = request.getParameter(param);
            if (value != null && !value.isBlank()) {
                canonical.queryParam(param, value);
            }
        }
        return "redirect:" + canonical.build().encode().toUriString();
    }

    @GetMapping("/review")
    public String review(
            @RequestParam(value = "topic", required = false) String topic,
            @RequestParam(value = "group", required = false) String group,
            @RequestParam(value = "important", required = false) Boolean important,
            @RequestParam(value = "shuffle", required = false) Boolean shuffle,
            @RequestParam(value = "weakTopics", required = false) Boolean weakTopics,
            @RequestParam(value = "ordered", required = false) Boolean ordered,
            @RequestParam(value = "excludeQuestionId", required = false) Long excludeQuestionId,
            @RequestParam(value = "questionId", required = false) Long questionId,
            @RequestParam(value = "mode", required = false) String mode,
            HttpSession session,
            Model model
    ) {
        return interviewPageMvcService.review(
                topic,
                group,
                important,
                shuffle,
                weakTopics,
                ordered,
                excludeQuestionId,
                questionId,
                mode,
                session,
                model
        );
    }

    @GetMapping("/settings")
    public String settings(
            @RequestParam(value = "topic", required = false) String topic,
            @RequestParam(value = "group", required = false) String group,
            @RequestParam(value = "important", required = false) Boolean important,
            @RequestParam(value = "onlyWrong", required = false) Boolean onlyWrong,
            @RequestParam(value = "shuffle", required = false) Boolean shuffle,
            @RequestParam(value = "weakTopics", required = false) Boolean weakTopics,
            @RequestParam(value = "ordered", required = false) Boolean ordered,
            @RequestParam(value = "mode", required = false) String mode,
            HttpSession session,
            Model model
    ) {
        // Легаси deep-link'и конструктора: сборка сессии переехала на /train (UXD-001).
        // Чистый /settings — настройки; любой builder-параметр означает интент сборки,
        // и сохранённые ссылки не должны ломаться — 302 с переносом параметров.
        if (topic != null || group != null || important != null || onlyWrong != null
                || shuffle != null || weakTopics != null || ordered != null || mode != null) {
            org.springframework.web.util.UriComponentsBuilder redirect =
                    org.springframework.web.util.UriComponentsBuilder.fromPath("/train");
            if (topic != null) {
                redirect.queryParam("topic", topic);
            }
            if (group != null) {
                redirect.queryParam("group", group);
            }
            if (important != null) {
                redirect.queryParam("important", important);
            }
            if (onlyWrong != null) {
                redirect.queryParam("onlyWrong", onlyWrong);
            }
            if (shuffle != null) {
                redirect.queryParam("shuffle", shuffle);
            }
            if (weakTopics != null) {
                redirect.queryParam("weakTopics", weakTopics);
            }
            if (ordered != null) {
                redirect.queryParam("ordered", ordered);
            }
            if (mode != null) {
                redirect.queryParam("mode", mode);
            }
            return "redirect:" + redirect.build().toUriString();
        }
        return interviewPageMvcService.settings(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                session,
                model
        );
    }

    /**
     * Поверхность session-start «Собрать сессию» (UXD-001): конструктор выделен из
     * вкладок /settings. Принимает те же параметры префилла, что раньше принимал
     * /settings (ссылки «Собрать сессию по теме/разделу» с /topics и /stats).
     */
    @GetMapping("/train")
    public String train(
            @RequestParam(value = "topic", required = false) String topic,
            @RequestParam(value = "group", required = false) String group,
            @RequestParam(value = "important", required = false) Boolean important,
            @RequestParam(value = "onlyWrong", required = false) Boolean onlyWrong,
            @RequestParam(value = "shuffle", required = false) Boolean shuffle,
            @RequestParam(value = "weakTopics", required = false) Boolean weakTopics,
            @RequestParam(value = "ordered", required = false) Boolean ordered,
            @RequestParam(value = "mode", required = false) String mode,
            HttpSession session,
            Model model
    ) {
        return interviewPageMvcService.train(
                topic,
                group,
                important,
                onlyWrong,
                shuffle,
                weakTopics,
                ordered,
                mode,
                session,
                model
        );
    }

    @PostMapping("/start")
    public String start(
            @Valid @ModelAttribute StartSessionRequest request,
            HttpSession session
    ) {
        return interviewFlowMvcService.start(request, session);
    }

    @PostMapping("/review/due")
    public String startDueReview(HttpSession session) {
        return interviewFlowMvcService.startDueReview(session);
    }

    @PostMapping("/study-confirm")
    public String studyConfirm(HttpSession session) {
        return interviewFlowMvcService.studyConfirm(session);
    }

    /** Раскрывает эталон, сохраняя собственный ответ для сравнения и без JavaScript. */
    @PostMapping("/flashcard-reveal")
    public String flashcardReveal(
            @RequestParam("questionId") @Positive long questionId,
            @RequestParam(name = "presentationId", required = false)
            @Size(max = QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH) String presentationId,
            @RequestParam(value = "typedAnswer", required = false) @Size(max = 100000) String typedAnswer,
            HttpSession session) {
        return interviewFlowMvcService.flashcardReveal(questionId, presentationId, typedAnswer, session);
    }

    @PostMapping("/flashcard-grade")
    public String flashcardGrade(
            @RequestParam("questionId") @Positive long questionId,
            @RequestParam(name = "presentationId", required = false)
            @Size(max = QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH) String presentationId,
            @RequestParam("grade") @Min(0) @Max(5) int grade,
            HttpSession session
    ) {
        return interviewFlowMvcService.flashcardGrade(questionId, presentationId, grade, session);
    }

    @PostMapping("/finish")
    public String finish(
            @RequestParam(name = "interviewId", required = false) String interviewId,
            HttpSession session) {
        return interviewFlowMvcService.finish(interviewId, session);
    }

    @PostMapping("/skip")
    public String skip(
            @RequestParam("questionId") @Positive long questionId,
            @RequestParam(name = "presentationId", required = false)
            @Size(max = QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH) String presentationId,
            HttpSession session,
            Model model
    ) {
        return interviewFlowMvcService.skip(questionId, presentationId, session, model);
    }

    @PostMapping("/pause")
    public String pause(
            @RequestParam(name = "interviewId", required = false) String interviewId,
            @RequestParam(value = "weakTopics", required = false) Boolean weakTopics,
            @RequestParam(value = "important", required = false) Boolean important,
            @RequestParam(value = "onlyWrong", required = false) Boolean onlyWrong,
            @RequestParam(value = "topic", required = false) String topic,
            @RequestParam(value = "group", required = false) String group,
            @RequestParam(value = "ordered", required = false) Boolean ordered,
            @RequestParam(value = "questionId", required = false) @Positive Long questionId,
            HttpSession session
    ) {
        return interviewFlowMvcService.pause(interviewId, session,
                new InterviewFlowMvcService.BrowseTarget(weakTopics, important, onlyWrong, topic, group, ordered, questionId));
    }

    @PostMapping("/resume")
    public String resume(HttpSession session) {
        return interviewFlowMvcService.resume(session);
    }

    @PostMapping("/pause/discard")
    public String discardPaused() {
        return interviewFlowMvcService.discardPaused();
    }

    @GetMapping("/session-summary")
    public String sessionSummary(HttpSession session, Model model) {
        return interviewFlowMvcService.sessionSummary(session, model);
    }

    @GetMapping(value = {"/practice", "/review"}, params = {"submitted", "questionId"})
    public String recordedAnswer(
            @RequestParam("submitted") @Size(min = 1, max = QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH) String id,
            @RequestParam(name = "weakTopics", required = false) Boolean weakTopics,
            @ModelAttribute SubmitAnswerRequest request, HttpServletRequest httpRequest, HttpSession session, Model model
    ) {
        if (httpRequest.getRequestURI().endsWith("/review")) request.setOnlyWrong(true);
        return interviewFlowMvcService.recordedAnswer(request.setPresentationId(id), weakTopics, session, model);
    }

    @PostMapping("/practice/retry")
    public String retryQuestion(
            @RequestParam("questionId") @Positive long questionId,
            @RequestParam("presentationId") @Size(min = 1, max = QuizConstants.CLIENT_ATTEMPT_ID_MAX_LENGTH) String id,
            @Valid @ModelAttribute StartSessionRequest request, HttpSession session
    ) {
        return interviewFlowMvcService.retryQuestion(questionId, id, request, session);
    }

    @PostMapping("/answer")
    public String answer(
            @Valid @ModelAttribute SubmitAnswerRequest request,
            @RequestParam(name = "weakTopics", required = false) Boolean weakTopics,
            HttpSession session,
            Model model
    ) {
        model.addAttribute("weakTopics", Boolean.TRUE.equals(weakTopics));
        return interviewFlowMvcService.answer(request, session, model);
    }

    /** No-JS / progressive: дневная цель (форма на /settings). JS — POST /api/streak/goal. */
    @PostMapping("/streak/goal")
    public String updateDailyGoal(
            @RequestParam("goal") @Min(1) @Max(100) int goal,
            @RequestParam(value = "returnTo", required = false) String returnTo
    ) {
        return interviewPageMvcService.updateDailyGoal(goal, returnTo);
    }

    private String renderTrainingEntry(
            String topic,
            String group,
            Boolean important,
            Boolean onlyWrong,
            Boolean shuffle,
            Boolean weakTopics,
            Boolean ordered,
            Long excludeQuestionId,
            Long questionId,
            String mode,
            HttpSession session,
            Model model
    ) {
        return interviewPageMvcService.index(
                topic,
                group,
                important,
                onlyWrong,
                shuffle,
                weakTopics,
                ordered,
                excludeQuestionId,
                questionId,
                mode,
                session,
                model
        );
    }

    /**
     * Очистка банка вариантов. Доступ гейтит security-цепочка
     * ({@code SecurityConfig#hasSensitiveAccess}: валидный {@code X-Admin-Token}
     * или {@code ROLE_ADMIN}) — контроллер повторную проверку не делает.
     */
    @PostMapping("/settings/reset-options")
    public String resetOptions(RedirectAttributes redirectAttributes) {
        int deleted = adminMaintenanceService.clearOptions();
        redirectAttributes.addFlashAttribute("resetDeleted", deleted);
        return "redirect:/settings";
    }

    @GetMapping("/stats")
    public String stats(
            @RequestParam(value = "topic", required = false) String topic,
            @RequestParam(value = "group", required = false) String group,
            @RequestParam(value = "important", required = false) Boolean important,
            @RequestParam(value = "onlyWrong", required = false) Boolean onlyWrong,
            @RequestParam(value = "ordered", required = false) Boolean ordered,
            @RequestParam(value = "q", required = false) String query,
            @RequestParam(value = "sort", required = false) String sort,
            @RequestParam(value = "dir", required = false) String dir,
            @RequestParam(value = "rows", required = false) String rows,
            Model model
    ) {
        return interviewPageMvcService.stats(
                topic,
                group,
                important,
                onlyWrong,
                ordered,
                query,
                sort,
                dir,
                rows,
                model
        );
    }

    /**
     * Каталог тем — полноценный адрес первого уровня, а не якорь внутри аналитики.
     *
     * <p>Отбор живёт в адресе, а не в скрипте: страницу с найденным набором можно
     * сохранить и переслать, а без JS форма работает обычной GET-отправкой.
     */
    @GetMapping("/topics")
    public String topics(
            @RequestParam(value = "q", required = false) String query,
            @RequestParam(value = "state", required = false) String topicState,
            Model model) {
        return interviewPageMvcService.topics(query, topicState, model);
    }

    @GetMapping("/bookmarks")
    public String bookmarks(
            @RequestParam(value = "q", required = false) String query,
            @RequestParam(value = "group", required = false) String group,
            @RequestParam(value = "note", required = false) String note,
            @RequestParam(value = "sort", required = false) String sort,
            Model model
    ) {
        return interviewPageMvcService.bookmarks(query, group, note, sort, model);
    }

    @PostMapping("/bookmarks/note")
    public String saveBookmarkNote(
            @RequestParam("questionId") @Positive long questionId,
            @RequestParam(value = "note", required = false) String note,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        preserveBookmarkFilters(request, redirectAttributes);
        return interviewPageMvcService.saveBookmarkNote(questionId, note, redirectAttributes);
    }

    /**
     * Заметка к вопросу с экрана тренировки: сохранить и вернуться к тому же вопросу.
     *
     * <p>Форма — обычная, без JS: на экране вопроса заметку пишут в самый неудобный
     * для скриптов момент (посреди сессии), и терять текст из-за выключенного JS
     * недопустимо. Скрипт перехватывает отправку и сохраняет через тот же API, что
     * заметки закладок, — одна реализация на два экрана.
     */
    @PostMapping("/question/note")
    public String saveQuestionNote(
            @RequestParam("questionId") @Positive long questionId,
            @RequestParam(value = "note", required = false) String note,
            RedirectAttributes redirectAttributes
    ) {
        return interviewPageMvcService.saveQuestionNote(questionId, note, redirectAttributes);
    }

    @PostMapping("/bookmarks/remove")
    public String removeBookmark(
            @RequestParam("questionId") @Positive long questionId,
            HttpServletRequest request,
            RedirectAttributes redirectAttributes
    ) {
        preserveBookmarkFilters(request, redirectAttributes);
        return interviewPageMvcService.removeBookmark(questionId, redirectAttributes);
    }

    /** Keep the server-form return inside the same collection and filter context. */
    private void preserveBookmarkFilters(HttpServletRequest request, RedirectAttributes redirectAttributes) {
        addBookmarkFilter(redirectAttributes, "q", request.getParameter("returnQuery"));
        addBookmarkFilter(redirectAttributes, "group", request.getParameter("returnGroup"));
        addBookmarkFilter(redirectAttributes, "note", request.getParameter("returnNote"));
        addBookmarkFilter(redirectAttributes, "sort", request.getParameter("returnSort"));
    }

    private void addBookmarkFilter(RedirectAttributes redirectAttributes, String name, String value) {
        if (value != null && !value.isBlank()) {
            redirectAttributes.addAttribute(name, value);
        }
    }

}
