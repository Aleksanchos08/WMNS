package domain.station;
import domain.sensor.Sensor;
import java.util.List;
import java.util.ArrayList;

public class WeatherStation {
    private String location;
    private List<Sensor> sensors = new ArrayList<>();

    public WeatherStation(String location) {
        this.location = location;
    }

    public void addSensor(Sensor sensor) {
        sensors.add(sensor);
    }
    public List<Sensor> getSensors() {
        return sensors;
    }
    public String getLocation() {
        return location;
    }
}
