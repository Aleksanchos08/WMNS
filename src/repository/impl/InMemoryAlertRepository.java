package repository.impl;
import domain.alert.Alert;
import repository.AlertRepository;
import java.util.List;
import java.util.ArrayList;

public class InMemoryAlertRepository implements AlertRepository {
    private List<Alert> alerts = new ArrayList<>();

    @Override
    public void add(Alert alert) {
        alerts.add(alert);
    }

    @Override
    public List<Alert> findAll() {
        return new ArrayList<>(alerts);
    }
    public void clear() {
        alerts.clear();
    }
}
