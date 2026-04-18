package com.plantmedi.service;

import com.plantmedi.model.Plant;
import com.plantmedi.repository.PlantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlantService {

    @Autowired
    private PlantRepository plantRepository;

    public Plant addPlant(String name) {
        Plant plant = new Plant();
        plant.setPlantName(name);
        plant.setCreatedAt(LocalDateTime.now().toString());
        return plantRepository.save(plant);
    }

    public List<Plant> getAllPlants() {
        return plantRepository.findAll();
    }

    public Plant getPlantById(String id) {
        return plantRepository.findById(id).orElse(null);
    }
}