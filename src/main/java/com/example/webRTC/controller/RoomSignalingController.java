package com.example.webRTC.controller;

import lombok.Data;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class RoomSignalingController {

    private final SimpMessagingTemplate messagingTemplate;

    public RoomSignalingController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/room/{roomId}/offer")
    public void offer(@DestinationVariable String roomId, SignalMessage message) {
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/offer", message);
    }

    @MessageMapping("/room/{roomId}/answer")
    public void answer(@DestinationVariable String roomId, SignalMessage message) {
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/answer", message);
    }

    @MessageMapping("/room/{roomId}/candidate")
    public void candidate(@DestinationVariable String roomId, SignalMessage message) {
        messagingTemplate.convertAndSend("/topic/room/" + roomId + "/candidate", message);
    }

    @Data
    public static class SignalMessage {
        private String senderId;
        private String type; // offer/answer/candidate (optional)
        private String sdp; // offer/answer SDP
        private Object candidate; // ICE candidate object
    }
}
