CREATE TABLE learning_exercise (
    owner_key text NOT NULL,
    skill text NOT NULL,
    version int NOT NULL,
    revision_id bigint NOT NULL REFERENCES question_revision(id) ON DELETE CASCADE,
    stage text NOT NULL,
    started_at bigint NOT NULL,
    hinted_at bigint,
    skipped_at bigint,
    completed_at bigint,
    prediction integer,
    choice text,
    correct boolean,
    PRIMARY KEY (owner_key, skill, version, stage)
);
