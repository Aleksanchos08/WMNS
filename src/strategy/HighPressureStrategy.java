package strategy;
import domain.alert.Alert;
import domain.alert.AlertType;
import domain.reading.Reading;
import domain.sensor.SensorType;
import domain.subscriber.Subscriber;
import java.util.List;

public class HighPressureStrategy implements AlertStrategy {
    @Override
    public boolean shouldTrigger(Reading reading) {
        return reading.getSensor().getType() == SensorType.PRESSURE && reading.getValue() > 770;
    }
    @Override
    public Alert createAlert(Reading reading, List<Subscriber> subscribers) {
        return new Alert(AlertType.HIGH_TEMPERATURE, "Высокое давление: " + reading.getValue() + " мм рт. ст.", subscribers);
    }
}