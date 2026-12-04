package com.zenz.chillable.service;

import com.zenz.chillable.dto.request.ChoiceRequest;
import com.zenz.chillable.entity.Choice;
import com.zenz.chillable.entity.Rounds;
import com.zenz.chillable.repository.ChoiceRespository;
import com.zenz.chillable.repository.RoundRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ChoiceService {

    private final ChoiceRespository choiceRespository;
    private final RoundRepository roundRepository;

    public ChoiceService(ChoiceRespository choiceRespository, RoundRepository roundRepository) {
        this.choiceRespository = choiceRespository;
        this.roundRepository = roundRepository;
    }

    @Transactional
    public String pickChoice(UUID questionId, UUID choiceId,UUID userId, ChoiceRequest request){
        Rounds questions= roundRepository.findById(questionId)
                .orElseThrow(()->
                        new RuntimeException("No question found"));


        Choice choice=choiceRespository.findById(choiceId)
                .orElseThrow(()->
                        new RuntimeException("No choices available"));

        if(!choice.getRounds().getId().equals(questions.getId())){
            throw  new RuntimeException("choice do not belong to this question");
        }

///user picks a choice that choice becomes correct ans

        //yha hmne correct ans ko picked choice ke hissab se kr diya ...we still need to pick a choice
        questions.setCorrect_ans(choice.getChoices());
        roundRepository.save(questions);


        return "got it";




    }
}
