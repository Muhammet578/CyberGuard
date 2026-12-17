package com.cyberguard.service;

import com.cyberguard.model.EventType;
import com.cyberguard.model.SecurityEvent;
import com.cyberguard.model.Severity;
import com.cyberguard.repository.SecurityEventRepository;
import org.junit.jupiter.api.Test;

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
}
