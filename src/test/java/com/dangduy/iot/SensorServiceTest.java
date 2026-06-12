package com.dangduy.iot;

import com.dangduy.iot.model.SensorReading;
import com.dangduy.iot.service.SensorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest
@Transactional
class SensorServiceTest {

    @Autowired
    private SensorService sensorService;

    @Test
    void ingestAndQueryByDevice() {
        SensorReading reading = new SensorReading();
        reading.setDeviceId("ESP32-001");
        reading.setTemperature(28.5);
        reading.setHumidity(65.0);

        sensorService.ingest(reading);

        assertFalse(sensorService.findByDevice("ESP32-001").isEmpty());
        assertEquals(28.5, sensorService.findByDevice("ESP32-001").get(0).getTemperature());
    }
}
