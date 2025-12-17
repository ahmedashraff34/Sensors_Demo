package com.sensorDemo.sensor_data_processor.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReadingBody {
    private String sensorID;
    private double temperature;
    private double humidity;
    private double pressure;
    private Instant timestamp;
}
