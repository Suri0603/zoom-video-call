package com.example.zoomcall.entities;

import java.time.Instant;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public final class Call {
    public enum Status { NEW, ONGOING, ENDED }

    private final String callId;
    private final String hostUserId;
    private final Instant createdAt;
    private final Map<String, User> participants = new HashMap<>();
    private Status status = Status.NEW;

    public Call(String callId, User hostUser) {
        this.callId = callId;
        this.hostUserId = hostUser.getUserId();
        this.createdAt = Instant.now();
        this.participants.put(hostUserId, hostUser);
    }

    public String getCallId() { return callId; }
    public String getHostUserId() { return hostUserId; }
    public Map<String, User> getParticipants() { return participants; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public void addParticipant(User user) { participants.put(user.getUserId(), user); }
    public void removeParticipant(String userId) { participants.remove(userId); }

    @Override
    public String toString() {
        return "Call{" + callId + ",host=" + hostUserId + ",status=" + status + ",participants=" + participants + "}";
    }
}
