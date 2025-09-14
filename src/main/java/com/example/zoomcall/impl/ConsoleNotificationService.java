package com.example.zoomcall.impl;

import com.example.zoomcall.spi.NotificationService;

public class ConsoleNotificationService implements NotificationService {
    @Override
    public void notifyUser(String userId, String message) {
        System.out.println("[Notify] user=" + userId + " -> " + message);
    }
}
