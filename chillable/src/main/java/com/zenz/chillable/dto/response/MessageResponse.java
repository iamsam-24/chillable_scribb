package com.zenz.chillable.dto.response;


import com.zenz.chillable.entity.Message;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class MessageResponse {

    private UUID id;
    private UUID userId;
    private UUID roomId;
    private UUID roundId;

    private String content;

    private String message_type;


    public static MessageResponse from (Message message){
       return new MessageResponse(
               message.getId(),
               message.getUser().getId(),
               message.getRoom().getId(),
               message.getRounds() == null
                       ? null
                       : message.getRounds().getId(),
               message.getContent(),
               message.getMessage_type()
       );
    }


}
