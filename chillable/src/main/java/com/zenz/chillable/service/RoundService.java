package com.zenz.chillable.service;

import com.zenz.chillable.dto.request.RoundRequest;
import com.zenz.chillable.dto.response.RoundResponse;
import com.zenz.chillable.entity.*;
import com.zenz.chillable.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoundService {

   private final RoundRepository roundRepository;
   private final UserRepository userRepository;
   private final RoomRepository roomRepository;
   private final ChoiceRespository choiceRespository;
   private final MessageRepository messageRepository;
   private final GameSessionRepository gameSessionRepository;

//    public RoundService(RoundRepository roundRepository,
//                        UserRepository userRepository,
//                        RoomRepository roomRepository,
//                        ChoiceRespository choiceRespository,
//                        MessageRepository messageRepository) {
//        this.roundRepository = roundRepository;
//        this.userRepository = userRepository;
//        this.roomRepository = roomRepository;
//        this.choiceRespository = choiceRespository;
//        this.messageRepository = messageRepository;
//    }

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


    int score=0;
    @Transactional
    public RoundResponse verifyChoice(RoundRequest request, UUID choiceId, UUID id, UUID messageId,UUID sessionId,UUID userId){
        Choice choice= choiceRespository.findById(choiceId)
                .orElseThrow(()->new RuntimeException("No choice picked"));

        Rounds rounds= roundRepository.findById(id)
                .orElseThrow(()->
                        new RuntimeException("No correct ans found"));

        Message message=messageRepository.findById(messageId)
                .orElseThrow(()->
                        new RuntimeException("No message found"));

        GameSession session=gameSessionRepository.findById(sessionId).
                orElseThrow(()->
                        new RuntimeException("No session found"));

        if(!session.isActive()){
            throw  new RuntimeException("No active session found");
        }

        if(!session.getPhase().equals(GamePhase.GUESSING)){
            throw new RuntimeException("wrong phase of session");
        }
        LocalDateTime time=LocalDateTime.now();
        if(!time.isBefore(session.getPhaseEndAt())){
            throw new RuntimeException("Guessing phase over");
        }
        //identifying the player who is guessing
       String guesserName=message.getUser().getUsername();




        //protecting drawer from guessing
        if(session.getCurrentDrawer().getId().equals(userId)){
           throw new RuntimeException("You cannot guess in this round u r a drawer");
        }
        //verify message belong to correct round and room
//        if(message.getContent().trim().equalsIgnoreCase(rounds.getCorrect_ans()) &&rounds.getRoom().getId().equals(message.getRoom().getId()))){
//
//        }
        return RoundResponse.from(rounds);
    }

}
