package com.example.webRTC;

public class WebRTCMessage {
    private Object sdp;
    private Object candidate;

    public WebRTCMessage() {}
    public WebRTCMessage(Object sdp, Object candidate) {
        this.sdp = sdp;
        this.candidate = candidate;
    }

    public Object getSdp() { return sdp; }
    public void setSdp(Object sdp) { this.sdp = sdp; }

    public Object getCandidate() { return candidate; }
    public void setCandidate(Object candidate) { this.candidate = candidate; }
}
