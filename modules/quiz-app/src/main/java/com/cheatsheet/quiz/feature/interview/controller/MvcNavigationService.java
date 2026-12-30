package com.cheatsheet.quiz.feature.interview.controller;

import com.cheatsheet.quiz.domain.InterviewFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;

/**
 * Централизованный provider маршрутов и view-имен для MVC flow.
 *
 * <p>Позволяет убрать строковые литералы навигации из контроллеров
 * и держать единый контракт редиректов/шаблонов в одном месте.</p>
 */
@Component
public class MvcNavigationService {

    /**
     * Redirect на фокус-тренировку ({@code /practice}).
     */
    public String focusRedirect() {
        return "redirect:/practice";
    }

    /** В свободной тренировке фильтры хранятся в URL, поскольку сессии с очередью нет. */
    public String trainingRedirect(InterviewFilter filter, Boolean weakTopics) {
        return trainingRedirect(filter, weakTopics, null, null);
    }

    public String trainingRedirect(InterviewFilter filter, Boolean weakTopics, Long questionId, String submitted) {
        boolean review = questionId != null && Boolean.TRUE.equals(filter.onlyWrong());
        var uri = UriComponentsBuilder.fromPath(review ? "/review" : "/practice");
        if (questionId != null) uri.queryParam("questionId", questionId);
        if (filter.topic() != null) {
            uri.queryParam("topic", UriUtils.encode(filter.topic(), StandardCharsets.UTF_8));
        }
        if (filter.group() != null) {
            uri.queryParam("group", UriUtils.encode(filter.group(), StandardCharsets.UTF_8));
        }
        if (Boolean.TRUE.equals(filter.importantOnly())) {
            uri.queryParam("important", true);
        }
        if (Boolean.TRUE.equals(filter.onlyWrong())) {
            uri.queryParam("onlyWrong", true);
        }
        if (filter.isShuffled()) {
            uri.queryParam("shuffle", true);
        }
        if (Boolean.TRUE.equals(weakTopics)) {
            uri.queryParam("weakTopics", true);
        }
        if (!filter.isOrdered()) {
            uri.queryParam("ordered", false);
        }
        if (submitted != null) uri.queryParam("submitted", submitted);
        return "redirect:" + uri.build(true).toUriString();
    }

    /**
     * Redirect на фокус-страницу С ЗАКРЕПЛЁННЫМ вопросом.
     *
     * <p>Обычный {@link #focusRedirect()} возвращает «на экран вопроса», и в сессии
     * этого достаточно: вопрос выбирает сама сессия. Вне сессии (просмотр банка)
     * тот же адрес выдал бы СЛЕДУЮЩИЙ вопрос — то есть человек, записавший заметку,
     * терял бы вопрос, к которому её писал. Закрепление адресом решает оба случая
     * одним путём: в сессии параметр игнорируется (вопрос берётся из неё), вне
     * сессии — возвращает ровно на тот вопрос.
     */
    public String focusQuestionRedirect(long questionId) {
        return "redirect:/practice?questionId=" + questionId;
    }

    /**
     * View хаба «Сегодня» ({@code /}).
     */
    public String homeView() {
        return "home";
    }

    /**
     * Redirect на хаб «Сегодня».
     */
    public String homeRedirect() {
        return "redirect:/";
    }

    /**
     * Redirect к странице итогов сессии.
     */
    public String sessionSummaryRedirect() {
        return "redirect:/session-summary";
    }

    /**
     * View фокус-тренировки.
     */
    public String focusView() {
        return "focus-training";
    }

    /**
     * View страницы настроек.
     */
    public String settingsView() {
        return "settings";
    }

    /**
     * View поверхности session-start «Собрать сессию» (UXD-001): конструктор
     * выделен из вкладок /settings в собственный маршрут /train.
     */
    public String trainView() {
        return "train";
    }

    /**
     * View страницы результата ответа.
     */
    public String resultView() {
        return "result";
    }

    /**
     * View страницы статистики.
     */
    public String statsView() {
        return "stats";
    }

    /**
     * View каталога тем — навигация по банку, а не срез аналитики.
     */
    public String topicsView() {
        return "topics";
    }

    /**
     * View страницы закладок и заметок (UI-014).
     */
    public String bookmarksView() {
        return "bookmarks";
    }

    /**
     * View страницы summary завершенной сессии.
     */
    public String sessionSummaryView() {
        return "session-summary";
    }
}
