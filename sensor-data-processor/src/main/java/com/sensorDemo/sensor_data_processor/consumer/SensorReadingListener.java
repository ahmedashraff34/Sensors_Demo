package com.sensorDemo.sensor_data_processor.consumer;
import com.sensorDemo.sensor_data_processor.dto.ReadingBody;
import com.sensorDemo.sensor_data_processor.service.ProcessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SensorReadingListener {

    private final ProcessorService processorService;

    @KafkaListener(topics = "sensor-readings", groupId = "sensor-processor-group", containerFactory = "kafkaListenerContainerFactory")
    public void consumeReading(ReadingBody reading) {
        processorService.addReading(reading);
    }
}
