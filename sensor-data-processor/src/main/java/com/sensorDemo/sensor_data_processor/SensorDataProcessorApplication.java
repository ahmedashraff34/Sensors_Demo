package com.sensorDemo.sensor_data_processor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SensorDataProcessorApplication {

	public static void main(String[] args) {
		SpringApplication.run(SensorDataProcessorApplication.class, args);
	}

}
