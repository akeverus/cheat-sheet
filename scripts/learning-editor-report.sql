\set ON_ERROR_STOP on
BEGIN READ ONLY;

-- Отчёт запускает администратор от имени владельца базы.
SELECT pg_has_role(current_user, datdba, 'USAGE') AS can_report
FROM pg_catalog.pg_database WHERE datname = current_database()
\gset

\if :can_report
WITH shows AS (
    SELECT s.owner_key, s.skill, s.version, s.revision_id, 'A' AS stage,
           s.shown_at, a.created_at AS answered_at, a.id AS attempt_id,
           CASE WHEN a.outcome IN ('CORRECT', 'WRONG') THEN a.outcome = 'CORRECT' END AS correct,
           s.confidence, s.display_order::text AS alternative,
           false AS hinted, a.outcome IN ('SKIP', 'UNKNOWN') AS skipped
    FROM public.learning_show s
    LEFT JOIN public.attempt a ON a.owner_key = s.owner_key AND a.idempotency_key = s.attempt_key
        AND a.question_id = s.question_id AND a.question_revision_id = s.revision_id
    WHERE a.outcome IS DISTINCT FROM 'SELF_ASSESSED'

    UNION ALL

    SELECT owner_key, skill, version, revision_id, stage, started_at, completed_at, NULL,
           CASE WHEN completed_at IS NOT NULL THEN correct END, confidence,
           CASE WHEN stage = 'A' AND choice IN ('0','1','2','3') THEN choice
                WHEN stage IN ('B','C') AND choice IN ('A','B','C','D') THEN choice END,
           hinted_at IS NOT NULL, skipped_at IS NOT NULL AND completed_at IS NULL
    FROM public.learning_exercise
    WHERE stage IN ('A','B','C')
), ranked AS (
    -- Первым считаем завершённый ответ, даже если предыдущий показ остался без ответа.
    SELECT *, correct IS NOT NULL AND row_number() OVER (
        PARTITION BY owner_key, skill, version, revision_id, stage
        ORDER BY correct IS NULL, answered_at, shown_at, attempt_id
    ) = 1 AS first_answer
    FROM shows
), totals AS (
    SELECT skill, version, revision_id, stage, count(DISTINCT owner_key) AS learners,
           count(*) AS starts, count(*) FILTER (WHERE skipped) AS skips,
           count(*) FILTER (WHERE correct IS NULL) AS unanswered,
           count(*) FILTER (WHERE hinted) AS hints,
           count(*) FILTER (WHERE first_answer) AS answers,
           count(*) FILTER (WHERE first_answer AND hinted) AS assisted,
           count(*) FILTER (WHERE first_answer AND hinted AND NOT correct) AS assisted_errors,
           count(*) FILTER (WHERE first_answer AND NOT hinted AND NOT correct) AS errors,
           count(confidence) FILTER (WHERE first_answer) AS marked,
           count(*) FILTER (WHERE first_answer AND confidence) AS confident,
           count(*) FILTER (WHERE first_answer AND confidence AND NOT correct) AS confident_errors,
           count(alternative) FILTER (WHERE first_answer AND NOT hinted) AS choices
    FROM ranked
    GROUP BY skill, version, revision_id, stage
), metrics AS (
    SELECT skill, version, revision_id, stage, learners, starts, answers, metric, numerator, denominator
    FROM totals
    CROSS JOIN LATERAL (VALUES
        ('Пропуски', skips, starts, true),
        ('Без ответа, включая пропуски', unanswered, starts, true),
        ('Открыли подсказку', hints, starts, stage <> 'A'),
        ('Ошибки без подсказки', errors, answers - assisted, true),
        ('Ошибки с подсказкой', assisted_errors, assisted, stage <> 'A'),
        ('Указали уверенность', marked, answers, stage = 'A'),
        ('Уверенные ошибки', confident_errors, confident, stage = 'A'),
        ('Известен вариант без подсказки', choices, answers - assisted, true)
    ) AS m(metric, numerator, denominator, applicable)
    WHERE applicable

    UNION ALL

    SELECT skill, version, revision_id, stage, learners, starts, answers,
           'Выбрали вариант ' || alternative, count(*), choices
    FROM ranked JOIN totals USING (skill, version, revision_id, stage)
    WHERE first_answer AND NOT hinted AND alternative IS NOT NULL
    GROUP BY skill, version, revision_id, stage, learners, starts, answers, alternative, choices
)
SELECT *, CASE WHEN denominator = 0 THEN 'Пока нет данных'
               WHEN learners < 5 OR denominator < 5 THEN 'Мало данных'
               ELSE 'Для рассмотрения' END AS status
FROM metrics
\if :{?editor_export}
WHERE learners >= 5 AND denominator >= 5
\endif
ORDER BY skill, version, revision_id, stage, metric;
\else
\warn Требуются права владельца базы.
\endif
ROLLBACK;
