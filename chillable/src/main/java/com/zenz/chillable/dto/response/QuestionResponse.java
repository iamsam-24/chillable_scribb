package com.zenz.chillable.dto.response;


import com.zenz.chillable.entity.Questions;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor

public class QuestionResponse {



    private LocalDateTime created_at;

    public static QuestionResponse from(Questions questions){
       return new QuestionResponse(

               questions.getCreated_at()
       );

    }
}
