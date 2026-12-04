package com.zenz.chillable.dto.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor

public class ChoiceRequest {

    private UUID questionId;

    private UUID choiceId;

    private UUID userId;
}
