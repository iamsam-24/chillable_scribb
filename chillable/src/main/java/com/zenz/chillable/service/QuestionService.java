package com.zenz.chillable.service;

import com.zenz.chillable.dto.request.QuestionRequest;
import com.zenz.chillable.dto.response.QuestionResponse;
import com.zenz.chillable.entity.Choice;
import com.zenz.chillable.entity.Questions;
import com.zenz.chillable.entity.Room;
import com.zenz.chillable.entity.User;
import com.zenz.chillable.repository.ChoiceRespository;
import com.zenz.chillable.repository.QuestionRepository;
import com.zenz.chillable.repository.RoomRepository;
import com.zenz.chillable.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class QuestionService {

   private final QuestionRepository questionRepository;
   private final UserRepository userRepository;
   private final RoomRepository roomRepository;
   private final ChoiceRespository choiceRespository;

    public QuestionService(QuestionRepository questionRepository, UserRepository userRepository, RoomRepository roomRepository, ChoiceRespository choiceRespository) {
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.choiceRespository = choiceRespository;
    }

    //    public QuestionResponse createQuestion(QuestionRequest request, UUID roomId){
//
//        Room room = roomRepository.findById(roomId)
//                .orElseThrow(()->
//                        new RuntimeException("No such room found")
//                        );
//
//        Questions questions= new Questions();
//        questions.setRoom(room);
//        questions.setCreated_at(LocalDateTime.now());
//
//        questionRepository.save(questions);
//        return QuestionResponse.from(questions);
//    }


    public QuestionResponse verifyChoice(QuestionRequest request){

    }

}
