package com.zenz.chillable.repository;

import com.zenz.chillable.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {


    //this query is to fetch user as per there join time in order to rotate user accordingly

    @Query(
            value = """
                SELECT u.*
                FROM users u 
                JOIN room_membership rm ON rm.user_id=u.id
                WHERE rm.room_id=:roomId
                ORDER BY rm.joined_at ASC, u.id ASC
""",nativeQuery = true
    )
    List<User> findMembersByRoomIdInJoinOrder(@Param("room_id") UUID roomId);

}
//rm.roomid=:roomid psql to verify which memebership beelong to which user belongs to room

//i have not written this query took help from gpt might be able to write it sometime in future