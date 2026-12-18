package com.cyberguard.dto;

import com.cyberguard.model.EventType;

public record CreateSecurityEventRequest(
        String description,
        EventType eventType,
        String sourceIp,
        String username){

}
