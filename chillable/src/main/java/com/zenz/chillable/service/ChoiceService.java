package com.zenz.chillable.service;

import com.zenz.chillable.dto.request.ChoiceRequest;
import com.zenz.chillable.entity.Choice;
import com.zenz.chillable.entity.Questions;
import com.zenz.chillable.entity.User;
import com.zenz.chillable.repository.ChoiceRespository;
import com.zenz.chillable.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ChoiceService {

    private final ChoiceRespository choiceRespository;
    private final QuestionRepository questionRepository;

    public ChoiceService(ChoiceRespository choiceRespository, QuestionRepository questionRepository) {
        this.choiceRespository = choiceRespository;
        this.questionRepository = questionRepository;
    }

    public String pickChoice(UUID questionId, UUID id,UUID userId, ChoiceRequest request){
        Questions questions=questionRepository.findById(questionId)
                .orElseThrow(()->
                        new RuntimeException("No question found"));


        Choice choice=choiceRespository.findById(id)
                .orElseThrow(()->
                        new RuntimeException("No choices available"));

        if(!choice.getQuestions().getId().equals(questions.getId())){
            throw  new RuntimeException("choice do not belong to this question");
        }

///user picks a choice that choice becomes correct ans
        questions.setCorrect_ans(choice.getChoices());
        questionRepository.save(questions);






    }
}
