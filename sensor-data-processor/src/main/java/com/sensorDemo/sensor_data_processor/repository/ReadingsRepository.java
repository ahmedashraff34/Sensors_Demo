package com.sensorDemo.sensor_data_processor.repository;

import com.sensorDemo.sensor_data_processor.model.Readings;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReadingsRepository extends JpaRepository<Readings, Long> {
    Optional<Readings> findById(Long id);
}
