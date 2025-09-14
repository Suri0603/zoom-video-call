package com.example.zoomcall.spi;

import com.example.zoomcall.entities.Recording;

public interface RecordingService {
    Recording startRecording(String callId);
    void stopRecording(Recording recording);
}
