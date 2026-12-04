package com.example.crud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

// GET /api/info -> information about the application.
// No login is needed (the project has no security at all).
@RestController
public class InfoController {

    @GetMapping("/api/info")
    public Map<String, String> getInfo() {
        // A Map is turned into a JSON object automatically: { "key": "value", ... }
        // LinkedHashMap keeps the keys in the order we add them.
        Map<String, String> info = new LinkedHashMap<>();
        info.put("studentId", "73586");
        info.put("applicationName", "First-Java-CRUD-REST");
        info.put("version", "1.0.0");
        return info;
    }
}
