CREATE TABLE learning_show (
    owner_key text NOT NULL,
    attempt_key text NOT NULL,
    question_id bigint NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    revision_id bigint NOT NULL,
    skill text NOT NULL,
    version int NOT NULL,
    shown_at bigint NOT NULL,
    confidence boolean,
    display_order int,
    PRIMARY KEY (owner_key, attempt_key)
);
