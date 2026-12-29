package es.ubu.smartcampus.alert;

import es.ubu.smartcampus.messaging.MeasurementEvent;
import es.ubu.smartcampus.sensor.Sensor;
import es.ubu.smartcampus.sensor.SensorService;
import es.ubu.smartcampus.threshold.Threshold;
import es.ubu.smartcampus.threshold.ThresholdService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AlertService {
    private final AlertRepository alertRepository;
    private final ThresholdService thresholdService;
    private final SensorService sensorService;

    public AlertService(AlertRepository alertRepository, ThresholdService thresholdService,
                        SensorService sensorService) {
        this.alertRepository = alertRepository;
        this.thresholdService = thresholdService;
        this.sensorService = sensorService;
    }

    @Transactional
    public Optional<AlertResponse> evaluate(MeasurementEvent event) {
        Optional<Threshold> found = thresholdService.findByType(event.sensorType());
        if (found.isEmpty()) {
            return Optional.empty();
        }
        Threshold threshold = found.get();
        Double limit;
        String message;
        if (threshold.getMaxValue() != null && event.value() > threshold.getMaxValue()) {
            limit = threshold.getMaxValue();
            message = texto(event) + " supera el máximo de " + limit;
        } else if (threshold.getMinValue() != null && event.value() < threshold.getMinValue()) {
            limit = threshold.getMinValue();
            message = texto(event) + " está por debajo del mínimo de " + limit;
        } else {
            return Optional.empty();
        }
        Sensor sensor = sensorService.getSensor(event.deviceId());
        Alert alert = new Alert(sensor, event.value(), limit, message, event.timestamp());
        return Optional.of(AlertResponse.from(alertRepository.save(alert)));
    }

    @Transactional(readOnly = true)
    public List<AlertResponse> findAll(Long sensorId) {
        if (sensorId == null) {
            return alertRepository.findAllByOrderByTimestampDesc().stream().map(AlertResponse::from).toList();
        }
        sensorService.getSensor(sensorId);
        List<Alert> alerts = alertRepository.findBySensorIdOrderByTimestampDesc(sensorId);
        return alerts.stream().map(AlertResponse::from).toList();
    }

    private static String texto(MeasurementEvent event) {
        return event.sensorType() + " del sensor " + event.deviceId() + ": " + event.value() + " " + event.unit();
    }
}
