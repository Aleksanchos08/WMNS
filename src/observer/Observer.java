package observer;
import domain.reading.Reading;

public interface Observer {
    void update(Reading reading);
}
