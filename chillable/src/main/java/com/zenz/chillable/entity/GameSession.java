package com.zenz.chillable.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "game_session")
public class GameSession {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @ManyToOne
    @JoinColumn(name = "current_drawer_id")
    private User currentDrawer;

    //here we are talking about current round not all the round in the game session being played
    @ManyToOne
    @JoinColumn(name = "current_round_id")
    private Rounds currentRound;

    @Enumerated(EnumType.STRING)
    private GamePhase phase;

    private LocalDateTime phaseStartAt;

    private LocalDateTime phaseEndAt;

    @Column(name = "is_active")
    private boolean isActive;
    private LocalDateTime createdAt;



}
