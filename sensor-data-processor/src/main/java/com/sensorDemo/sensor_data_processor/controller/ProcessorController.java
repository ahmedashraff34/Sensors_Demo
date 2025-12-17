package com.sensorDemo.sensor_data_processor.controller;

import com.sensorDemo.sensor_data_processor.dto.ReadingBody;
import com.sensorDemo.sensor_data_processor.service.ProcessorService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/processor")
@AllArgsConstructor
public class ProcessorController {
    private final ProcessorService processorService;

    @PostMapping("/addReading")
    public ResponseEntity<Map<String, Object>> addReading(@RequestBody ReadingBody request) {
        Map<String, Object> response = new HashMap<>();
        try {
            processorService.addReading(request);
            response.put("message", "Reading added successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (RuntimeException e) {
            response.put("message", "Reading not added successfully");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
    }
}
