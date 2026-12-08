package com.zenz.chillable.handler;

import com.zenz.chillable.dto.request.MessageRequest;
import com.zenz.chillable.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.WebSocketMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;


@Component
public class SocketHandler extends TextWebSocketHandler {


    //we need both user id and room id in order than which room and what user is sending the message
    //to store the message in database just call the message service save method and done

    //all we do store all the message in hashset so we have a uuid as key and messages as value
    private final Map<UUID, Set<WebSocketSession>> rooms= new ConcurrentHashMap<>();
    private static final String ROOM_ID="roomId";
    private static final String USER_ID="userId";

    public SocketHandler(MessageService messageService) {
        this.messageService = messageService;
    }

    private MessageService messageService;


    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        super.afterConnectionEstablished(session);

        //getting the uuid


        ///older commit was where i just doing it for one and now we are getting user id and room id both we will use
        ///EXACTLY this method
        var queryParams= UriComponentsBuilder.fromUri(session.getUri())
                .build().getQueryParams();

       String roomIdVal=queryParams.getFirst(ROOM_ID);
       String userIdVal = queryParams.getFirst(USER_ID);

        //just a check before that it exists or not
        ///this try catch is good to check
        try {
            UUID roomId=UUID.fromString(roomIdVal);
            UUID userId= UUID.fromString(userIdVal);

            session.getAttributes().put(ROOM_ID,roomId);
            session.getAttributes().put(USER_ID,userId);

            rooms.computeIfAbsent(roomId,key->ConcurrentHashMap.newKeySet()).add(session);

        } catch ( IllegalArgumentException |NullPointerException e) {
                //add null pointer exception

               session.close(CloseStatus.BAD_DATA);

        }
    }
    //this is the hardest part
    //first we get the id in string from componentbuildder from uri and then the sessions uri
    //then build it to get the equery params

    ///in the try catch block just a check if the session
    /// exists or not it will same for the all but in different manner
    ///



    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        super.afterConnectionClosed(session, status);

        //first get the uri

        UUID roomId=(UUID) session.getAttributes().get(ROOM_ID);

        //eeasiet part just get the uuid from the seesion roomid and get attribute .get

        if(roomId== null){
            return ;
        }


        //You are actually looking at two different things on that line: creating a new storage bucket (new HashSet<>()) versus fetching an existing bucket from a map (rooms.get(roomId)).
        Set<WebSocketSession> sessions= rooms.get(roomId);

        if(sessions==null)
        {
            return;
        }
        if(session!=null){
            sessions.remove(session);
        }
        if(sessions==null ||sessions.isEmpty()){
            rooms.remove(roomId,sessions);
        }


    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        super.handleMessage(session, message);


        //get thee roomid

        UUID roomId= (UUID) session.getAttributes().get(ROOM_ID);
        UUID userId=(UUID) session.getAttributes().get(USER_ID);



        if(roomId==null){
            return ;
        }
        //get a session check

        Set<WebSocketSession> sessions=rooms.get(roomId);
        if(sessions==null){
            return ;
        }

        //now iterate between the set

        //saving the message to database
        MessageRequest request= new MessageRequest(
                roomId,
                userId,
                (String) message.getPayload(),
                "TEXT"
        );

        messageService.sendMessage(request,userId,roomId);

        for(WebSocketSession session1: sessions){
            if(session1.isOpen()){
                session1.sendMessage(message);

            }




        }


    }
}

//session 1.is open checks if the connection is open for the communication or not
//meanwhile the first check it just to check if the iteration one and the actual set one matches each other or not

//in the earlier commit we were checking two condition so that give us
//doublle message in order to avoid that this is fixed in next commit