package com.sensorDemo.alert_service.controller;

import com.sensorDemo.alert_service.dto.AlertBody;
import com.sensorDemo.alert_service.model.Alert;
import com.sensorDemo.alert_service.service.AlertService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/alert")
public class AlertController {
    AlertService alertService;
    @PostMapping("/add")
    public void printAlertMsg(@RequestBody AlertBody reading){
        alertService.printAlertMsg(Alert.builder()
                        .temperature(reading.getTemperature())
                        .pressure(reading.getPressure())
                        .humidity(reading.getHumidity())
                        .cause(reading.getCause())
                        .sensorID(reading.getSensorID())
                        .timestamp(reading.getTimestamp())
                        .build());
    }

}
