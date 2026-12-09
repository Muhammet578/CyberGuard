package com.cyberguard.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class HealthService {

    public Map<String,String> getHealth(){

        Map<String,String> map = Map.of(
                "application", "CyberGuard",
                "status","UP",
                "version", "0.0.1");

        return map;
    }
}
