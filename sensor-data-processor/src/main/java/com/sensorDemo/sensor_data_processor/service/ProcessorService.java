package com.sensorDemo.sensor_data_processor.service;

import com.sensorDemo.sensor_data_processor.client.AlertBody;
import com.sensorDemo.sensor_data_processor.client.AlertClient;
import com.sensorDemo.sensor_data_processor.dto.ReadingBody;
import com.sensorDemo.sensor_data_processor.model.Readings;
import com.sensorDemo.sensor_data_processor.repository.ReadingsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProcessorService {
    private final ReadingsRepository readingsRepository;
    private final AlertClient alertClient;

    public void addReading(ReadingBody request) {
        readingsRepository.save(Readings.builder()
                .humidity(request.getHumidity())
                .sensorID(request.getSensorID())
                .pressure(request.getPressure())
                .temperature(request.getTemperature())
                .timestamp(request.getTimestamp())
                .build());

        if (request.getHumidity() < 30 || request.getHumidity() > 60 ||
                request.getPressure() < 1000 || request.getPressure() > 1025 ||
                request.getTemperature() < 20 || request.getTemperature() > 30) {

            alertClient.printAlertMsg(AlertBody.builder()
                    .humidity(request.getHumidity())
                    .sensorID(request.getSensorID())
                    .pressure(request.getPressure())
                    .temperature(request.getTemperature())
                    .timestamp(request.getTimestamp())
                    .build());
        }
    }
}
