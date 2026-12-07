package com.zenz.chillable.service;

import com.zenz.chillable.dto.response.ChoiceResponse;
import com.zenz.chillable.entity.*;
import com.zenz.chillable.repository.ChoiceRespository;
import com.zenz.chillable.repository.GameSessionRepository;
import com.zenz.chillable.repository.RoundRepository;
import com.zenz.chillable.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChoiceService {

    private final ChoiceRespository choiceRespository;
    private final RoundRepository roundRepository;
    private final GameSessionRepository gameSessionRepository;
    private final UserRepository userRepository;



    @Transactional
    public ChoiceResponse pickChoice(UUID choiceId, UUID currentRoundId, UUID userId){
        Rounds rounds= roundRepository.findById(currentRoundId)
                .orElseThrow(()->
                        new RuntimeException("No question found"));

        User user=userRepository.findById(userId)
                .orElseThrow(()->
                        new RuntimeException("User not found"));


        Choice choice=choiceRespository.findById(choiceId)
                .orElseThrow(()->
                        new RuntimeException("No choices available"));

        if(!choice.getRounds().getId().equals(rounds.getId())){
            throw  new RuntimeException("choice do not belong to this question");
        }


        //fixed this shit now
        GameSession session=gameSessionRepository.findByCurrentRound_Id(currentRoundId)
                .orElseThrow(()->
                        new RuntimeException("Cannot find an active session"));

        if(!session.isActive()){
            throw new RuntimeException("No active session found");
        }

        if(!session.getCurrentDrawer().getId().equals(userId)){
            throw new RuntimeException("Someelse is current drawer");
        }

       if(!session.getPhase().equals(GamePhase.CHOOSING)){
           throw new RuntimeException("Invalid game phase");

       }
        LocalDateTime time= LocalDateTime.now();
       if(!time.isBefore(session.getPhaseEndAt())){
           throw new RuntimeException("The choice selection time expired");
       }


       session.setPhase(GamePhase.GUESSING);
       session.setPhaseStartAt(time);
       session.setPhaseEndAt(time.plusSeconds(60));



///user picks a choice that choice becomes correct ans

        //yha hmne correct ans ko picked choice ke hissab se kr diya ...we still need to pick a choice
        rounds.setCorrect_ans(choice.getChoices());
        roundRepository.save(rounds);


        return ChoiceResponse.from(choice);




    }
}
//when using findbyid we can use any name we want but the search will be always for the repos primary key's id or the primary key
//so for something to find other than the primary key always create a new method in its repo with the other named key
//can check commit no18 and the following