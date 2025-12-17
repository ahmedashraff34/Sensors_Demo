package com.sensorDemo.sensor_data_producer.producer;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sensorDemo.sensor_data_producer.model.Readings;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SensorProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Value("${sensor.topic.name}")
    private String topicName;

    public void sendRandomReading() {
        Readings reading = Readings.builder()
                .sensorID(UUID.randomUUID().toString())
                .temperature(generateRandomDouble(15, 35))
                .humidity(generateRandomDouble(20, 70))
                .pressure(generateRandomDouble(980, 1035))
                .timestamp(Instant.now())
                .build();

        try {
            String message = objectMapper.writeValueAsString(reading);
            kafkaTemplate.send(topicName, message);
            System.out.println("Produced: " + message);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }

    private double generateRandomDouble(double min, double max) {
        return min + (Math.random() * (max - min));
    }

    @Scheduled(fixedRate = 120000)
    public void sendReadingScheduled() {
        sendRandomReading();
    }
}
