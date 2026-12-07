package com.zenz.chillable.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;

import org.hibernate.type.SqlTypes;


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
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(columnDefinition = "game_phase")
    private GamePhase phase;

    //in database we are using enum as frontier so directly giving enumtype string does not work here
    //as it will try to insert as string not enum

    private LocalDateTime phaseStartAt;

    private LocalDateTime phaseEndAt;

    @Column(name = "is_active")
    private boolean isActive;
    private LocalDateTime createdAt;



}
