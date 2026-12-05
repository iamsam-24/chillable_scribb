package com.zenz.chillable.service;

import com.zenz.chillable.dto.request.GameSessionRequest;
import com.zenz.chillable.dto.response.GameSessionResponse;
import com.zenz.chillable.entity.*;
import com.zenz.chillable.repository.GameSessionRepository;
import com.zenz.chillable.repository.RoomRepository;
import com.zenz.chillable.repository.RoundRepository;
import com.zenz.chillable.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class GameSessionService {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final GameSessionRepository gameSessionRepository;
    private final RoundRepository roundRepository;

    @Transactional
    public GameSessionResponse createSession(UUID roomId, UUID current_drawer_id,UUID current_round_id){

        //finding the room
        Room room= roomRepository.findById(roomId)
                .orElseThrow(()->
                        new RuntimeException("No room found"));

        User user =userRepository.findById(current_drawer_id)
                .orElseThrow(()->
                        new RuntimeException("current drawer not found"));
        Rounds rounds=roundRepository.findById(current_round_id)
                .orElseThrow(()->
                        new RuntimeException("No round exists"));

        if(!user.getRooms().contains(room)){
            throw new RuntimeException("user in room not found");
        }
        if(!rounds.getRoom().getId().equals(roomId)){
            throw new RuntimeException("No round found in this room ");
        }



        GameSession session=new GameSession();
        session.setRoom(room);

         if(gameSessionRepository.existsByRoom_IdAndIsActiveTrue(roomId)){
             throw new RuntimeException("one session already exists");
         }

         LocalDateTime time= LocalDateTime.now();

         session.setCurrentDrawer(user);
        session.setCurrentRound(rounds);
        session.setPhase(GamePhase.CHOOSING);
        session.setPhaseStartAt(time);
        session.setPhaseEndAt(time.plusSeconds(15));
        session.setActive(true);
        session.setCreatedAt(time);

        gameSessionRepository.save(session);
        return GameSessionResponse.from(session);


    }

    //the core logic

    ///only drawer can choose the choice in 15 sec
    ///there will a start time till then after 15 sec everyone can message for ans

}
