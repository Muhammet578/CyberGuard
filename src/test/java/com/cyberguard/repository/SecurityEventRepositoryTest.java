package com.cyberguard.repository;

import com.cyberguard.model.SecurityEvent;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SecurityEventRepositoryTest {
    @Test
    public void shouldSaveEvent(){
        SecurityEvent event = new SecurityEvent();
        SecurityEventRepository repository = new SecurityEventRepository();

        SecurityEvent savedEvent = repository.save(event);

        assertEquals(1L, savedEvent.getId());
        assertEquals(1, repository.findAll().size());
    }

    @Test
    public void shouldAssignUniqueId(){
        SecurityEvent event1 = new SecurityEvent();
        SecurityEvent event2 = new SecurityEvent();

        SecurityEventRepository repository = new SecurityEventRepository();

        SecurityEvent savedEvent1 = repository.save(event1);
        SecurityEvent savedEvent2 = repository.save(event2);

        assertEquals(1L, savedEvent1.getId());
        assertEquals(2L, savedEvent2.getId());
        assertNotEquals(savedEvent1.getId(), savedEvent2.getId());

    }

    @Test
    public void shouldReturnAllEvents(){
        SecurityEventRepository repository = new SecurityEventRepository();
        SecurityEvent savedEvent1 = repository.save(new SecurityEvent());
        SecurityEvent savedEvent2 = repository.save(new SecurityEvent());
        SecurityEvent savedEvent3 = repository.save(new SecurityEvent());

        List<SecurityEvent> events = repository.findAll();
        assertEquals(3, events.size());
        assertTrue(events.contains(savedEvent1));
        assertTrue(events.contains(savedEvent2));
        assertTrue(events.contains(savedEvent3));
    }

    @Test
    public void shouldReturnEmptyList(){
        SecurityEventRepository repository = new SecurityEventRepository();
        List<SecurityEvent> events = repository.findAll();
        assertTrue(events.isEmpty());
    }
}
