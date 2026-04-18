package com.plantmedi.controller;

import com.plantmedi.model.SensorData;
import com.plantmedi.service.SensorDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sensor")
@CrossOrigin
public class SensorDataController {

    @Autowired
    private SensorDataService sensorService;

    // ESP32 will call this
    @PostMapping
    public SensorData addData(@RequestBody SensorData data) {
        return sensorService.saveData(data);
    }

    // Frontend will call this
    @GetMapping("/{plantId}")
    public List<SensorData> getData(@PathVariable String plantId) {
        return sensorService.getByPlantId(plantId);
    }
}