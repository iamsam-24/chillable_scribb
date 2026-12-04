package com.zenz.chillable.service;

import com.zenz.chillable.dto.request.RoundRequest;
import com.zenz.chillable.dto.response.RoundResponse;
import com.zenz.chillable.entity.*;
import com.zenz.chillable.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RoundService {

   private final RoundRepository roundRepository;
   private final UserRepository userRepository;
   private final RoomRepository roomRepository;
   private final ChoiceRespository choiceRespository;
   private final MessageRepository messageRepository;

    public RoundService(RoundRepository roundRepository,
                        UserRepository userRepository,
                        RoomRepository roomRepository,
                        ChoiceRespository choiceRespository,
                        MessageRepository messageRepository) {
        this.roundRepository = roundRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.choiceRespository = choiceRespository;
        this.messageRepository = messageRepository;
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

    private static Integer score=0;

    @Transactional
    public RoundResponse verifyChoice(RoundRequest request, UUID choiceId, UUID id, UUID messageId){
        Choice choice= choiceRespository.findById(choiceId)
                .orElseThrow(()->new RuntimeException("No choice picked"));

        Rounds questions= roundRepository.findById(id)
                .orElseThrow(()->
                        new RuntimeException("No correct ans found"));

        Message message=messageRepository.findById(messageId)
                .orElseThrow(()->
                        new RuntimeException("No message found"));


        if(message.getContent().trim().equalsIgnoreCase(questions.getCorrect_ans())){
            score++;
        }
        return RoundResponse.from(questions);
    }

}
