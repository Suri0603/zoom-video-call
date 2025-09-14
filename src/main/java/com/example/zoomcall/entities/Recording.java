package com.example.zoomcall.entities;

import java.time.Instant;

public final class Recording {
    private final String recordingId;
    private final String callId;
    private final Instant createdAt;
    private String storageUrl;

    public Recording(String recordingId, String callId) {
        this.recordingId = recordingId;
        this.callId = callId;
        this.createdAt = Instant.now();
    }

    public String getRecordingId() { return recordingId; }
    public String getCallId() { return callId; }
    public Instant getCreatedAt() { return createdAt; }
    public String getStorageUrl() { return storageUrl; }
    public void setStorageUrl(String storageUrl) { this.storageUrl = storageUrl; }

    @Override
    public String toString() {
        return "Recording{" + recordingId + ",call=" + callId + ",url=" + storageUrl + "}";
    }
}
