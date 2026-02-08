package service;
import domain.reading.Reading;
import domain.sensor.Sensor;
import observer.Observer;
import repository.ReadingRepository;
import java.util.List;
import java.util.ArrayList;

public class WeatherMonitoringService {
    private ReadingRepository readingRepository;
    private List<Observer> observers = new ArrayList<>();

    public WeatherMonitoringService(ReadingRepository readingRepository) {
        this.readingRepository = readingRepository;
    }
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    public void pollSensor(Sensor sensor) {
        Reading reading = new Reading(sensor, sensor.readValue());
        readingRepository.add(reading);
        observers.forEach(o -> o.update(reading));
    }
}
