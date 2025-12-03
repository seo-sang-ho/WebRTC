package com.example.webRTC.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")     // 프론트가 연결할 엔드포인트
                .setAllowedOriginPatterns("*")
                .withSockJS();          // SockJS 사용 가능
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/topic");   // pub/sub에서 서버 → 클라이언트 보내는 경로
        registry.setApplicationDestinationPrefixes("/app"); // 클라이언트 → 서버 보내는 경로
    }
}
