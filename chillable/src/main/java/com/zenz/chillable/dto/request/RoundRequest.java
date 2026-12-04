package com.zenz.chillable.dto.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor

public class RoundRequest {

    private UUID roomId;

    private String correct_ans;




}
