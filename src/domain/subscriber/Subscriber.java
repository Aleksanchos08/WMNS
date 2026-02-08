package domain.subscriber;

public class Subscriber {
    private String name;
    private String contact;

    public Subscriber(String name, String contact) {
        this.name = name;
        this.contact = contact;
    }

    public String getName() {
        return name;
    }
    public String getContact() {
        return contact;
    }
}
