package repository;
import domain.reading.Reading;
import java.util.List;

public interface ReadingRepository {
    void add(Reading reading);
    List<Reading> findAll();
    void clear();
}
