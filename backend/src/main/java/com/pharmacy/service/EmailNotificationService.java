package com.pharmacy.service;

import com.pharmacy.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(EmailNotificationService.class);

    @Override
    public void sendNotification(User recipient, String message) {
        logger.info("Sending EMAIL notification to {} ({}) - Message: {}",
                recipient.getName(), recipient.getEmail(), message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }
}
