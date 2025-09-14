package com.example.zoomcall.service;

import com.example.zoomcall.entities.Call;
import com.example.zoomcall.entities.Recording;
import com.example.zoomcall.entities.User;
import com.example.zoomcall.spi.*;

import java.util.Optional;

public class ZoomCallService implements CallService {
    CurdService curdService;
    private final NotificationService notificationService;
    private final RecordingService recordingService;
    private final Transcoder transcoder;

    public ZoomCallService(CurdService curdService, NotificationService notificationService, RecordingService recordingService, Transcoder transcoder) {
        this.curdService = curdService;
        this.notificationService = notificationService;
        this.recordingService = recordingService;
        this.transcoder = transcoder;
    }

    @Override
    public Optional<Call> joinCall(String callId, User userId) {
        Optional<Call> maybe = curdService.findById(callId);
        if (maybe.isEmpty()) return Optional.empty();
        Call call = maybe.get();
        call.addParticipant(userId);
        curdService.save(call);
        notificationService.notifyUser(userId.getUserId(), "Joined call: " + callId);
        return Optional.of(call);
    }

    @Override
    public void streaming(String callId, String senderId, String videoMessage) {
        Optional<Call> maybe = curdService.findById(callId);
        if (maybe.isEmpty()) return;
        Call call = maybe.get();

        // notify participants
        for (String pId : call.getParticipants().keySet()) {
            if (!pId.equals(senderId)) {
                notificationService.notifyUser(pId, "message:" + transcoder.transcode(videoMessage,
                        call.getParticipants().get(pId).getStreamingPixel()) + "->" + callId);
            }
        }
    }

    @Override
    public void leaveCall(String callId, String userId) {
        Optional<Call> maybe = curdService.findById(callId);
        if (maybe.isEmpty()) return;
        Call call = maybe.get();
        call.removeParticipant(userId);
        curdService.save(call);
        notificationService.notifyUser(userId, "Left call: " + callId);
    }

    @Override
    public Recording startRecording(String callId) {
        Recording r = recordingService.startRecording(callId);
        // save recording metadata to DB through kafka MQ in real system
        return r;
    }

    @Override
    public void stopRecording(Recording recording) {
        recordingService.stopRecording(recording);
        // update DB with recording URL
    }

    @Override
    public Optional<Call> getCall(String callId) {
        return curdService.findById(callId);
    }

    @Override
    public void endCall(String callId) {
        Optional<Call> maybe = curdService.findById(callId);
        if (maybe.isEmpty()) return;
        Call call = maybe.get();
        call.setStatus(Call.Status.ENDED);
        curdService.save(call);
        // notify participants
        for (String pId : call.getParticipants().keySet()) {
            notificationService.notifyUser(pId, "Call ended: " + callId);
        }
    }
}
