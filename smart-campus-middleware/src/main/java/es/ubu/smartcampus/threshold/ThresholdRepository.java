package es.ubu.smartcampus.threshold;

import es.ubu.smartcampus.sensor.SensorType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ThresholdRepository extends JpaRepository<Threshold, SensorType> {
}
