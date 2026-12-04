ALTER TABLE choice
RENAME COLUMN question_id TO round_id;

ALTER TABLE message
RENAME COLUMN question_id TO round_id;
