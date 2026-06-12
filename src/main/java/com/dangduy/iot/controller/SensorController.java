package com.dangduy.iot.controller;

import com.dangduy.iot.model.SensorReading;
import com.dangduy.iot.service.SensorService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sensors")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    @PostMapping("/readings")
    @ResponseStatus(HttpStatus.CREATED)
    public SensorReading ingest(@Valid @RequestBody SensorReading reading) {
        return sensorService.ingest(reading);
    }

    @GetMapping("/readings")
    public List<SensorReading> list(@RequestParam(required = false) String deviceId) {
        if (deviceId != null && !deviceId.isBlank()) {
            return sensorService.findByDevice(deviceId);
        }
        return sensorService.findAll();
    }
}
