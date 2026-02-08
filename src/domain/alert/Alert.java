package domain.alert;
import java.time.LocalDateTime;
import domain.subscriber.Subscriber;
import java.util.List;

public class Alert {
    private AlertType type;
    private String message;
    private LocalDateTime time;
    private List<Subscriber> recipients;

    public Alert(AlertType type, String message, List<Subscriber> recipients) {
        this.type = type;
        this.message = message;
        this.recipients = recipients;
        this.time = LocalDateTime.now();
    }

    public AlertType getType() {
        return type;
    }
    public String getMessage() {
        return message;
    }
    public LocalDateTime getTime() {
        return time;
    }
    public List<Subscriber> getRecipients() {
        return recipients;
    }
}
