package com.sensorDemo.alert_service.repository;

import com.sensorDemo.alert_service.model.Alert;
import com.sensorDemo.alert_service.service.AlertService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertsRepository extends JpaRepository<Alert,Long> {

}
