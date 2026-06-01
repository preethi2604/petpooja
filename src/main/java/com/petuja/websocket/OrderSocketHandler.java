package com.petuja.websocket;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

public class OrderSocketHandler extends TextWebSocketHandler {

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {

        System.out.println("Client Connected For Order Updates : "
                + session.getId());

        session.sendMessage(
                new TextMessage("Connected To Live Order Tracking")
        );
    }

    @Override
    protected void handleTextMessage(WebSocketSession session,
                                     TextMessage message) throws Exception {

        String clientMessage = message.getPayload();

        System.out.println("Received Order Message : " + clientMessage);

        // Send Response Back To Client
        session.sendMessage(
                new TextMessage("Order Update Received : " + clientMessage)
        );
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session,
                                      org.springframework.web.socket.CloseStatus status)
            throws Exception {

        System.out.println("Order WebSocket Closed : "
                + session.getId());
    }
}