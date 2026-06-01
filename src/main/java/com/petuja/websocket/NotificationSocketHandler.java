package com.petuja.websocket;


import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

public class NotificationSocketHandler extends TextWebSocketHandler {

    @Override
    public void afterConnectionEstablished(WebSocketSession session)
            throws Exception {

        System.out.println("Notification Client Connected : "
                + session.getId());

        session.sendMessage(
                new TextMessage("Connected To Notification Service")
        );
    }

    @Override
    protected void handleTextMessage(WebSocketSession session,
                                     TextMessage message) throws Exception {

        String notification = message.getPayload();

        System.out.println("Notification Received : "
                + notification);

        // Send Response Back
        session.sendMessage(
                new TextMessage("Notification Sent Successfully : "
                        + notification)
        );
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session,
                                      org.springframework.web.socket.CloseStatus status)
            throws Exception {

        System.out.println("Notification WebSocket Closed : "
                + session.getId());
    }
}