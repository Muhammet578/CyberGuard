package com.cyberguard.service;

import com.cyberguard.model.EventType;
import com.cyberguard.model.SecurityEvent;
import com.cyberguard.model.Severity;
import com.cyberguard.repository.SecurityEventRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class SecurityEventService {

    private final SecurityEventRepository repository;

    public SecurityEventService(SecurityEventRepository repository) {
        this.repository =  repository;
    }

    public SecurityEvent createEvent(String description, EventType eventType, String sourceIp, String username) {
        SecurityEvent event = new SecurityEvent();
        event.setDescription(description);
        event.setEventType(eventType);
        event.setSourceIp(sourceIp);
        event.setUsername(username);
        event.setTimestamp(Instant.now());
        event.setSeverity(Severity.LOW);

        return repository.save(event);
    }

    public List<SecurityEvent> getAllEvents(){
        return repository.findAll();
    }
}
