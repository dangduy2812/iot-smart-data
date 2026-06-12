# Automated IoT Smart Data System

Personal study project — REST API that receives simulated ESP32 sensor payloads (temperature, humidity) and stores them in a database.

**Stack:** Java 17, Spring Boot, Spring Data JPA, H2 (default) / MySQL

## Run locally

```bash
mvn spring-boot:run
```

Server: `http://localhost:8082`

H2 console: `http://localhost:8082/h2-console` (JDBC URL: `jdbc:h2:mem:iotdb`)

## API examples

```bash
# Ingest sensor reading (simulated ESP32 POST)
curl -X POST http://localhost:8082/api/sensors/readings \
  -H "Content-Type: application/json" \
  -d '{"deviceId":"ESP32-001","temperature":28.5,"humidity":65.0}'

# Query by device
curl "http://localhost:8082/api/sensors/readings?deviceId=ESP32-001"

# List all readings
curl http://localhost:8082/api/sensors/readings
```

## Tests

```bash
mvn test
```

## Push to GitHub

```bash
cd web-projects/iot-smart-data
git init
git add .
git commit -m "Initial commit: IoT sensor ingestion API"
git branch -M main
git remote add origin https://github.com/dangduy2812/iot-smart-data.git
git push -u origin main
```

Create an empty public repo `iot-smart-data` on GitHub first (no README).
