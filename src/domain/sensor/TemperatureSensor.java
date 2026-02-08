package domain.sensor;
import java.util.Random;

public class TemperatureSensor extends Sensor {
    private Random random = new Random();

    public TemperatureSensor(int id) {
        super(id, SensorType.TEMPERATURE);
    }

    @Override
    public double readValue() {
        return -30 + random.nextDouble() * 60;
    }
}
