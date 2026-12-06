CREATE TABLE scores(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    session_id UUID NOT NULL,
    user_id UUID NOT NULL,
    score INTEGER NOT NULL DEFAULT 0,


    CONSTRAINT fk_scores_session_id FOREIGN KEY (session_id) REFERENCES game_session(id),
    CONSTRAINT fk_scores_user_id FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT unique_session_user UNIQUE (session_id,user_id)
);