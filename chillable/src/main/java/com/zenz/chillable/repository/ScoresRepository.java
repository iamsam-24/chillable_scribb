package com.zenz.chillable.repository;

import com.zenz.chillable.entity.Rounds;
import com.zenz.chillable.entity.Scores;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ScoresRepository extends JpaRepository<Scores, UUID> {
    Optional<Scores> findByGameSession_IdAndUser_Id(UUID sessionId,UUID userId);
}
