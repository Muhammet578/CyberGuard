package com.cyberguard.service;

import com.cyberguard.model.EventType;
import com.cyberguard.model.SecurityEvent;
import com.cyberguard.model.Severity;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SecurityEventService {

    public SecurityEvent createEvent(String description, EventType eventType, String sourceIp, String username) {
        SecurityEvent event = new SecurityEvent();
        event.setDescription(description);
        event.setEventType(eventType);
        event.setSourceIp(sourceIp);
        event.setUsername(username);
        event.setTimestamp(Instant.now());
        event.setSeverity(Severity.LOW);

        return event;
    }
}
