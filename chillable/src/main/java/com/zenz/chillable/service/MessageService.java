package com.zenz.chillable.service;

import com.zenz.chillable.dto.request.MessageRequest;
import com.zenz.chillable.dto.response.MessageResponse;
import com.zenz.chillable.entity.Message;
import com.zenz.chillable.entity.Room;
import com.zenz.chillable.entity.Rounds;
import com.zenz.chillable.entity.User;
import com.zenz.chillable.repository.MessageRepository;
import com.zenz.chillable.repository.RoomRepository;
import com.zenz.chillable.repository.RoundRepository;
import com.zenz.chillable.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final RoundRepository roundRepository;

    public MessageService(MessageRepository messageRepository,
                          UserRepository userRepository
                          ,RoomRepository roomRepository,
                          RoundRepository roundRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.roundRepository = roundRepository;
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
        Rounds round=roundRepository.findById(null).
                orElseThrow(()->
                        new RuntimeException("No rounds found"));

        if(!user.getRooms().contains(room)){
            throw new RuntimeException("user is not in this room ");
        }


        Message message=new Message();
        message.setRoom(room);
        message.setUser(user);
        message.setRounds(null);
        message.setCreated_at(LocalDateTime.now());
        message.setContent(request.getContent());
        message.setMessage_type(request.getMessage_type());



        messageRepository.save(message);
        return MessageResponse.from(message);


    }

    @Transactional
    public MessageResponse getMesssage(UUID id){

        Message message=messageRepository.findById(id)
                .orElseThrow(()->
                        new RuntimeException("Message not found")
                        );

        return MessageResponse.from(message);

    }


    //we do not need user id to check for the message we just need the older messages from
    //the particular room in which we are present so we check message repo find by id only for the room id
    @Transactional
    public List<MessageResponse> messageHistory( UUID roomId){


        Room room = roomRepository.findById(roomId).
                orElseThrow(()->
                        new RuntimeException("Room does not exists"));

        //check if the user exists in the same room

//        if(!user.getRooms().contains(room)){
//            throw new RuntimeException("user is not in this room ");
//        }
        //doing this for the first time getting the message history


        List<Message> messages= messageRepository.findAllByRoomId(roomId);
                return messages.stream().map(MessageResponse::from).toList();







    }
}
