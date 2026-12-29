package es.ubu.smartcampus.messaging;

import es.ubu.smartcampus.sensor.SensorType;

import java.time.LocalDateTime;

public record MeasurementEvent(Long deviceId, SensorType sensorType, Double value, String unit,
                               LocalDateTime timestamp) {
}
