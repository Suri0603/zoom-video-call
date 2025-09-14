package com.example.zoomcall.spi;

import com.example.zoomcall.entities.Call;
import com.example.zoomcall.entities.Recording;
import com.example.zoomcall.entities.User;

import java.util.Optional;

public interface CallService {
    public Optional<Call> joinCall(String callId, User user);
    public void streaming(String callId, String senderId, String videoMessage);
    public void leaveCall(String callId, String userId);
    public Recording startRecording(String callId);
    public void stopRecording(Recording recording);
    public Optional<Call> getCall(String callId);
    public void endCall(String callId);
}
