package com.cyberguard.controller;


import com.cyberguard.dto.CreateSecurityEventRequest;
import com.cyberguard.model.SecurityEvent;
import com.cyberguard.service.SecurityEventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SecurityEventController {
    private final SecurityEventService service;
    public SecurityEventController(SecurityEventService service) {
        this.service = service;
    }

    @GetMapping("/events")
    public List<SecurityEvent> getAllEvents() {
        return service.getAllEvents();
    }

    @PostMapping("/events")
    public SecurityEvent createEvent(@RequestBody CreateSecurityEventRequest createSecurityEventRequest) {
        return service.createEvent(
                createSecurityEventRequest.description(),
                createSecurityEventRequest.eventType(),
                createSecurityEventRequest.sourceIp(),
                createSecurityEventRequest.username()
        );
        
    }
}
