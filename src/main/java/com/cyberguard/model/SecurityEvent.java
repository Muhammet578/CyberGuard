package com.cyberguard.model;

import java.time.Instant;

public class SecurityEvent {
    private Long id;
    private String description;
    private EventType eventType;
    private String sourceIp;
    private Severity severity;
    private Instant timestamp;
    private String username;

    public SecurityEvent() {}

    public SecurityEvent
            (Long id, String description,
             EventType eventType, String sourceIp,
             Severity severity, Instant timestamp,
             String username) {
        this.id = id;
        this.description = description;
        this.eventType = eventType;
        this.sourceIp = sourceIp;
        this.severity = severity;
        this.timestamp = timestamp;
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public EventType getEventType() {
        return eventType;
    }
    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public String getSourceIp() {
        return sourceIp;
    }
    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public Severity getSeverity() {
        return severity;
    }
    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

}
