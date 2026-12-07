package com.zenz.chillable.repository;

import com.zenz.chillable.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface MessageRepository extends JpaRepository<Message, UUID> {

//doing to get the message history
@Query(
        value = """
        SELECT * FROM message 
        WHERE room_id=:roomId
     
""",nativeQuery = true
)

    List<Message> findAllByRoomId (@Param("roomId") UUID roomId);
    boolean existsByRounds_IdAndUser_IdAndContentIgnoreCaseAndIdNot(UUID roundId,
                                                           UUID userId,
                                                           String content,
                                                           UUID messageId);


}
