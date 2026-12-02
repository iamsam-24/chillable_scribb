package com.zenz.chillable.service;


import com.zenz.chillable.dto.request.RoomRequest;
import com.zenz.chillable.dto.response.RoomResponse;
import com.zenz.chillable.entity.Room;
import com.zenz.chillable.entity.User;
import com.zenz.chillable.repository.RoomRepository;
import com.zenz.chillable.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;


    //first we should validate the user that it exist to create the room

    @Transactional
    public RoomResponse create(RoomRequest roomRequest){


        //get the user

        User user = userRepository.findById(roomRequest.getUserId())
                .orElseThrow(()->
                new RuntimeException("User not found"));

        Room room = new Room();
        room.setCreated_at(LocalDateTime.now());
        room.setName(roomRequest.getName());
        room.setUser(user);

        //this for the relationship of room membeership
        //ading user to the room
        Room savedRoom=roomRepository.save(room);
        user.getRooms().add(savedRoom);
        userRepository.save(user);

        return RoomResponse.from(savedRoom);
    }

    @Transactional
    public RoomResponse getRoom(UUID id){

        Room room = roomRepository.findById(id).
                orElseThrow(
                        ()-> new RuntimeException("Room not found ")
                );

        return RoomResponse.from(room);

    }

    @Transactional
    public void joinRoom(UUID roomId,UUID userId){

        //find the room it exists or not
        Room room =
        roomRepository.findById(roomId)
                .orElseThrow(()->
                        new RuntimeException("Room does not exists")
        );

        User user=
                userRepository.findById(userId)
                        .orElseThrow(()->
                                new RuntimeException("User does not exists")

                );


        //here we are adding the user to the room creating the membership between the user and the room
        user.getRooms().add(room);
        // and then saving the user
        userRepository.save(user);



    }

    @Transactional
    public void leaveRoom(UUID roomId,UUID userId){
        Room room = roomRepository.findById(roomId).orElseThrow(
                ()->
                        new RuntimeException("Room does not exists")
        );

        User user= userRepository.findById(userId).orElseThrow(
                ()-> new RuntimeException("user does not exists")
        );

        user.getRooms().remove(room);
        userRepository.save(user);

    }
}
