package com.example.zoomcall;

import com.example.zoomcall.entities.Call;
import com.example.zoomcall.entities.Recording;
import com.example.zoomcall.entities.User;
import com.example.zoomcall.impl.ConsoleNotificationService;
import com.example.zoomcall.impl.DefaultTranscoder;
import com.example.zoomcall.impl.InMemoryCallRepository;
import com.example.zoomcall.impl.SimpleRecordingService;
import com.example.zoomcall.service.ZoomCallService;
import com.example.zoomcall.service.ZoomCurdService;
import com.example.zoomcall.spi.CallService;
import com.example.zoomcall.spi.CurdService;
import com.example.zoomcall.spi.Transcoder;

import java.util.Optional;

public class App {
    public static void main(String[] args) throws Exception {
        var repo = new InMemoryCallRepository();
        var notifier = new ConsoleNotificationService();
        var recorder = new SimpleRecordingService();

        CurdService curdService = new ZoomCurdService(repo);
        Transcoder transcoder = new DefaultTranscoder();
        CallService callService = new ZoomCallService(curdService, notifier, recorder, transcoder);

        // Host creates and join a call
        User host = new User("u1", "surender", 200);
        Call call = curdService.createCall(host);
        System.out.println("Created call: " + call);
        callService.joinCall(call.getCallId(), host);

        // Users join
        User guest = new User("u2", "saurabh", 300);
        callService.joinCall(call.getCallId(), guest);

        Optional<Call> updated = callService.getCall(call.getCallId());
        System.out.println("After joins: " + updated);

        // Start sending messages
        callService.streaming(call.getCallId(), host.getUserId(), "Hi I am host.");
        callService.streaming(call.getCallId(), guest.getUserId(), "Hi I am guest.");

        // Start recording
        Recording rec = callService.startRecording(call.getCallId());
        Thread.sleep(1000); // simulate recording duration

        // Start sending messages
        callService.streaming(call.getCallId(), host.getUserId(), "How are you?");
        callService.streaming(call.getCallId(), guest.getUserId(), "I am fine");

        callService.stopRecording(rec);
        System.out.println("Recording saved: " + rec);

        // User leaves
        callService.leaveCall(call.getCallId(), guest.getUserId());

        // End call
        callService.endCall(call.getCallId());
        System.out.println("Final call state: " + callService.getCall(call.getCallId()));

    }
}
