package com.cheatsheet.quiz.persistence;

import com.cheatsheet.quiz.domain.InterviewMode;
import com.cheatsheet.quiz.domain.PausedSessionInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Instant;
import java.util.Optional;
import java.util.concurrent.Executors;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

/**
 * Integration-тесты {@link PausedSessionRepository} на реальном PostgreSQL (FLOW-01).
 * Проверяют round-trip блоба, чтение метаданных без блоба, singleton-перезапись и очистку.
 */
class PausedSessionRepositoryTest extends AbstractPostgresRepositoryTest {

    private PausedSessionRepository repository;

    @BeforeEach
    void initRepository() {
        repository = new PausedSessionRepository(jdbcTemplate);
    }

    @Test
    void findReturnsEmptyWhenNoPause() {
        assertThat(repository.takeBlob()).isEmpty();
        assertThat(repository.findInfo()).isEmpty();
        assertThat(repository.exists()).isFalse();
    }

    @Test
    void takeBlobReturnsSameBytesOnlyOnce() {
        byte[] blob = {10, 20, 30, 40};
        repository.save(blob, InterviewMode.EXAM, "java", 12, 3, Instant.parse("2026-07-15T10:15:30Z"));

        assertThat(repository.exists()).isTrue();
        assertThat(repository.takeBlob()).isPresent().get().isEqualTo(blob);
        assertThat(repository.takeBlob()).isEmpty();
        assertThat(repository.findInfo()).isEmpty();
    }

    @Test
    void takeBlobOnlyConsumesCurrentOwnersPause() {
        try {
            OwnerContext.set("alice");
            repository.save(new byte[]{1}, InterviewMode.EXAM, "java", 10, 1, Instant.EPOCH);
            OwnerContext.set("bob");
            repository.save(new byte[]{2}, InterviewMode.STUDY, "sql", 5, 2, Instant.EPOCH);
            assertThat(repository.takeBlob()).get().isEqualTo(new byte[]{2});
            assertThat(repository.takeBlob()).isEmpty();
            OwnerContext.set("alice");
            assertThat(repository.takeBlob()).get().isEqualTo(new byte[]{1});
        } finally {
            OwnerContext.clear();
        }
    }

    @Test
    void concurrentResumesOnlyReturnOneCopy() throws Exception {
        byte[] blob = {1, 2};
        repository.save(blob, InterviewMode.EXAM, "java", 10, 1, Instant.EPOCH);

        var second = takeDuringTransaction(() -> assertThat(repository.takeBlob()).get().isEqualTo(blob));

        assertThat(second).isEmpty();
        assertThat(repository.exists()).isFalse();
    }

    @Test
    void resumeWaitingForSaveDoesNotConsumeReplacement() throws Exception {
        repository.save(new byte[]{1}, InterviewMode.EXAM, "java", 10, 1, Instant.EPOCH);
        byte[] replacement = {2};

        var resumed = takeDuringTransaction(() ->
                repository.save(replacement, InterviewMode.EXAM, "java", 10, 2, Instant.EPOCH));

        assertThat(resumed).isEmpty();
        assertThat(repository.takeBlob()).get().isEqualTo(replacement);
    }

    private Optional<byte[]> takeDuringTransaction(Runnable firstOperation) throws Exception {
        var source = (SingleConnectionDataSource) dataSource;
        var executor = Executors.newSingleThreadExecutor();
        try (var other = new SingleConnectionDataSource(
                source.getUrl(), source.getUsername(), source.getPassword(), true)) {
            var jdbc = new JdbcTemplate(other);
            var second = new PausedSessionRepository(jdbc);
            var pid = jdbc.queryForObject("SELECT pg_backend_pid()", Integer.class);
            var transaction = new TransactionTemplate(new DataSourceTransactionManager(dataSource));
            var pending = transaction.execute(status -> {
                firstOperation.run();
                var result = executor.submit(second::takeBlob);
                // Завершаем первую транзакцию, только когда второе соединение ждёт её блокировку.
                await().pollInSameThread().atMost(5, SECONDS).until(() -> jdbcTemplate.queryForObject(
                        "SELECT pg_backend_pid() = ANY(pg_blocking_pids(?))", Boolean.class, pid));
                return result;
            });
            return pending.get(5, SECONDS);
        } finally {
            executor.shutdownNow();
        }
    }

    @Test
    void saveThenFindInfoReturnsMetadata() {
        Instant pausedAt = Instant.parse("2026-07-15T10:15:30Z");
        repository.save(new byte[]{1}, InterviewMode.STUDY, "kafka", 20, 7, pausedAt);

        Optional<PausedSessionInfo> info = repository.findInfo();
        assertThat(info).isPresent();
        PausedSessionInfo value = info.get();
        assertThat(value.mode()).isEqualTo(InterviewMode.STUDY);
        assertThat(value.topic()).isEqualTo("kafka");
        assertThat(value.total()).isEqualTo(20);
        assertThat(value.answered()).isEqualTo(7);
        assertThat(value.pausedAt()).isEqualTo(pausedAt);
    }

    @Test
    void saveAllowsNullTopic() {
        repository.save(new byte[]{2}, InterviewMode.MARATHON, null, 50, 0, Instant.parse("2026-07-15T10:15:30Z"));

        assertThat(repository.findInfo()).isPresent().get()
                .satisfies(info -> assertThat(info.topic()).isNull());
    }

    @Test
    void saveTwiceOverwritesSingletonRow() {
        repository.save(new byte[]{1}, InterviewMode.EXAM, "java", 10, 1, Instant.parse("2026-07-15T10:00:00Z"));
        repository.save(new byte[]{9, 9}, InterviewMode.MARATHON, "kotlin", 30, 5, Instant.parse("2026-07-15T11:00:00Z"));

        // Осталась ровно одна строка — вторая пауза.
        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM paused_session", Integer.class);
        assertThat(count).isEqualTo(1);
        assertThat(repository.findInfo()).get().satisfies(info -> {
            assertThat(info.mode()).isEqualTo(InterviewMode.MARATHON);
            assertThat(info.topic()).isEqualTo("kotlin");
            assertThat(info.total()).isEqualTo(30);
            assertThat(info.answered()).isEqualTo(5);
        });
        assertThat(repository.takeBlob()).get().isEqualTo(new byte[]{9, 9});
    }

    @Test
    void clearRemovesPause() {
        repository.save(new byte[]{1}, InterviewMode.EXAM, "java", 10, 1, Instant.parse("2026-07-15T10:00:00Z"));
        repository.clear();

        assertThat(repository.exists()).isFalse();
        assertThat(repository.takeBlob()).isEmpty();
    }
}
