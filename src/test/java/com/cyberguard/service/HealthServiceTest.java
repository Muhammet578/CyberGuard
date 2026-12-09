package com.cyberguard.service;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HealthServiceTest {

    @Test
    void shouldReturnHealthStatus() {
        HealthService healthService = new HealthService();
        Map<String, String> result = healthService.getHealth();

        assertEquals("CyberGuard", result.get("application"));
        assertEquals("UP", result.get("status"));
        assertEquals("0.0.1", result.get("version"));


    }
}
