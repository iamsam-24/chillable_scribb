package com.zenz.chillable.dto.response;


import com.zenz.chillable.entity.Rounds;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor

public class RoundResponse {



    private UUID id;
    private LocalDateTime created_at;

    public static RoundResponse from(Rounds rounds){
       return new RoundResponse(
               rounds.getId(),
               rounds.getCreated_at()

              );

    }
}
