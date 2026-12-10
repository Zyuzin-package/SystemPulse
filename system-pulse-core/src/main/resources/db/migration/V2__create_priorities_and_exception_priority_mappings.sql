ALTER TABLE raw_log_events RENAME TO raw_error_log_exceptions;

CREATE TABLE priorities (
    code VARCHAR(2) PRIMARY KEY,
    sort_order SMALLINT NOT NULL UNIQUE
);

INSERT INTO priorities (code, sort_order)
VALUES
    ('P1', 1),
    ('P2', 2),
    ('P3', 3),
    ('P4', 4),
    ('P5', 5);

CREATE TABLE exception_priority_mappings (
    exception_class VARCHAR(1024) PRIMARY KEY,
    priority_code VARCHAR(2) NOT NULL REFERENCES priorities (code),
    should_notify BOOLEAN NOT NULL
);
