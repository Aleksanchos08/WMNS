package strategy;
import domain.alert.Alert;
import domain.reading.Reading;
import domain.subscriber.Subscriber;
import java.util.List;

public interface AlertStrategy {
    boolean shouldTrigger(Reading reading);
    Alert createAlert(Reading reading, List<Subscriber> subscribers);
}
