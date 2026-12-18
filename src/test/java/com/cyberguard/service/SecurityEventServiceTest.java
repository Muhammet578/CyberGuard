package com.cyberguard.service;

import com.cyberguard.model.EventType;
import com.cyberguard.model.SecurityEvent;
import com.cyberguard.model.Severity;
import com.cyberguard.repository.SecurityEventRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SecurityEventServiceTest {

    @Test
    public void testSecurityEventService() {
        SecurityEventService service = new SecurityEventService(new SecurityEventRepository());
        SecurityEvent event = service.createEvent(
                "Failed login",
                EventType.LOGIN_FAILED,
                "127.1.1.2",
                "muhammet"
        );

        assertEquals("Failed login", event.getDescription());
        assertEquals(EventType.LOGIN_FAILED, event.getEventType());
        assertEquals("127.1.1.2", event.getSourceIp());
        assertEquals("muhammet", event.getUsername());
        assertEquals(Severity.LOW, event.getSeverity());
        assertNotNull(event.getTimestamp());
        assertEquals(1L, event.getId());
    }

    @Test
    public void shouldReturnAllCreatedEvents() {
        SecurityEventService service = new SecurityEventService(new SecurityEventRepository());
        SecurityEvent event1 = service.createEvent(
                "Failed login",
                EventType.LOGIN_FAILED,
                "192.168.1.10",
                "Muhammet"
        );

        SecurityEvent event2 = service.createEvent(
                "Successful login",
                EventType.LOGIN_SUCCESS,
                "192.168.1.20",
                "alex"
        );

        List<SecurityEvent> createdEvents = service.getAllEvents();
        assertEquals(2, createdEvents.size());
        assertEquals("Muhammet", createdEvents.getFirst().getUsername());
        assertEquals("alex", createdEvents.getLast().getUsername());
    }
}
