package com.sensorDemo.alert_service.service;

import com.sensorDemo.alert_service.model.Alert;
import com.sensorDemo.alert_service.repository.AlertsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class AlertService {
    AlertsRepository alertsRepository;

    public void printAlertMsg(Alert alert) {
        String violation="";
        if(alert.getHumidity()<30 || alert.getHumidity()>60){
            violation+="Humidity ";
        }
        if(alert.getPressure()<1000 || alert.getPressure()>1025){
            violation+="Pressure ";
        }
        if(alert.getTemperature()<20 || alert.getTemperature()>30){
            violation+="Temperature ";
        }
        violation+="Violation(s)";
        alert.setCause(violation);
        alertsRepository.save(alert);
        System.out.println(alert.getCause());
    }

}
