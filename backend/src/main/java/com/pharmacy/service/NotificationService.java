package com.pharmacy.service;

import com.pharmacy.model.User;

public interface NotificationService {
    void sendNotification(User recipient, String message);
    String getChannel();
}
