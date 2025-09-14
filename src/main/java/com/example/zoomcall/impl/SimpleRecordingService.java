package com.example.zoomcall.impl;

import com.example.zoomcall.entities.Recording;
import com.example.zoomcall.spi.RecordingService;

import java.util.UUID;

public class SimpleRecordingService implements RecordingService {
    @Override
    public Recording startRecording(String callId) {
        String rid = UUID.randomUUID().toString();
        Recording r = new Recording(rid, callId);
        System.out.println("[Recording] started " + r.getRecordingId() + " for call " + callId);
        return r;
    }

    @Override
    public void stopRecording(Recording recording) {
        // In real world we'd upload the file to S3 and set URL
        String url = "https://storage.zoom/recordings/" + recording.getRecordingId() + ".mp4";
        recording.setStorageUrl(url);
        System.out.println("[Recording] stopped " + recording.getRecordingId() + " url=" + url);
    }
}
