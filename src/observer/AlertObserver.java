package observer;
import domain.alert.Alert;
import domain.reading.Reading;
import domain.subscriber.Subscriber;
import repository.AlertRepository;
import strategy.AlertStrategy;
import java.util.List;

public class AlertObserver implements Observer {
    private List<AlertStrategy> strategies;
    private AlertRepository alertRepository;
    private List<Subscriber> subscribers;

    public AlertObserver(List<AlertStrategy> strategies, AlertRepository repository, List<Subscriber> subscribers) {
        this.strategies = strategies;
        this.alertRepository = repository;
        this.subscribers = subscribers;
    }
    @Override
    public void update(Reading reading) {
        for (AlertStrategy strategy : strategies) {
            if (strategy.shouldTrigger(reading)) {
                Alert alert = strategy.createAlert(reading, subscribers);
                alertRepository.add(alert);
            }
        }
    }
}
