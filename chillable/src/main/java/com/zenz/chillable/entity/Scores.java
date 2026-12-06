package com.zenz.chillable.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Scores {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private GameSession gameSession;

    private User user;

    private int score;
}
