package com.zenz.chillable.controller;

import com.zenz.chillable.dto.response.GameSessionResponse;
import com.zenz.chillable.service.GameSessionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/session")
public class GameSessionController {

    private final GameSessionService gameSessionService;

    public GameSessionController(GameSessionService gameSessionService) {
        this.gameSessionService = gameSessionService;
    }

    @PostMapping("/{roomId}/create/{current_round_id}/{current_drawer_id}")

    public ResponseEntity<GameSessionResponse> createSession(@PathVariable UUID roomId,
                                                             @PathVariable  UUID current_drawer_id,
                                                             @PathVariable  UUID current_round_id){
        return ResponseEntity.status(HttpStatus.OK).body(gameSessionService.createSession(roomId,
                current_drawer_id,
                current_round_id));
    }
}
