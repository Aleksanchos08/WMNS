package domain.reading;
import domain.sensor.Sensor;
import java.time.LocalDateTime;

public class Reading {
    private Sensor sensor;
    private double value;
    private LocalDateTime timestamp;

    public Reading( Sensor sensor, double value) {
        this.sensor = sensor;
        this.value = value;
        this.timestamp = LocalDateTime.now();
    }

    public Sensor getSensor() {
        return sensor;
    }
    public double getValue() {
        return value;
    }
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
