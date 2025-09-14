package com.example.zoomcall.entities;

public final class User {
    private final String userId;
    private final String name;
    private final int streamingPixel;

    public User(String userId, String name, int streamingPixel) {
        this.userId = userId;
        this.name = name;
        this.streamingPixel = streamingPixel;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public int getStreamingPixel() { return streamingPixel; }

    @Override
    public String toString() {
        return "User{" + userId + "," + name + "," + streamingPixel + "}";
    }
}
