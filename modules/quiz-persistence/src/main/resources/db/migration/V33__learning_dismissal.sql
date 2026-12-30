CREATE TABLE learning_dismissal (
    owner_key text NOT NULL,
    skill text NOT NULL,
    version integer NOT NULL,
    question_id bigint NOT NULL REFERENCES questions(id) ON DELETE CASCADE,
    action text NOT NULL,
    PRIMARY KEY (owner_key, skill, version, action)
);
