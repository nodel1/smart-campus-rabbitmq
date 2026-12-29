package es.ubu.smartcampus.measurement;

import es.ubu.smartcampus.messaging.MeasurementEvent;
import es.ubu.smartcampus.messaging.MeasurementPublisher;
import es.ubu.smartcampus.sensor.Sensor;
import es.ubu.smartcampus.sensor.SensorService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class MeasurementService {
    private final MeasurementRepository measurementRepository;
    private final SensorService sensorService;
    private final MeasurementPublisher publisher;

    public MeasurementService(MeasurementRepository measurementRepository, SensorService sensorService,
                              MeasurementPublisher publisher) {
        this.measurementRepository = measurementRepository;
        this.sensorService = sensorService;
        this.publisher = publisher;
    }

    @Transactional(readOnly = true)
    public MeasurementEvent publish(Long sensorId, Double value, String unit, LocalDateTime timestamp) {
        Sensor sensor = sensorService.getSensor(sensorId);
        String finalUnit = unit != null && !unit.isBlank() ? unit : sensor.getType().getDefaultUnit();
        LocalDateTime finalTimestamp = timestamp != null ? timestamp : LocalDateTime.now();
        finalTimestamp = finalTimestamp.truncatedTo(ChronoUnit.SECONDS);
        MeasurementEvent event = new MeasurementEvent(sensor.getId(), sensor.getType(), value, finalUnit,
                finalTimestamp);
        publisher.publish(event);
        return event;
    }

    @Transactional
    public MeasurementResponse saveFromEvent(MeasurementEvent event) {
        Sensor sensor = sensorService.getSensor(event.deviceId());
        Measurement measurement = new Measurement(event.timestamp(), event.value(), event.unit(), sensor);
        return MeasurementResponse.from(measurementRepository.save(measurement));
    }

    @Transactional(readOnly = true)
    public List<MeasurementResponse> findBySensor(Long sensorId) {
        sensorService.getSensor(sensorId);
        return measurementRepository.findBySensorIdOrderByTimestampDesc(sensorId).stream()
                .map(MeasurementResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<MeasurementResponse> findAll(Long sensorId) {
        if (sensorId != null) {
            return findBySensor(sensorId);
        }
        return measurementRepository.findAllByOrderByTimestampDesc().stream()
                .map(MeasurementResponse::from).toList();
    }
}
