package com.restAPI.departmentAPI;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping({ "/api", "/api/" })
    public Map<String, Object> home() {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("message", "Department API is running");
        payload.put("health", "/actuator/health");
        payload.put("hello", "/api/hello");
        payload.put("departments", "/api/departments");
        return payload;
    }
}
