package com.zenz.chillable.controller;


import com.zenz.chillable.dto.request.MessageRequest;
import com.zenz.chillable.dto.response.MessageResponse;
import com.zenz.chillable.entity.Message;
import com.zenz.chillable.service.MessageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/message")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping("/{roomId}/send/{userId}")


    public ResponseEntity<MessageResponse> sendMessage(@RequestBody MessageRequest request,@PathVariable("userId") UUID userId
            , @PathVariable("roomId") UUID roomId
             ){


        MessageResponse response= messageService.sendMessage(request, userId, roomId);
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageResponse> get(@PathVariable UUID id){
        return ResponseEntity.status(HttpStatus.OK).body(messageService.getMesssage(id));
    }

    @GetMapping("/{roomId}/getAll")

    public ResponseEntity<List<MessageResponse>> getAll(@PathVariable UUID roomId){
        return ResponseEntity.status(HttpStatus.OK).body(messageService.messageHistory(roomId));
    }



}
