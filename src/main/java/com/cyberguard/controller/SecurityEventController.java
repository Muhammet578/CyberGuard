package com.cyberguard.controller;


import com.cyberguard.model.SecurityEvent;
import com.cyberguard.service.SecurityEventService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
