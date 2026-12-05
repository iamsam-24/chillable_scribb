package com.zenz.chillable.dto.response;


import com.zenz.chillable.entity.GamePhase;
import com.zenz.chillable.entity.GameSession;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class GameSessionResponse {

    private UUID id;
    private UUID roomId;
    private UUID currentDrawerId;
    private UUID currentRoundId;
    private GamePhase phase;

    private LocalDateTime phaseStartAt;
    private LocalDateTime phaseEndAt;
    private boolean isActive;

    private LocalDateTime createdAt;


    public static GameSessionResponse from(GameSession session){
        return new GameSessionResponse(
                session.getId(),
                session.getRoom().getId(),
                session.getCurrentDrawer().getId(),
                session.getCurrentRound().getId(),
                session.getPhase(),
                session.getPhaseStartAt(),
                session.getPhaseEndAt(),
                session.isActive(),
                session.getCreatedAt()
        );
    }
}
