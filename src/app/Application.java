package app;
import domain.sensor.*;
import domain.station.WeatherStation;
import domain.subscriber.Subscriber;
import observer.AlertObserver;
import repository.impl.*;
import service.ConsoleReportService;
import service.WeatherMonitoringService;
import strategy.*;
import java.util.List;

public class Application {
    public static void main(String[] args) throws InterruptedException {
        var subscribers = List.of(new Subscriber("1414", "+77172906984"), new Subscriber("Международный Аэропорт Н.Н.", "office@nn-airport.kz"));
        var readingRepo = new InMemoryReadingRepository();
        var alertRepo = new InMemoryAlertRepository();
        var strategies = List.of(new HighTemperatureStrategy(), new LowTemperatureStrategy(), new HighHumidityStrategy(), new LowHumidityStrategy(), new HighPressureStrategy(), new HighPressureStrategy(), new StrongWindStrategy());
        var alertObserver = new AlertObserver(strategies, alertRepo, subscribers);
        var monitoringService = new WeatherMonitoringService(readingRepo);
        monitoringService.addObserver(alertObserver);
        var reportService = new ConsoleReportService(readingRepo, alertRepo);
        WeatherStation station = new WeatherStation("Astana");
        station.addSensor(new TemperatureSensor(1));
        station.addSensor(new HumiditySensor(2));
        station.addSensor(new PressureSensor(3));
        station.addSensor(new WindSensor(4));
        for (int i = 0; i < 5; i++) {
            for (Sensor sensor : station.getSensors()) {
                monitoringService.pollSensor(sensor);
            }
            reportService.printReport();
            Thread.sleep(3000);
        }
    }
}
