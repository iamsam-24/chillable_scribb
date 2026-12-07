package com.zenz.chillable.controller;

import com.zenz.chillable.dto.request.ChoiceRequest;
import com.zenz.chillable.dto.response.ChoiceResponse;
import com.zenz.chillable.service.ChoiceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/choice")
public class ChoiceController {
    private final ChoiceService choiceService;

    public ChoiceController(ChoiceService choiceService) {
        this.choiceService = choiceService;
    }

        @PostMapping("/{userId}/pick/{currentRoundId}/{choiceId}")

    public ResponseEntity<ChoiceResponse> pickChoice(@PathVariable UUID choiceId,
                                                     @PathVariable  UUID currentRoundId,
                                                     @PathVariable UUID userId){
        return ResponseEntity.status(HttpStatus.OK).body(choiceService.pickChoice(choiceId,currentRoundId,userId));
    }
}
