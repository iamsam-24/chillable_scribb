package com.zenz.chillable.controller;


import com.zenz.chillable.dto.request.RoomRequest;
import com.zenz.chillable.dto.response.RoomResponse;
import com.zenz.chillable.entity.Room;
import com.zenz.chillable.service.RoomService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/room")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @PostMapping

    public ResponseEntity<RoomResponse> create(@RequestBody RoomRequest roomRequest){
        RoomResponse roomResponse= roomService.create(roomRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(roomResponse);
    }


    @PostMapping("/{roomId}/join/{userId}")

    public ResponseEntity<String> joinRoom(@PathVariable("roomId") UUID roomId,@PathVariable("userId") UUID userId){

        roomService.joinRoom(roomId, userId);

        return ResponseEntity.status(HttpStatus.OK).body("room joined successfully");
    }

    @GetMapping("/{id}")

    public ResponseEntity<RoomResponse> get(@PathVariable UUID id){
        return ResponseEntity.status(HttpStatus.OK).body(roomService.getRoom(id));
    }


    @DeleteMapping("/{roomId}/leave/{userId}")

    public ResponseEntity<String> leaveRoom(@PathVariable("roomId") UUID roomId,@PathVariable("userId") UUID userId){
        roomService.leaveRoom(roomId, userId);

        return ResponseEntity.status(HttpStatus.OK).body("you left the room");

    }




}
