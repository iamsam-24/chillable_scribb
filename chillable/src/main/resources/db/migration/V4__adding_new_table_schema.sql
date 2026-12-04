CREATE TYPE game_phase AS ENUM( 'WAITING',
    'CHOOSING',
    'GUESSING');

CREATE TABLE game_session(

    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    room_id UUID NOT NULL ,
    current_drawer_id UUID NOT NULL,
    current_round_id UUID NOT NULL,
    phase game_phase NOT NULL DEFAULT 'WAITING',
    phase_start_at TIMESTAMP(6)  ,
    phase_end_at TIMESTAMP(6)  ,
    is_active BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_game_session_room_id FOREIGN KEY (room_id) REFERENCES rooms(id),
    CONSTRAINT fk_game_session_current_round_id FOREIGN KEY (current_round_id) REFERENCES rounds(id),
    CONSTRAINT fk_game_session_current_drawer_id FOREIGN KEY (current_drawer_id) REFERENCES users(id)

)