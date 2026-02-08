package repository;
import domain.alert.Alert;
import java.util.List;

public interface AlertRepository {
    void add(Alert alert);
    List<Alert> findAll();
    void clear();
}
