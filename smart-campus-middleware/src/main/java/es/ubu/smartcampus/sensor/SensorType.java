package es.ubu.smartcampus.sensor;

public enum SensorType {
    TEMPERATURE("°C"), HUMIDITY("%"), CO2("ppm"), OCCUPANCY("personas"), LIGHT("lux");

    private final String defaultUnit;

    SensorType(String defaultUnit) {
        this.defaultUnit = defaultUnit;
    }

    public String getDefaultUnit() { return defaultUnit; }
}
