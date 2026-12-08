package com.zenz.chillable.repository;

import com.zenz.chillable.entity.Rounds;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface RoundRepository extends JpaRepository<Rounds, UUID> {

    @Query(
            value = """
            SELECT * FROM rounds
            WHERE room_id=:roomId
            AND round_played=false
""",nativeQuery = true
    )
    List<Rounds> findUnplayedRoundsByRoomId(@Param("roomId") UUID roomId);
}
