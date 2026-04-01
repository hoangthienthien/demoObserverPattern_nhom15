package push;

public class Main {
    public static void main(String[] args) {
        WeatherStation weatherStation = new WeatherStation();

        PhoneDisplay iPhone = new PhoneDisplay();
        AppleWatchDisplay watch = new AppleWatchDisplay();

        weatherStation.registerObserver(iPhone);
        weatherStation.registerObserver(watch);

        weatherStation.setMeasurements(30.5f, 65.0f);

        weatherStation.removeObserver(watch);
    }
}
