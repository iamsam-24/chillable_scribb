package com.zenz.chillable.dto.response;


import com.zenz.chillable.entity.Rounds;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor

public class RoundResponse {



    private LocalDateTime created_at;

    public static RoundResponse from(Rounds rounds){
       return new RoundResponse(
    rounds.getCreated_at()

       );

    }
}
