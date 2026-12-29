package es.ubu.smartcampus.measurement;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MeasurementRepository extends JpaRepository<Measurement, Long> {
    boolean existsBySensorId(Long sensorId);

    List<Measurement> findBySensorIdOrderByTimestampDesc(Long sensorId);

    List<Measurement> findAllByOrderByTimestampDesc();
}
