package com.zenz.chillable.service;


import com.zenz.chillable.dto.response.RoundResponse;
import com.zenz.chillable.entity.*;
import com.zenz.chillable.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoundService {

   private final RoundRepository roundRepository;
//   private final UserRepository userRepository;
   private final RoomRepository roomRepository;
   private final ChoiceRespository choiceRespository;
   private final MessageRepository messageRepository;
   private final GameSessionRepository gameSessionRepository;
   private final ScoresRepository scoresRepository;
   private final GameSessionService gameSessionService;

//    public RoundService(RoundRepository roundRepository,
//                        UserRepository userRepository,
//                        RoomRepository roomRepository,
//                        ChoiceRespository choiceRespository,
//                        MessageRepository messageRepository) {
//        this.roundRepository = roundRepository;
//        this.userRepository = userRepository;
//        this.roomRepository = roomRepository;
//        this.choiceRespository = choiceRespository;
//        this.messageRepository = messageRepository;
//    }

    //    public QuestionResponse createQuestion(QuestionRequest request, UUID roomId){
//
//        Room room = roomRepository.findById(roomId)
//                .orElseThrow(()->
//                        new RuntimeException("No such room found")
//                        );
//
//        Questions questions= new Questions();
//        questions.setRoom(room);
//        questions.setCreated_at(LocalDateTime.now());
//
//        questionRepository.save(questions);
//        return QuestionResponse.from(questions);
//    }
    //get session
    //validate active session
    //validate guessing phase
    //identify guesser
    ////prevent drawer from guessing
    /// get correct session in correct room
    /// message and round check
    /// verify messagee for correct ans
    /// session score
    /// point for correct guess
    /// duplicate scoring prevention

//
//    int score=0;
    @Transactional
    public RoundResponse verifyChoice(

                                       UUID roundId,
                                       UUID messageId,
                                       UUID sessionId
            ) {
//        Choice choice = choiceRespository.findById(choiceId)
//                .orElseThrow(() -> new RuntimeException("No choice picked"));

        Rounds rounds = roundRepository.findById(roundId)
                .orElseThrow(() ->
                        new RuntimeException("No correct ans found"));

        Message message = messageRepository.findById(messageId)
                .orElseThrow(() ->
                        new RuntimeException("No message found"));

        GameSession session = gameSessionRepository.findById(sessionId).
                orElseThrow(() ->
                        new RuntimeException("No session found"));

//        Scores scores = scoresRepository.findById(scoreId)
//                .orElseThrow(() ->
//                        new RuntimeException("No score found"));

        //validate active session
        if (!session.isActive()) {
            throw new RuntimeException("No active session found");
        }
        if (!session.getCurrentRound().getId().equals(roundId)) {
            throw new RuntimeException("Wrong round for this session");
        }
//validate guessing phase
        if (!session.getPhase().equals(GamePhase.GUESSING)) {
            throw new RuntimeException("wrong phase of session");
        }

        LocalDateTime time = LocalDateTime.now();
        if (!time.isBefore(session.getPhaseEndAt())) {
            throw new RuntimeException("Guessing phase over");
        }
        //identifying the player who is guessing
       User guesser= message.getUser();

        //protecting drawer from guessing
        if (session.getCurrentDrawer().getId().equals(guesser.getId())) {
            throw new RuntimeException("You cannot guess in this round u r a drawer");
        }

//        //verify message belong to correct round and room
            if(!message.getRoom().getId().equals(rounds.getRoom().getId())){
                throw new RuntimeException("Message does not belong to this room");
            }

            //verify message for answer check
            if(!message.getContent().trim().equalsIgnoreCase(rounds.getCorrect_ans())){
                return RoundResponse.from(rounds);
            }

            ///checking for duplicate guesses
            boolean alreadyGuessed=messageRepository.existsByRounds_IdAndUser_IdAndContentIgnoreCaseAndIdNot(
                    roundId,
                    guesser.getId(),
                    rounds.getCorrect_ans(),
                    messageId
            );
            if(alreadyGuessed){
                throw  new RuntimeException("You have already got the right answer");
            }
            Scores scores=scoresRepository.findByGameSession_IdAndUser_Id(sessionId,guesser.getId())
                    .orElseGet(()->{
                        Scores newScore=new Scores();
                        newScore.setGameSession(session);
                        newScore.setUser(guesser);
                        newScore.setScore(0);
                        return newScore;
                    });

            int points;
            if(rounds.getCorrectGuessCount()==0){
                points=600;
            } else if (rounds.getCorrectGuessCount()==1) {
                points=440;

            } else if (rounds.getCorrectGuessCount()==2) {
                points=320;

            } else if (rounds.getCorrectGuessCount()==3) {
                points=210;

            } else if (rounds.getCorrectGuessCount()==4) {
                points=100;
            }
            else {
                points=50;
            }
            scores.setScore(scores.getScore()+points);

            //increase correct guess count
            rounds.setCorrectGuessCount(rounds.getCorrectGuessCount()+1);
            scoresRepository.save(scores);
            return RoundResponse.from(rounds);

        }
        @Transactional
        public RoundResponse rotateRound(UUID roomId,UUID roundId,UUID sessionId){

                //verify room
            Room room = roomRepository.findById(roomId)
                            .orElseThrow(()->
                                    new RuntimeException("No room found"));

                    //verify round
            Rounds round= roundRepository.findById(roundId)
                            .orElseThrow(()->
                                    new RuntimeException("No rounds found"));

            GameSession session=gameSessionRepository.findById(sessionId)
                            .orElseThrow(()->
                                    new RuntimeException("No session found"));

                    //verify if round belong to the same room

            if(!round.getRoom().getId().equals(roomId)){
                        throw new RuntimeException("This room does not belong to same round");
            }

            if(!session.getRoom().getId().equals(roomId)){
                throw new RuntimeException("This round does not belong to current session");
            }
            if(session.getPhase()==GamePhase.GUESSING) {
                throw new RuntimeException("guessing time over");
            }

            LocalDateTime time =LocalDateTime.now();
            if(!time.isBefore(session.getPhaseEndAt()) ){
                throw new RuntimeException("time ended");
            }
            if (round.isRoundPlayed()){
                      throw new RuntimeException("round is alread played");
                    }


            round.setRoundPlayed(true);
            List<Rounds> unplayed=roundRepository.findUnplayedRoundsByRoomId(roomId);



            if(unplayed.isEmpty()){
                session.setActive(false);
                session.setPhase(GamePhase.WAITING);
                return RoundResponse.from(round);

            }
            Rounds nextRound=unplayed.get(0);
            User nextDrawer=gameSessionService.nextDrawer(
                        sessionId,roomId
                );


                        session.setCurrentRound(nextRound);
                        session.setCurrentDrawer(nextDrawer);
                        session.setPhase(GamePhase.CHOOSING);
                        session.setPhaseStartAt(time);
                        session.setPhaseEndAt(time.plusSeconds(15));




                return RoundResponse.from(nextRound);

        }




}
//unreachable statement error occur when return statement is placed somewhere where it is not required to be placed ..
//it is a compile time error
