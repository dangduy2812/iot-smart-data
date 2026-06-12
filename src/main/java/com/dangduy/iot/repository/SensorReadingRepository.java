package com.dangduy.iot.repository;

import com.dangduy.iot.model.SensorReading;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {
    List<SensorReading> findByDeviceIdOrderByRecordedAtDesc(String deviceId);
}
