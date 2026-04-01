package pull;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private float temp;
    private float humidity;

    // Các hàm Getter để Observer "Pull" dữ liệu
    public float getTemp() { return temp; }
    public float getHumidity() { return humidity; }

    public void registerObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o) { observers.remove(o); }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(); // Chỉ thông báo, không gửi kèm dữ liệu
        }
    }

    public void setMeasurements(float temp, float humidity) {
        this.temp = temp;
        this.humidity = humidity;
        notifyObservers();
    }
}
