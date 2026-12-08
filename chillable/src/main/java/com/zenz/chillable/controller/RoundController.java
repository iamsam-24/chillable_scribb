package com.zenz.chillable.controller;

import com.zenz.chillable.dto.response.RoundResponse;
import com.zenz.chillable.service.RoundService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/round")
public class RoundController {
    private final RoundService roundService;

    public RoundController(RoundService roundService) {
        this.roundService = roundService;
    }

    @PostMapping("/{roundId}/verify/{messageId}/{sessionId}")

    public ResponseEntity<RoundResponse> verifyChoice(@PathVariable UUID roundId,
                                                      @PathVariable UUID messageId,
                                                      @PathVariable  UUID sessionId){
        return ResponseEntity.status(HttpStatus.OK).body(roundService.verifyChoice(roundId, messageId, sessionId));



    }
    @PostMapping("/{roomId}/rotate/{sessionId}/{roundId}")
    public ResponseEntity<RoundResponse> rotateRound(@PathVariable UUID roomId,
                                                     @PathVariable UUID roundId,
                                                     @PathVariable UUID sessionId){
        return ResponseEntity.status(HttpStatus.OK).body(roundService.rotateRound(roomId, roundId, sessionId));
    }
}
