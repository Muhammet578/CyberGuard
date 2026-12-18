package com.cyberguard.controller;

import com.cyberguard.model.Severity;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.cyberguard.repository.SecurityEventRepository;
import com.cyberguard.service.SecurityEventService;
import org.junit.jupiter.api.Test;

public class SecurityEventControllerTest {

    @Test
    public void shouldReturnEmptyEventList() throws Exception {
        SecurityEventRepository repository = new SecurityEventRepository();
        SecurityEventController controller = new SecurityEventController(new SecurityEventService(repository));

        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();


        mockMvc.perform(get("/api/events"))
                .andExpect(status().isOk())
                .andExpect(content().string("[]"));
    }

    @Test
    public void shouldCreateEvent() throws Exception {
        SecurityEventRepository repository = new SecurityEventRepository();
        SecurityEventController controller = new SecurityEventController(new SecurityEventService(repository));

        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        String json = """
                {
                    "description": "Failed login",
                    "eventType": "LOGIN_FAILED",
                    "sourceIp": "192.168.1.10",
                    "username": "Muhammet"
                         }
                """;
        mockMvc.perform(post("/api/events")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("Muhammet"))
                .andExpect(jsonPath("$.description").value("Failed login"))
                .andExpect(jsonPath("$.eventType").value("LOGIN_FAILED"))
                .andExpect(jsonPath("$.sourceIp").value("192.168.1.10"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.severity").value(Severity.LOW.name()));

    }
}
