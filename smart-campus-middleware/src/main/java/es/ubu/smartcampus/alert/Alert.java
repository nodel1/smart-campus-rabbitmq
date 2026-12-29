package es.ubu.smartcampus.alert;

import es.ubu.smartcampus.sensor.Sensor;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
public class Alert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;

    @Column(name = "measurement_value", nullable = false)
    private Double measurementValue;

    @Column(nullable = false)
    private Double threshold;

    @Column(nullable = false)
    private String message;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    protected Alert() {
    }

    public Alert(Sensor sensor, Double measurementValue, Double threshold, String message, LocalDateTime timestamp) {
        this.sensor = sensor;
        this.measurementValue = measurementValue;
        this.threshold = threshold;
        this.message = message;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public Sensor getSensor() { return sensor; }
    public Double getMeasurementValue() { return measurementValue; }
    public Double getThreshold() { return threshold; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
