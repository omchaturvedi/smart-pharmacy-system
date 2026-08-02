package com.pharmacy.service;

import com.pharmacy.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SMSNotificationService implements NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(SMSNotificationService.class);

    @Override
    public void sendNotification(User recipient, String message) {
        logger.info("Sending SMS notification to {} ({}) - Message: {}",
                recipient.getName(), recipient.getContact(), message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }
}
