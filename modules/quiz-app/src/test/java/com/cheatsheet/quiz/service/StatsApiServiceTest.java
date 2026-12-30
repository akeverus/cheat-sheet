package com.cheatsheet.quiz.service;

import com.cheatsheet.quiz.feature.interview.dto.response.progress.InterviewStatsResponse;
import com.cheatsheet.quiz.feature.interview.dto.response.progress.TopicMapResponse;
import com.cheatsheet.quiz.feature.interview.dto.response.progress.TopicStatsResponse;
import com.cheatsheet.quiz.api.mapper.response.StatsApiMapper;
import com.cheatsheet.quiz.feature.interview.service.facade.InterviewFacade;
import com.cheatsheet.quiz.feature.interview.usecase.stats.StatsApiService;
import com.cheatsheet.quiz.domain.InterviewFilter;
import com.cheatsheet.quiz.domain.InterviewStats;
import com.cheatsheet.quiz.domain.TopicMap;
import com.cheatsheet.quiz.domain.TopicStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StatsApiServiceTest {

    @Mock
    private InterviewFacade facade;
    @Mock
    private StatsApiMapper statsApiMapper;

    private StatsApiService service;

    @BeforeEach
    void setUp() {
        service = new StatsApiService(facade, statsApiMapper);
    }

    @Test
    void topicMapResponseIncludesFullCountsAndOnlyVisibleCells() {
        var map = new TopicMap(List.of(TopicMap.QuestionProgress.IN_PROGRESS), 1, 2, 3, 1);
        when(facade.getTopicMap("java")).thenReturn(map);

        var response = service.toTopicMapHttpResponse("java");
        assertThat(response.getBody()).isEqualTo(new TopicMapResponse(map.cells(), 7, 1, 2, 3, 1, true));
    }

    @Test
    void buildStatsResponseNormalizesFilterAndMapsResponse() {
        InterviewStats domainStats = new InterviewStats(20, 5, 2, 9, 33, 7);
        InterviewStatsResponse mapped = new InterviewStatsResponse(20, 5, 2, 9, 33, 7);
        StatsApiService.StatsCommand command = new StatsApiService.StatsCommand(
                "  java  ",
                "  core ",
                true,
                false
        );
        when(facade.getStats(any())).thenReturn(domainStats);
        when(statsApiMapper.toResponse(domainStats)).thenReturn(mapped);

        InterviewStatsResponse response = service.buildStatsResponse(command);

        assertThat(response).isEqualTo(mapped);
        ArgumentCaptor<InterviewFilter> captor = ArgumentCaptor.forClass(InterviewFilter.class);
        verify(facade).getStats(captor.capture());
        InterviewFilter filter = captor.getValue();
        assertThat(filter.topic()).isEqualTo("java");
        assertThat(filter.group()).isEqualTo("core");
        assertThat(filter.importantOnly()).isTrue();
        assertThat(filter.onlyWrong()).isFalse();
        // Порядок выдачи на агрегат не влияет: shuffle не должен обнулять тему.
        assertThat(filter.shuffle()).isNull();
        assertThat(filter.effectiveTopic()).isEqualTo("java");
        verify(statsApiMapper).toResponse(domainStats);
    }

    @Test
    void buildTopicStatsResponseMapsFacadeResult() {
        List<TopicStats> domain = List.of(
                new TopicStats("java", 10, 3, 1, 4, 20, 5, 0.0),
                new TopicStats("spring", 8, 2, 0, 3, 15, 4, 0.0)
        );
        List<TopicStatsResponse> mapped = List.of(
                new TopicStatsResponse("java", 10, 3, 1, 4, 20, 5),
                new TopicStatsResponse("spring", 8, 2, 0, 3, 15, 4)
        );
        when(facade.getTopicStats()).thenReturn(domain);
        when(statsApiMapper.toTopicResponses(domain)).thenReturn(mapped);

        List<TopicStatsResponse> response = service.buildTopicStatsResponse();

        assertThat(response).isEqualTo(mapped);
        verify(facade).getTopicStats();
        verify(statsApiMapper).toTopicResponses(domain);
    }

    @Test
    void toStatsHttpResponseWrapsPayloadWithOkStatus() {
        InterviewStats domainStats = new InterviewStats(10, 2, 1, 4, 18, 5);
        InterviewStatsResponse mapped = new InterviewStatsResponse(10, 2, 1, 4, 18, 5);
        StatsApiService.StatsCommand command = new StatsApiService.StatsCommand(
                "java", "core", true, false
        );
        when(facade.getStats(any())).thenReturn(domainStats);
        when(statsApiMapper.toResponse(domainStats)).thenReturn(mapped);

        ResponseEntity<InterviewStatsResponse> response = service.toStatsHttpResponse(command);

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mapped);
    }

    @Test
    void toTopicStatsHttpResponseWrapsPayloadWithOkStatus() {
        List<TopicStats> domain = List.of(new TopicStats("java", 10, 3, 1, 4, 20, 5, 0.0));
        List<TopicStatsResponse> mapped = List.of(new TopicStatsResponse("java", 10, 3, 1, 4, 20, 5));
        when(facade.getTopicStats()).thenReturn(domain);
        when(statsApiMapper.toTopicResponses(domain)).thenReturn(mapped);

        ResponseEntity<List<TopicStatsResponse>> response = service.toTopicStatsHttpResponse();

        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isEqualTo(mapped);
    }
}
