package domain.sensor;
import java.util.Random;

public class WindSensor extends Sensor {
    private Random random = new Random();

    public WindSensor(int id) {
        super(id, SensorType.WIND);
    }

    @Override
    public double readValue() {
        return 5 + random.nextDouble() * 15;
    }
}
