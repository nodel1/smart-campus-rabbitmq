package es.ubu.smartcampus.alert;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {
    boolean existsBySensorId(Long sensorId);

    List<Alert> findAllByOrderByTimestampDesc();

    List<Alert> findBySensorIdOrderByTimestampDesc(Long sensorId);
}
