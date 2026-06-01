package com.petpuja.config;

import com.petuja.websocket.NotificationSocketHandler;
import com.petuja.websocket.OrderSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {

        // Live Order WebSocket
        registry.addHandler(new OrderSocketHandler(), "/ws/orders")
                .setAllowedOrigins("*");

        // Notification WebSocket
        registry.addHandler(new NotificationSocketHandler(), "/ws/notifications")
                .setAllowedOrigins("*");
    }
}