package domain.sensor;
import java.util.Random;

public class HumiditySensor extends Sensor {
    private Random random = new Random();

    public HumiditySensor(int id) {
        super(id, SensorType.HUMIDITY);
    }
    @Override
    public double readValue() {
        return random.nextDouble() * 100;
    }
}
