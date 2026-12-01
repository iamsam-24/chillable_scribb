package com.zenz.chillable.config;

import com.zenz.chillable.handler.SocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;


@EnableWebSocket
@Configuration
public class ChatConfig implements WebSocketConfigurer {

    private final SocketHandler socketHandler;

    public ChatConfig(SocketHandler socketHandler) {
        this.socketHandler = socketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.
                addHandler( socketHandler,
                        "/chat").setAllowedOrigins("*");
    }
}
