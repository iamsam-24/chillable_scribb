//package com.zenz.chillable.dto.response;
//
//import com.zenz.chillable.entity.Scores;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.Setter;
//
//import java.util.UUID;
//
//@Getter
//@Setter
//@AllArgsConstructor
//
//public class ScoreResponse {
//    private UUID id;
//    private int score;
//    private UUID userId;
//    private UUID sessionId;
//
//
//    public static ScoreResponse from(Scores scores){
//        return new ScoreResponse(
//                scores.getId(),
//                scores.getScore(),
//                scores.getUser().getId(),
//                scores.getGameSession().getId()
//        );
//    }
//}
