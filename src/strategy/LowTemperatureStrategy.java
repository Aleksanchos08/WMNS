package strategy;
import domain.alert.Alert;
import domain.alert.AlertType;
import domain.reading.Reading;
import domain.sensor.SensorType;
import domain.subscriber.Subscriber;
import java.util.List;

public class LowTemperatureStrategy implements AlertStrategy {
    @Override
    public boolean shouldTrigger(Reading reading) {
        return reading.getSensor().getType() == SensorType.TEMPERATURE && reading.getValue() < -15;
    }
    @Override
    public Alert createAlert(Reading reading, List<Subscriber> subscribers) {
        return new Alert(AlertType.LOW_TEMPERATURE, "Понижиние температуры: " + reading.getValue() + " °C", subscribers);
    }
}
