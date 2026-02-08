package domain.sensor;

public abstract class Sensor {
    private int id;
    private SensorType type;

    public Sensor(int id, SensorType type) {
        this.id = id;
        this.type = type;
    }

    public abstract double readValue();

    public int getId() {
        return id;
    }

    public SensorType getType() {
        return type;
    }
}
