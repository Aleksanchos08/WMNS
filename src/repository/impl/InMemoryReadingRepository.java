package repository.impl;
import domain.reading.Reading;
import repository.ReadingRepository;
import java.util.List;
import java.util.ArrayList;

public class InMemoryReadingRepository implements ReadingRepository {
    private List<Reading> readings = new ArrayList<>();

    @Override
    public void add(Reading reading) {
        readings.add(reading);
    }
    @Override
    public List<Reading> findAll() {
        return new ArrayList<>(readings);
    }
    public void clear() {
        readings.clear();
    }
}
