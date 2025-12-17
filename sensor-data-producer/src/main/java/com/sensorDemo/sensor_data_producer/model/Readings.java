package com.sensorDemo.sensor_data_producer.model;
import lombok.*;
import java.time.Instant;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Readings {
    private String sensorID;
    private double temperature;
    private double humidity;
    private double pressure;
    private Instant timestamp;
}
