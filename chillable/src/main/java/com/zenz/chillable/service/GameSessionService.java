package com.zenz.chillable.service;


import com.zenz.chillable.dto.response.GameSessionResponse;
import com.zenz.chillable.entity.*;
import com.zenz.chillable.repository.GameSessionRepository;
import com.zenz.chillable.repository.RoomRepository;
import com.zenz.chillable.repository.RoundRepository;
import com.zenz.chillable.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class GameSessionService {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final GameSessionRepository gameSessionRepository;
    private final RoundRepository roundRepository;

    @Transactional
    public GameSessionResponse createSession(UUID roomId,UUID current_round_id,UUID sessionId){

        //finding the room
        Room room= roomRepository.findById(roomId)
                .orElseThrow(()->
                        new RuntimeException("No room found"));


//        User user =userRepository.findById(current_drawer_id)
//                .orElseThrow(()->
//                        new RuntimeException("current drawer not found"));
        Rounds rounds=roundRepository.findById(current_round_id)
                .orElseThrow(()->
                        new RuntimeException("No round exists"));

//        if(!user.getRooms().contains(room)){
//            throw new RuntimeException("user in room not found");
//        }
        if(!rounds.getRoom().getId().equals(roomId)){
            throw new RuntimeException("No round found in this room ");
        }


        //fetching the member belonging to the room
        List<User > members= userRepository.findMembersByRoomIdInJoinOrder(roomId);
        if(members.isEmpty()){
            throw new RuntimeException("No members found in this room");
        }
        User firstDrawer=members.get(0);


        GameSession session=new GameSession();
        session.setRoom(room);

        if(gameSessionRepository.existsByRoom_IdAndIsActiveTrue(roomId)){
            throw new RuntimeException("one session already exists");
        }

        LocalDateTime time= LocalDateTime.now();

        session.setCurrentDrawer(firstDrawer);
        session.setCurrentRound(rounds);
        session.setPhase(GamePhase.CHOOSING);
        session.setPhaseStartAt(time);
        session.setPhaseEndAt(time.plusSeconds(45));
        session.setActive(true);
        session.setCreatedAt(time);

        gameSessionRepository.save(session);
        return GameSessionResponse.from(session);


    }

    //the core logic

    ///only drawer can choose the choice in 15 sec
    ///there will a start time till then after 15 sec everyone can message for ans



    @Transactional
    public User nextDrawer(UUID sessionId,UUID roomId){
        GameSession session =gameSessionRepository.findById(sessionId).
                orElseThrow(()->
                        new RuntimeException("No session found"));

        //veeerifyy if thee session belongg to the room
        if(!session.getRoom().getId().equals(roomId)){
            throw new RuntimeException("This session doees not belong to this room");
        }

        List<User> members=userRepository.findMembersByRoomIdInJoinOrder(roomId);

        int currentIdx=-1;
        for(int i =0;i< members.size();i++){
            if(members.get(i).getId().equals(session.getCurrentDrawer().getId())){
                currentIdx=i;
                break;
            }

        }
        //some edge cases
        if(members.isEmpty()){
            throw new RuntimeException("No member found");
        }
        if(currentIdx==-1){

            throw new RuntimeException("Invalid index");
        }

        int nextIdx= (currentIdx+1)% members.size();
        //this will easily supppose siize is 4 and index at 5 will geeet it to the 1st index easily no worries
        User nextDrawer=members.get(nextIdx);

       session.setCurrentDrawer(nextDrawer);

    return nextDrawer;


    }

}
