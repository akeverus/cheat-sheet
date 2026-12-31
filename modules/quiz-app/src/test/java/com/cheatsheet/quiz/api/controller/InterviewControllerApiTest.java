package com.cheatsheet.quiz.api.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.cheatsheet.quiz.TestInterviewPath;
import com.cheatsheet.quiz.domain.AnswerOption;
import com.cheatsheet.quiz.domain.InterviewSession;
import com.cheatsheet.quiz.domain.Question;
import com.cheatsheet.quiz.persistence.AnswerOptionRepository;
import com.cheatsheet.quiz.persistence.QuestionRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Интеграционные тесты для JSON-API эндпоинтов InterviewController:
 * /api/answer, /api/favorite, /api/streak, /api/confidence, /api/stats, /api/topic-stats.
 *
 * <p>AIR-cleanup: тесты /api/takeaway, /api/comparison, /api/code-trace,
 * /api/wrong-feedback удалены — эти AI-разбор эндпоинты вырезаны вместе с
 * провайдерами (OpenAI/DeepSeek), маппингов в InterviewApiController больше нет,
 * а запросы к ним отдавали 404 → тесты были мёртвыми.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class InterviewControllerApiTest {

    @DynamicPropertySource
    static void setInterviewPath(DynamicPropertyRegistry registry) {
        TestInterviewPath.register(registry);
    }

    @Autowired MockMvc mockMvc;
    @Autowired QuestionRepository questionRepository;
    @Autowired AnswerOptionRepository answerOptionRepository;

    /**
     * Возвращает первый доступный вопрос или скипает тест, если вопросов нет.
     */
    private Question firstQuestionOrSkip() {
        // Ищем вопрос через findById начиная с 1
        for (long id = 1; id <= 100; id++) {
            Optional<Question> q = questionRepository.findById(id);
            if (q.isPresent()) return q.get();
        }
        // Можно также попробовать через findAllQuestionIdsWithoutOptions()
        List<Long> ids = questionRepository.findAllQuestionIdsWithoutOptions();
        assumeTrue(!ids.isEmpty(), "Нет вопросов в тестовой БД");
        return questionRepository.findById(ids.get(0)).orElseThrow();
    }

    /** Минимальное JSON-тело для POST /api/answer. */
    private static String answerJson(long questionId, long optionId) {
        return "{\"questionId\":" + questionId + ",\"optionId\":" + optionId + "}";
    }

    @Test
    void apiAnswerReturnsCorrectStructure() throws Exception {
        long questionId = questionRepository.findQuestionIdsForSession(
                "programming/java-strings", null, null, 0L, 1).getFirst();
        AnswerOption selected = answerOptionRepository.findByQuestionId(questionId).getFirst();

        MvcResult result = mockMvc.perform(post("/api/answer")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(answerJson(questionId, selected.id())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.correct").isBoolean())
                .andExpect(jsonPath("$.correctOptionId").isNumber())
                .andExpect(jsonPath("$.selectedOptionId").value(selected.id()))
                .andExpect(jsonPath("$.answerHtml").isString())
                .andReturn();

        String body = result.getResponse().getContentAsString();
        assertThat(body).contains("correct");
    }

    @Test
    void apiFavoriteTogglesState() throws Exception {
        Question q = firstQuestionOrSkip();

        MvcResult result = mockMvc.perform(post("/api/favorite")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"questionId\":" + q.id() + "}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.favorite").isBoolean())
                .andExpect(jsonPath("$.questionId").value(q.id()))
                .andReturn();

        String body = result.getResponse().getContentAsString();
        assertThat(body).contains("favorite");
    }

    @Test
    void apiFavoriteWithNonExistentQuestionReturns404() throws Exception {
        mockMvc.perform(post("/api/favorite")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"questionId\":999999}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void apiStreakReturns200WithStreakData() throws Exception {
        mockMvc.perform(get("/api/streak"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.streak").exists())
                .andExpect(jsonPath("$.today").exists())
                .andExpect(jsonPath("$.goal").exists())
                .andExpect(jsonPath("$.goalReached").exists())
                .andExpect(jsonPath("$.correct").exists());
    }

    @Test
    void apiStatsReturnsAggregatedCounters() throws Exception {
        mockMvc.perform(get("/api/stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").isNumber())
                .andExpect(jsonPath("$.due").isNumber())
                .andExpect(jsonPath("$.learned").isNumber())
                .andExpect(jsonPath("$.correct").isNumber())
                .andExpect(jsonPath("$.wrong").isNumber());
    }

    @Test
    void apiTopicStatsReturnsArray() throws Exception {
        mockMvc.perform(get("/api/topic-stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void apiTopicStatsWhenNotEmptyContainsExpectedFields() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/topic-stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andReturn();

        String body = result.getResponse().getContentAsString();
        if (!"[]".equals(body.trim())) {
            assertThat(body).contains("\"topic\"");
            assertThat(body).contains("\"total\"");
            assertThat(body).contains("\"due\"");
            assertThat(body).contains("\"learned\"");
            assertThat(body).contains("\"correct\"");
            assertThat(body).contains("\"wrong\"");
            assertThat(body).contains("\"fresh\"");
        }
    }

    @Test
    void apiNextReturnsQuestionOrNoContent() throws Exception {
        MvcResult result = mockMvc.perform(get("/api/next"))
                .andReturn();
        int status = result.getResponse().getStatus();
        assertThat(status).isIn(200, 204);
        if (status == 200) {
            String body = result.getResponse().getContentAsString();
            assertThat(body).contains("questionId");
            assertThat(body).contains("questionText");
            assertThat(body).contains("options");
        }
    }

    @Test
    void apiNextWithInvalidExcludeQuestionIdReturnsValidationError() throws Exception {
        mockMvc.perform(get("/api/next")
                        .param("excludeQuestionId", "not-a-number"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.detail").value("Некорректные параметры запроса"))
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void apiConfidencePostReturns200() throws Exception {
        Question q = firstQuestionOrSkip();
        mockMvc.perform(post("/api/confidence")
                        .with(csrf())
                        .param("questionId", String.valueOf(q.id()))
                        .param("grade", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.questionId").value(q.id()))
                .andExpect(jsonPath("$.grade").value(5));
    }

    @Test
    void apiConfidenceWithInvalidGradeReturnsValidationError() throws Exception {
        Question q = firstQuestionOrSkip();

        mockMvc.perform(post("/api/confidence")
                        .with(csrf())
                        .param("questionId", String.valueOf(q.id()))
                        .param("grade", "0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.detail").value("Некорректные параметры запроса"))
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void apiConfidenceWithNonNumericGradeReturnsValidationError() throws Exception {
        Question q = firstQuestionOrSkip();

        mockMvc.perform(post("/api/confidence")
                        .with(csrf())
                        .param("questionId", String.valueOf(q.id()))
                        .param("grade", "abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.detail").value("Некорректные параметры запроса"))
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void apiConfidenceWithNonNumericQuestionIdReturnsValidationError() throws Exception {
        mockMvc.perform(post("/api/confidence")
                        .with(csrf())
                        .param("questionId", "abc")
                        .param("grade", "5"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.detail").value("Некорректные параметры запроса"))
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void apiConfidenceWithInvalidQuestionIdReturnsValidationError() throws Exception {
        mockMvc.perform(post("/api/confidence")
                        .with(csrf())
                        .param("questionId", "0")
                        .param("grade", "5"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.detail").value("Некорректные параметры запроса"))
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void apiAnswerWithInvalidQuestionIdReturns404() throws Exception {
        mockMvc.perform(post("/api/answer")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(answerJson(999999L, 1L)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("QUESTION_NOT_FOUND"));
    }

    @Test
    void apiAnswerWithInvalidOptionIdReturnsValidationError() throws Exception {
        Question q = firstQuestionOrSkip();

        mockMvc.perform(post("/api/answer")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(answerJson(q.id(), 0L)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"))
                .andExpect(jsonPath("$.detail").value("Некорректные параметры запроса"))
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void examResponseDoesNotExposeEvaluationBeforeSummary() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/start")
                        .with(csrf())
                        .session(session)
                        .param("mode", "EXAM")
                        .param("topic", "programming/java-strings")
                        .param("count", "20"))
                .andExpect(status().is3xxRedirection());

        InterviewSession interviewSession = (InterviewSession) session.getAttribute("interviewSession");
        assertThat(interviewSession).isNotNull();
        Long questionId = interviewSession.currentQuestionId();
        assertThat(questionId).isNotNull();
        AnswerOption selected = answerOptionRepository.findByQuestionId(questionId).stream()
                .filter(AnswerOption::correct)
                .findFirst()
                .orElseThrow();
        int total = interviewSession.getTotal();

        mockMvc.perform(post("/api/answer")
                        .with(csrf())
                        .session(session)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(answerJson(questionId, selected.id())))
                .andExpect(status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.content().json(
                        "{\"selectedOptionId\":" + selected.id() + ",\"finished\":" + (total == 1) + "}", true));
    }

    @Test
    void apiAnswerIncludesSessionCountersWhenSessionExists() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/start")
                        .with(csrf())
                        .session(session)
                        .param("mode", "MARATHON")
                        .param("topic", "programming/java-strings")
                        .param("count", "20"))
                .andExpect(status().is3xxRedirection());

        InterviewSession interviewSession = (InterviewSession) session.getAttribute("interviewSession");
        assertThat(interviewSession).isNotNull();
        Long questionId = interviewSession.currentQuestionId();
        assertThat(questionId).isNotNull();
        AnswerOption selected = answerOptionRepository.findByQuestionId(questionId).stream()
                .filter(AnswerOption::correct)
                .findFirst()
                .orElseThrow();
        int total = interviewSession.getTotal();

        mockMvc.perform(post("/api/answer")
                        .with(csrf())
                        .session(session)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(answerJson(questionId, selected.id())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.session").exists())
                .andExpect(jsonPath("$.session.index").value(1))
                .andExpect(jsonPath("$.session.total").value(total))
                .andExpect(jsonPath("$.session.correct").value(1))
                .andExpect(jsonPath("$.session.wrong").value(0))
                .andExpect(jsonPath("$.session.finished").value(total == 1));
    }
}
