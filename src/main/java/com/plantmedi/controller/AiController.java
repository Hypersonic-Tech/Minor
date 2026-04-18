package com.plantmedi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class AiController {

    @PostMapping("/detect-disease")
    public Map<String, Object> detectDisease(@RequestBody Map<String, String> request) {

        // Dummy response (later connect real AI API)
        Map<String, Object> response = new HashMap<>();

        response.put("plantName", "Tomato");
        response.put("isHealthy", false);
        response.put("healthProbability", 72);

        List<Map<String, Object>> diseases = new ArrayList<>();

        Map<String, Object> d1 = new HashMap<>();
        d1.put("name", "Leaf Blight");
        d1.put("probability", 65);
        d1.put("description", "Fungal infection causing brown spots.");
        d1.put("treatment", "Use fungicide spray weekly.");

        diseases.add(d1);

        response.put("diseases", diseases);

        return response;
    }
}