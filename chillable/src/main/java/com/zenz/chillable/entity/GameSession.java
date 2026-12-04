package com.zenz.chillable.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "game_session")
public class GameSession {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    @OneToOne
    @JoinColumn(name = "current_drawer_id")
    private User current_drawer;

    //here we are talking about current round not all the round in the game session being played
    @ManyToOne
    @JoinColumn(name = "current_round_id")
    private Rounds current_round;

    @Enumerated(EnumType.STRING)
    private GamePhase phase;

    private LocalDateTime phase_start_at;

    private LocalDateTime phase_end_at;

    private boolean is_active;
    private LocalDateTime created_at;


}
