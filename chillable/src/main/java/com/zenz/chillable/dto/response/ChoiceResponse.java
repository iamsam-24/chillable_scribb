package com.zenz.chillable.dto.response;

import com.zenz.chillable.entity.Choice;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor

public class ChoiceResponse {

    private String choice;
    private UUID id;

    public static ChoiceResponse from(Choice choice){
        return new ChoiceResponse(
                choice.getChoices(),
                choice.getId()
        );
    }
}
