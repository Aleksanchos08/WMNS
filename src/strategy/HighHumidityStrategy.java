package strategy;
import domain.alert.Alert;
import domain.alert.AlertType;
import domain.reading.Reading;
import domain.sensor.SensorType;
import domain.subscriber.Subscriber;
import java.util.List;

public class HighHumidityStrategy implements AlertStrategy {
    @Override
    public boolean shouldTrigger(Reading reading) {
        return reading.getSensor().getType() == SensorType.HUMIDITY && reading.getValue() > 70;
    }
    @Override
    public Alert createAlert(Reading reading, List<Subscriber> subscribers) {
        return new Alert(AlertType.HIGH_TEMPERATURE, "Высокая влажность: " + reading.getValue() + " %", subscribers);
    }
}
