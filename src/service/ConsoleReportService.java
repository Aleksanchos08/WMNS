package service;
import domain.alert.Alert;
import domain.reading.Reading;
import repository.AlertRepository;
import repository.ReadingRepository;
import java.time.format.DateTimeFormatter;

public class ConsoleReportService {
    private ReadingRepository readingRepository;
    private AlertRepository alertRepository;

    public ConsoleReportService(ReadingRepository readingRepository, AlertRepository alertRepository) {
        this.readingRepository = readingRepository;
        this.alertRepository = alertRepository;
    }
    public void printReport() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("Текущие показания:");
        for (Reading r : readingRepository.findAll()) {
            System.out.printf("- %s | %.2f | %s%n", r.getSensor().getType(), r.getValue(), r.getTimestamp().format(formatter));
        }
        System.out.println("Оповещения:");
        if(alertRepository.findAll().isEmpty())
            System.out.println("Оповещений нет");
        else {
            for(Alert alert : alertRepository.findAll()) {
                System.out.println(alert.getMessage());
                System.out.println("Подписчики:");
                alert.getRecipients().forEach(s -> System.out.println(" — " + s.getName() + " (" + s.getContact() + ")"));
                System.out.println();
            }
        }
        readingRepository.clear();
        alertRepository.clear();
    }
}
