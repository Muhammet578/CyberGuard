    package com.cyberguard.repository;

    import com.cyberguard.model.SecurityEvent;
    import org.springframework.stereotype.Repository;

    import java.util.ArrayList;
    import java.util.List;

    @Repository
    public class SecurityEventRepository {
        private final List<SecurityEvent> events = new ArrayList<>();
        private long nextId = 1;

        public SecurityEventRepository() {}
        public SecurityEvent save(SecurityEvent event){

            event.setId(nextId++);
            events.add(event);
            return event;
        }

        public List<SecurityEvent> findAll(){
            return events;
        }
    }
