package com.example.webRTC.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class SignalingController {

    @MessageMapping("/offer")
    @SendTo("/topic/offer")
    public String sendOffer(String offer) {
        return offer;
    }

    @MessageMapping("/answer")
    @SendTo("/topic/answer")
    public String sendAnswer(String answer) {
        return answer;
    }

    @MessageMapping("/ice")
    @SendTo("/topic/ice")
    public String sendIceCandidate(String candidate) {
        return candidate;
    }
}
