package com.plantmedi.controller;

import com.plantmedi.model.Plant;
import com.plantmedi.service.PlantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plants")
@CrossOrigin
public class PlantController {

    @Autowired
    private PlantService plantService;

    @PostMapping
    public Plant addPlant(@RequestParam String name) {
        return plantService.addPlant(name);
    }

    @GetMapping
    public List<Plant> getAllPlants() {
        return plantService.getAllPlants();
    }

    @GetMapping("/{id}")
    public Plant getPlant(@PathVariable String id) {
        return plantService.getPlantById(id);
    }
}