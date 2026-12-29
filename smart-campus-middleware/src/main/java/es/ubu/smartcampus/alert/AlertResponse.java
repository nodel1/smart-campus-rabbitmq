package es.ubu.smartcampus.alert;

import java.time.LocalDateTime;

public record AlertResponse(Long id, Long sensorId, Double measurementValue, Double threshold, String message,
                            LocalDateTime timestamp) {
    public static AlertResponse from(Alert alert) {
        return new AlertResponse(alert.getId(), alert.getSensor().getId(), alert.getMeasurementValue(),
                alert.getThreshold(), alert.getMessage(), alert.getTimestamp());
    }
}
