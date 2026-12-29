package es.ubu.smartcampus.threshold;

import es.ubu.smartcampus.sensor.SensorType;

public record ThresholdResponse(SensorType sensorType, Double minValue, Double maxValue) {
    public static ThresholdResponse from(Threshold threshold) {
        return new ThresholdResponse(threshold.getSensorType(), threshold.getMinValue(), threshold.getMaxValue());
    }
}
