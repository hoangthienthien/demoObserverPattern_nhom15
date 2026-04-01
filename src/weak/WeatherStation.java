package weak;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WeatherStation implements Subject {
    // 1. Bọc Observer vào WeakReference
    private List<WeakReference<Observer>> observers = new ArrayList<>();
    private float temp;
    private float humidity;

    public void registerObserver(Observer o) {
        // Bọc Observer vào vỏ WeakReference trước khi nhét vào danh sách
        observers.add(new WeakReference<>(o));
    }

    public void removeObserver(Observer o) {
        observers.removeIf(weakRef -> weakRef.get() == null || weakRef.get() == o);
    }

    public void notifyObservers() {
        observers.removeIf(weakRef -> weakRef.get() == null);

        for (WeakReference<Observer> weakRef : observers) {
            Observer observer = weakRef.get();
            if (observer != null) {
                observer.update(temp, humidity);
            }
        }
    }

    public void setMeasurements(float temp, float humidity) {
        this.temp = temp;
        this.humidity = humidity;
        notifyObservers();
    }
}