package domain.sensor;
import java.util.Random;

public class PressureSensor extends Sensor {
    private Random random = new Random();

    public PressureSensor(int id) {
        super(id, SensorType.PRESSURE);
    }

    @Override
    public double readValue() {
        return 700 + random.nextDouble() * 100;
    }
}
