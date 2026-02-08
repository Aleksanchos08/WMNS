package strategy;
import domain.alert.Alert;
import domain.alert.AlertType;
import domain.reading.Reading;
import domain.sensor.SensorType;
import domain.subscriber.Subscriber;
import java.util.List;

public class HighTemperatureStrategy implements AlertStrategy {
    @Override
    public boolean shouldTrigger(Reading reading) {
        return reading.getSensor().getType() == SensorType.TEMPERATURE && reading.getValue() > 20;
    }
    @Override
    public Alert createAlert(Reading reading, List<Subscriber> subscribers) {
        return new Alert(AlertType.HIGH_TEMPERATURE, "Повышение температуры: " + reading.getValue() + " °C", subscribers);
    }
}
