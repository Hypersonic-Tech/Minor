package com.plantmedi.service;

import com.plantmedi.model.SensorData;
import com.plantmedi.repository.SensorDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SensorDataService {

    @Autowired
    private SensorDataRepository sensorRepo;

    public SensorData saveData(SensorData data) {

        data.setTimestamp(LocalDateTime.now());

        // Water status logic
        if (data.getMoistureValue() < 30) {
            data.setWaterStatus("LOW");
        } else if (data.getMoistureValue() < 70) {
            data.setWaterStatus("OK");
        } else {
            data.setWaterStatus("HIGH");
        }

        return sensorRepo.save(data);
    }

    public List<SensorData> getByPlantId(String plantId) {
        return sensorRepo.findByPlantId(plantId);
    }
}