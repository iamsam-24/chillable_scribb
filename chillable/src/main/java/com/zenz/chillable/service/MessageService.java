package com.zenz.chillable.service;

import com.zenz.chillable.dto.request.MessageRequest;
import com.zenz.chillable.dto.response.MessageResponse;
import com.zenz.chillable.entity.Message;
import com.zenz.chillable.entity.Room;
import com.zenz.chillable.entity.User;
import com.zenz.chillable.repository.MessageRepository;
import com.zenz.chillable.repository.RoomRepository;
import com.zenz.chillable.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;

    public MessageService(MessageRepository messageRepository, UserRepository userRepository, RoomRepository roomRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
    }

    @Transactional
    public MessageResponse sendMessage(MessageRequest request,UUID userId, UUID roomId){


        User user= userRepository.findById(userId).orElseThrow(
                ()-> new RuntimeException("User not found")
        );

        Room room = roomRepository.findById(roomId).
                orElseThrow(()->
                        new RuntimeException("Room does not exists"));

        //check if the user exists in the same room

        if(!user.getRooms().contains(room)){
            throw new RuntimeException("user is not in this room ");
        }


        Message message=new Message();
        message.setRoom(room);
        message.setUser(user);
        message.setCreated_at(LocalDateTime.now());
        message.setContent(request.getContent());
        message.setMessage_type(request.getMessage_type());



        messageRepository.save(message);
        return MessageResponse.from(message);


    }

    @Transactional
    public Message get(UUID id){
        return messageRepository.findById(id).orElseThrow(()-> new RuntimeException("Message not found"));
    }
}
