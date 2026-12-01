package com.zenz.chillable.handler;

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

public class SocketHandler extends TextWebSocketHandler {

    private final Map<UUID, Set<WebSocketSession>> rooms= new ConcurrentHashMap<>();
    private static final String ROOM_ID="roomId";

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        super.afterConnectionEstablished(session);

        //getting the uuid

        String id = UriComponentsBuilder.fromUri(session.getUri())
                .build().getQueryParams().getFirst(ROOM_ID);

        //just a check before that it exists or not
        try {
            UUID roomId=UUID.fromString(id);

            session.getAttributes().put(ROOM_ID,roomId);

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

        if(roomId== null){
            return ;
        }

        Set<WebSocketSession> sessions= rooms.get(roomId);
        if(session!=null){
            sessions.remove(session);
        }
        if(sessions.isEmpty()){
            rooms.remove(roomId,sessions);
        }


    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        super.handleMessage(session, message);


        //get thee roomid

        UUID roomId= (UUID) session.getAttributes().get(ROOM_ID);

        if(roomId==null){
            return ;
        }
        //get a session check

        Set<WebSocketSession> sessions=rooms.get(roomId);
        if(session==null){
            return ;
        }

        //now iterate between the set

        for(WebSocketSession session1: sessions){
            if(!session1.equals(session)  && session1.isOpen()){
                session1.sendMessage(message);

            }
            session1.sendMessage(message);
        }


    }
}

//session 1.is open checks if the connection is open for the communication or not
//meanwhile the first check it just to check if the iteration one and the actual set one matches each other or not

