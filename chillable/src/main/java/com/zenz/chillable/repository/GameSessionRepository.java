package com.zenz.chillable.repository;

import com.zenz.chillable.entity.GameSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface GameSessionRepository extends JpaRepository<GameSession, UUID> {

    boolean existsByRoom_IdAndIsActiveTrue(UUID roomId);
    Optional<GameSession> findByCurrentRound_Id(UUID currentRoundId);
}
