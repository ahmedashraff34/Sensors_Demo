package com.sensorDemo.sensor_data_processor.client;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AlertBody {
    private String sensorID;
    private double temperature;
    private double humidity;
    private double pressure;
    private Instant timestamp;
    private String cause;
}
