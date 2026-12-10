ALTER TABLE exception_priority_mappings
    ADD COLUMN rule_id VARCHAR(255),
    ADD COLUMN error_code VARCHAR(255),
    ADD COLUMN service_name VARCHAR(255),
    ADD COLUMN removed BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN rule_source VARCHAR(32) NOT NULL DEFAULT 'DATABASE';

UPDATE exception_priority_mappings
SET rule_id = 'legacy-' || md5(exception_class);

ALTER TABLE exception_priority_mappings
    ALTER COLUMN rule_id SET NOT NULL,
    ALTER COLUMN exception_class DROP NOT NULL,
    DROP CONSTRAINT exception_priority_mappings_pkey,
    ADD CONSTRAINT exception_priority_mappings_pkey PRIMARY KEY (rule_id),
    ADD CONSTRAINT exception_priority_mappings_match_condition_check
        CHECK (
            (exception_class IS NOT NULL AND error_code IS NULL)
            OR (exception_class IS NULL AND error_code IS NOT NULL)
        );
