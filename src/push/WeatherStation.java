package push;

import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private float temp;
    private float humidity;

    public void registerObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    // Duyệt danh sách và gọi hàm update của từng thiết bị
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temp, humidity);
        }
    }

    // Khi dữ liệu thay đổi, thông báo ngay cho các Observer
    public void setMeasurements(float temp, float humidity) {
        this.temp = temp;
        this.humidity = humidity;
        notifyObservers();
    }
}
