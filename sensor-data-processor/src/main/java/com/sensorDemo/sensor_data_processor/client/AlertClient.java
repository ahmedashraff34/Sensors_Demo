package com.sensorDemo.sensor_data_processor.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "alert-service"
)
public interface AlertClient {
    @PostMapping(value= "/alert/add")
    void printAlertMsg(@RequestBody AlertBody reading);

}
