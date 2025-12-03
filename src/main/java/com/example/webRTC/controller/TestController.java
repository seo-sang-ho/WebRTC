package com.example.webRTC.controller;

import lombok.Data;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class TestController {

    @MessageMapping("/hello")      // 클라이언트 → 서버
    @SendTo("/topic/greetings")    // 서버 → 구독중인 클라이언트 모두에게
    public HelloResponse hello(TestMessage message) {
        return new HelloResponse("서버가 받은 메시지: " + message.getContent());
    }

    @Data
    static class TestMessage {
        private String content;
    }

    @Data
    static class HelloResponse {
        private final String content;
    }
}
