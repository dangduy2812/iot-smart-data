package com.dangduy.iot.service;

import com.dangduy.iot.model.SensorReading;
import com.dangduy.iot.repository.SensorReadingRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SensorService {

    private final SensorReadingRepository repository;

    public SensorService(SensorReadingRepository repository) {
        this.repository = repository;
    }

    public SensorReading ingest(SensorReading reading) {
        return repository.save(reading);
    }

    public List<SensorReading> findByDevice(String deviceId) {
        return repository.findByDeviceIdOrderByRecordedAtDesc(deviceId);
    }

    public List<SensorReading> findAll() {
        return repository.findAll();
    }
}
