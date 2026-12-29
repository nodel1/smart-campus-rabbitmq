package es.ubu.smartcampus.threshold;

import es.ubu.smartcampus.sensor.SensorType;
import jakarta.persistence.*;

@Entity
@Table(name = "thresholds")
public class Threshold {
    @Id
    @Enumerated(EnumType.STRING)
    @Column(name = "sensor_type")
    private SensorType sensorType;

    @Column(name = "min_value")
    private Double minValue;

    @Column(name = "max_value")
    private Double maxValue;

    protected Threshold() {
    }

    public Threshold(SensorType sensorType, Double minValue, Double maxValue) {
        this.sensorType = sensorType;
        this.minValue = minValue;
        this.maxValue = maxValue;
    }

    public SensorType getSensorType() { return sensorType; }
    public Double getMinValue() { return minValue; }
    public void setMinValue(Double minValue) { this.minValue = minValue; }
    public Double getMaxValue() { return maxValue; }
    public void setMaxValue(Double maxValue) { this.maxValue = maxValue; }
}
